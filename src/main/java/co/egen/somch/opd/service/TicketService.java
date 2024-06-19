package co.egen.somch.opd.service;

import co.egen.somch.common.dto.billing_service.FeeSetupDto;
import co.egen.somch.common.dto.billing_service.InvoiceDetailDto;
import co.egen.somch.common.dto.billing_service.InvoiceDto;
import co.egen.somch.common.dto.opd_service.TicketDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.registration_service.PrintTypeEnum;
import co.egen.somch.common.enums.LanguageEnum;
import co.egen.somch.common.enums.billing_service.FeeType;
import co.egen.somch.common.enums.billing_service.InvoiceCreationSource;
import co.egen.somch.common.enums.billing_service.InvoiceReferenceType;
import co.egen.somch.common.enums.billing_service.PaymentTypeEnum;
import co.egen.somch.common.enums.opd_service.TicketStatus;
import co.egen.somch.common.enums.opd_service.TicketType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.controller.response_dto.TicketResponse;
import co.egen.somch.opd.dto.enums.TransactionStatus;
import co.egen.somch.opd.dto.report.TicketCollectionSummaryReportDto;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.EmployeeInfoService;
import co.egen.somch.opd.proxy.billing_service.dto.FeeSetupSearchDto;
import co.egen.somch.opd.proxy.billing_service.support.BillingSupport;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.TicketRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.enums.TicketSortKey;
import co.egen.somch.opd.service.query.TicketQueryService;
import co.egen.somch.opd.service.transform.TicketTransform;
import co.egen.somch.opd.service.validator.TicketValidatorService;
import co.egen.somch.opd.shurjopay.ShurjoPayPaymentResponse;
import co.egen.somch.opd.shurjopay.ShurjoPaymentRetryResponse;
import co.egen.somch.opd.shurjopay.ShurjoPaymentVerifyRequest;
import co.egen.somch.opd.shurjopay.ShurjoPaymentVerifyResponse;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.TicketPredicateService.getTicketPredicate;


@Service
@Transactional
@RequiredArgsConstructor
public class TicketService {

  private final EntityManager entityManager;
  private final TicketRepository ticketRepository;
  private final RegistrationSupport registrationSupport;
  private final ReportResourceService reportResourceService;
  private final EntityValidationService entityValidationService;
  private final BillingSupport billingSupport;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EmployeeInfoService employeeInfoService;
  private final CurrentPatientAccountProvider currentPatientAccountProvider;
  private final TicketQueryService ticketQueryService;
  private final ShurjoPaymentService shurjoPaymentService;
  private final TicketValidatorService ticketValidatorService;
  private String DATE_PATTERN = "dd/MM/yyyy";
  private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;

  @org.springframework.transaction.annotation.Transactional
  public TicketResponse saveFromWalkinForGeneral(TicketDto ticketDto) {
    patientCanBuyCheck(ticketDto);
    synchronized (this) {
      var patientRegInfoDto = this.getPatientRegInfoDto(
              PatientRegistrationSearch.builder()
                      .patientRegId(ticketDto.getPatientRegId())
                      .build()
      );
      Ticket ticket = new Ticket();
      ticket.setTicketNcId(this.generateTicketNcId());
      ticket.setTicketStatus(TicketStatus.Pending);
      ticket.setPatientId(patientRegInfoDto.getId());
      ticket.setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId());
      ticket.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      ticket.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      ticket.setGenderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      ticket.setGenderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      ticket.setDob(LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()));
      ticket.setPaidFlag(Boolean.TRUE);
      ticket.setTicketDate(LocalDate.now());
      ticket.setPrice(ticketValidatorService.validateAndReturnTicketAmount(patientRegInfoDto));
      ticket.setDepartmentId(ticketDto.getDepartmentId());
      ticket.setDepartmentName(ticketDto.getDepartmentName());
      ticket.setTicketType(ticketDto.getTicketType());
      ticket.setUserInputForChiefComplaint(ticketDto.getUserInputForChiefComplaint());
      ticket.setOpdLookupDetailIdForChiefComplaint(ticketDto.getOpdLookupDetailIdForChiefComplaint());
      ticket.setOpdLookupDetailNameForChiefComplaint(ticketDto.getOpdLookupDetailNameForChiefComplaint());
      ticket.setOpdLookupDetailNcIdForChiefComplaint(ticketDto.getOpdLookupDetailNcIdForChiefComplaint());
      ticket.setPaidFlag(true);
      ticket.setDghsHealthId(ticketDto.getDghsHealthId());
      Ticket ticketFromDb = ticketRepository.save(ticket);
      ticketDto.setId(ticketFromDb.getId());
      this.callBillingInvoiceSaveForTicket(ticketFromDb, patientRegInfoDto, PaymentTypeEnum.CASH);
      return TicketTransform.prepareTicketResponse(ticketFromDb, patientRegInfoDto);
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public TicketResponse saveFromWalkinForPrivilege(TicketDto ticketDto) {
    patientCanBuyCheck(ticketDto);
    //todo is patient applicable for privilege
    synchronized (this) {
      var patientRegInfoDto = this.getPatientRegInfoDto(
              PatientRegistrationSearch.builder()
                      .patientRegId(ticketDto.getPatientRegId())
                      .build()
      );
      Ticket ticket = new Ticket();
      ticket.setTicketNcId(this.generateTicketNcId());
      ticket.setTicketStatus(TicketStatus.Pending);
      ticket.setPatientId(patientRegInfoDto.getId());
      ticket.setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId());
      ticket.setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      ticket.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      ticket.setGenderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId());
      ticket.setGenderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName());
      ticket.setDob(LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()));
      ticket.setPaidFlag(Boolean.TRUE);
      ticket.setTicketDate(LocalDate.now());
      ticket.setPrice(ticketValidatorService.validateAndReturnTicketAmount(patientRegInfoDto));
      ticket.setDepartmentId(ticketDto.getDepartmentId());
      ticket.setDepartmentName(ticketDto.getDepartmentName());
      ticket.setTicketType(ticketDto.getTicketType());
      ticket.setUserInputForChiefComplaint(ticketDto.getUserInputForChiefComplaint());
      ticket.setOpdLookupDetailIdForChiefComplaint(ticketDto.getOpdLookupDetailIdForChiefComplaint());
      ticket.setOpdLookupDetailNameForChiefComplaint(ticketDto.getOpdLookupDetailNameForChiefComplaint());
      ticket.setOpdLookupDetailNcIdForChiefComplaint(ticketDto.getOpdLookupDetailNcIdForChiefComplaint());
      ticket.setPaidFlag(true);
      ticket.setDghsHealthId(ticketDto.getDghsHealthId());
      ticket = ticketRepository.save(ticket);
      ticketDto.setId(ticket.getId());
      this.callBillingInvoiceSaveForTicket(ticket, patientRegInfoDto, PaymentTypeEnum.CASH);
      return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public ShurjoPayPaymentResponse saveTicketByPatient(TicketDto ticketDto) {
    patientCanBuyCheck(ticketDto);
    synchronized (this) {
      var patientRegInfoDto = this.getPatientRegInfoDto(
              PatientRegistrationSearch.builder().patientRegId(ticketDto.getPatientRegId()).build()
      );
      ticketDto.setTicketNcId(this.generateTicketNcId())
              .setTicketStatus(TicketStatus.Pending)
              .setPatientId(patientRegInfoDto.getId())
              .setPatientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId())
              .setPhoneNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber());
      Ticket ticket = TicketTransform.toTicket(ticketDto);
      ticket.setPaidFlag(false);
      ticket = ticketRepository.save(ticket);
      ticketDto.setId(ticket.getId());

      ShurjoPayPaymentResponse shurjoPayPaymentResponse = shurjoPaymentService.paymentRequest(patientRegInfoDto, ticket);
      ticket.setOnlineTransactionId(shurjoPayPaymentResponse.getSpTxnId());
      return shurjoPayPaymentResponse;
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public ShurjoPaymentVerifyResponse onlinePayTicketByPatient(ShurjoPaymentVerifyRequest paymentVerifyDto) {
    ShurjoPaymentVerifyResponse verifiedPayment = shurjoPaymentService.verifyTransaction(paymentVerifyDto);
    Ticket ticket = ticketRepository.findByOnlineTransactionId(verifiedPayment.getSpTxnId())
            .orElseThrow(() -> new UserInformException(String
                    .format("Ticket not found with id [%s]", verifiedPayment.getSpTxnId())));
    var patientRegInfoDto = this.getPatientRegInfoDto(
            PatientRegistrationSearch.builder()
                    .patientRegId(ticket.getPatientRegId())
                    .build()
    );
    if (verifiedPayment.getSpStatusCode().equals("1000")) {
      ticket.setPaidFlag(Boolean.TRUE);
      ticket.setOnlineTransactionStatus(TransactionStatus.SUCCESS);
      ticket.setPrice(verifiedPayment.getAmount());
      this.callBillingInvoiceSaveForTicket(ticket, patientRegInfoDto, PaymentTypeEnum.PAYMENT_GATEWAY);
    } else {
      ticket.setOnlineTransactionStatus(TransactionStatus.FAILED);
    }
    ticket.setOnlineTransactionVerifiedAt(LocalDateTime.now());
    ticketRepository.save(ticket);
    return verifiedPayment;
  }

  @org.springframework.transaction.annotation.Transactional
  public ShurjoPaymentRetryResponse paymentRetryByPatient(ShurjoPaymentVerifyRequest paymentVerifyDto) {
    ShurjoPaymentVerifyResponse shurjoPaymentVerifyResponse = this.onlinePayTicketByPatient(paymentVerifyDto);
    if (shurjoPaymentVerifyResponse.getSpStatusCode().equals("1000")) {
      var rest = new ShurjoPaymentRetryResponse();
      BeanUtils.copyProperties(shurjoPaymentVerifyResponse, rest);
      return rest;
    }
    Ticket ticket = ticketRepository.findByOnlineTransactionId(shurjoPaymentVerifyResponse.getSpTxnId())
            .orElseThrow(() -> new UserInformException(String
                    .format("Ticket not found with id [%s]", shurjoPaymentVerifyResponse.getSpTxnId())));
    var patientRegInfoDto = this.getPatientRegInfoDto(
            PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
    );
    ShurjoPayPaymentResponse shurjoPayPaymentResponse = shurjoPaymentService.paymentRequest(patientRegInfoDto, ticket);
    ticket.setPaidFlag(Boolean.FALSE);
    ticket.setOnlineTransactionId(shurjoPayPaymentResponse.getSpTxnId());
    ticketRepository.save(ticket);
    var rest = new ShurjoPaymentRetryResponse();
    BeanUtils.copyProperties(shurjoPayPaymentResponse, rest);
    return rest;
  }

  @org.springframework.transaction.annotation.Transactional
  public void callBillingInvoiceSaveForTicket(Ticket ticket, PatientRegInfoDto patientRegInfoDto, PaymentTypeEnum paymentType) {
    List<FeeSetupDto> feeSetupDtoList = billingSupport.getFeeAmount(FeeSetupSearchDto.builder()
            .feeTypeKeyList(List.of(FeeType.OPD_GENERAL_TICKET_FEE,
                    FeeType.OPD_PRIVILEGE_TICKET_FEE,
                    FeeType.OPD_EMERGENCY_GENERAL_TICKET_FEE,
                    FeeType.OPD_EMERGENCY_PRIVILEGE_TICKET_FEE))
            .build());
    BigDecimal ticketPrice;
    FeeSetupDto obj;
    InvoiceCreationSource invoiceCreationSource;
    boolean isFree = false;
    if (ticket.getTicketType().equals(TicketType.OPD_GENERAL)) {
      obj = feeSetupDtoList.stream()
              .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_GENERAL_TICKET_FEE)).findFirst()
              .orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
      ticketPrice = BigDecimal.valueOf(obj.getAmount());
      invoiceCreationSource = InvoiceCreationSource.TICKET_OPD_GENERAL;
    } else if (ticket.getTicketType().equals(TicketType.OPD_FREE)) {
      obj = feeSetupDtoList.stream()
              .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_PRIVILEGE_TICKET_FEE)).findFirst()
              .orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
      ticketPrice = BigDecimal.valueOf(obj.getAmount());
      invoiceCreationSource = InvoiceCreationSource.TICKET_OPD_PRIVILEGE;
      isFree = true;
    } else if (ticket.getTicketType().equals(TicketType.EMERGENCY_GENERAL)) {
      obj = feeSetupDtoList.stream()
              .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_EMERGENCY_GENERAL_TICKET_FEE))
              .findFirst().orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
      ticketPrice = BigDecimal.valueOf(obj.getAmount());
      invoiceCreationSource = InvoiceCreationSource.TICKET_EMERGENCY_GENERAL;
    } else if (ticket.getTicketType().equals(TicketType.EMERGENCY_FREE)) {
      obj = feeSetupDtoList.stream()
              .filter(feeSetupDto -> feeSetupDto.getFeeTypeKey().equals(FeeType.OPD_EMERGENCY_PRIVILEGE_TICKET_FEE))
              .findFirst().orElseThrow(() -> new UserInformException("Ticket bill setup not found"));
      ticketPrice = BigDecimal.valueOf(obj.getAmount());
      invoiceCreationSource = InvoiceCreationSource.TICKET_EMERGENCY_PRIVILEGE;
      isFree = true;
    } else {
      throw new UserInformException("unknown invoice source");
    }


    if (Objects.nonNull(ticket) && Objects.nonNull(ticket.getPrice())) {
      System.out.println("ticket.getPrice() " + ticket.getPrice());
    } else {
      throw new UserInformException("Ticket price is not available");
    }
    if (Objects.nonNull(ticketPrice) && Objects.nonNull(ticketPrice.doubleValue())) {
      System.out.println("ticketPrice.doubleValue() " + ticketPrice.doubleValue());
    } else {
      throw new UserInformException("Setup Ticket price");
    }

    if (ticket.getPrice() != ticketPrice.doubleValue()) {
      throw new UserInformException("Ticket price and payment amount are not same!!!");
    }
    InvoiceDto invoiceDto = InvoiceDto.builder()
            .paymentTypeEnumKey(paymentType)
            .invoiceCreationSource(invoiceCreationSource)
            .totalBill(ticketPrice)
            .totalGivenDiscount(BigDecimal.ZERO)
            .netPayable(ticketPrice)
            .netCollection(ticketPrice)
            .totalDiscountPercent(0d)
            .totalDiscountAmount(BigDecimal.ZERO)
            .totalAdjustmentPercent(0d)
            .totalAdjustmentAmount(BigDecimal.ZERO)
            .patientId(patientRegInfoDto.getId())
            .patientRegId(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientRegId())
            .patientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName())
            .dob(!StringUtils.isEmpty(patientRegInfoDto.getPatientRegInfoBasicDto().getDob())
                    ? LocalDate.parse(patientRegInfoDto.getPatientRegInfoBasicDto().getDob()) : null)
            .contactNumber(patientRegInfoDto.getPatientRegInfoContactDto().getPhoneNumber())
            .patientTypeEnumKey(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumKey())
            .patientTypeEnumValue(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientTypeEnumValue())
            .genderId(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderId())
            .genderName(patientRegInfoDto.getPatientRegInfoBasicDto().getGenderName())
            .bloodGroupId(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupId())
            .bloodGroupName(patientRegInfoDto.getPatientRegInfoBasicDto().getBloodGroupName())
            .isFree(isFree)
            .build();
    invoiceDto.setInvoiceDetailDtoList(
            List.of(new InvoiceDetailDto()
                    .setTestId(obj.getId())
                    .setRate(ticketPrice)
                    .setDiscountPercentage(0d)
                    .setDiscountAmount(BigDecimal.ZERO)
                    .setGivenDiscount(BigDecimal.ZERO)
                    .setCollection(ticketPrice)
                    .setPayable(ticketPrice)
                    .setItemQuantity(1.0)
                    .setApprovedIndicator(false)
                    .setCancelIndicator(false)
                    .setDraftIndicator(false)
                    .setPerformedIndicator(false)
                    .setAdjustmentPercent(0d)
                    .setAdjustmentAmount(BigDecimal.ZERO)
                    .setInvoiceReferenceTypeKey(InvoiceReferenceType.TICKET)
                    .setReferenceId(ticket.getId())
                    .setReferenceNcId(ticket.getTicketNcId())
                    .setDepartmentId(ticket.getDepartmentId())
                    .setDepartmentName(ticket.getDepartmentName())
                    .setSelectedIndicator(true)
            )
    );
    var invoiceDtoResponse = billingSupport.saveTicketInvoice(invoiceDto);
    final QTicket qTicket = QTicket.ticket;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    jpaQueryFactory.update(qTicket)
            .set(qTicket.invoiceId, invoiceDtoResponse.getId())
            .set(qTicket.invoiceNcId, invoiceDtoResponse.getInvoiceNcId())
            .set(qTicket.invoiceDate, invoiceDtoResponse.getInvoiceDate())
            .set(qTicket.lastModifiedBy, this.getCurrentUserId())
            .set(qTicket.lastModifiedDate, LocalDateTime.now())
            .where(qTicket.id.eq(ticket.getId()))
            .execute();
  }

  public String getCurrentUserId() {
    String username = "";
    if (Optional.ofNullable(currentEmployeeProvider.getCurrentEmployee()).isPresent()) {
      username = currentEmployeeProvider.getCurrentEmployee().getId();
    } else {
      username = currentPatientAccountProvider.getCurrentPatientAccount().getId();
    }
    return username;
  }

  @org.springframework.transaction.annotation.Transactional
  //can buy one ticket in one department today
  public boolean patientCanBuyCheck(TicketDto ticketDto) {
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    List<Ticket> ticketList = query.from(ticket)
            .where(
                    ticket.ticketDate.eq(LocalDate.now())
                            .and(ticket.patientRegId.eq(ticketDto.getPatientRegId()))
                            .and(ticket.departmentId.eq(ticketDto.getDepartmentId()))
                            .and(ticket.enabled.eq(true))
                            .and(ticket.ticketStatus.ne(TicketStatus.Invalid))
            )
            .fetch();
    if (CollectionUtils.isEmpty(ticketList)) {
      return true;
    }
    throw new UserInformException("Patient can not buy more then one ticket a day for " + ticketDto.getDepartmentName());
  }


  private List<Ticket> patientDailyTicketList(TicketDto ticketDto) {
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    return query.from(ticket)
            .where(
                    ticket.ticketDate.eq(LocalDate.now())
                            .and(ticket.patientRegId.eq(ticketDto.getPatientRegId()))
                            .and(ticket.enabled.eq(true))
            )
            .fetch();
  }

  private String generateTicketNcId() {
    //todo: need to implement with distributed lock
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String ticketValue = "T" + "01" + year + month;
      var ticketDb = this.getFirstTicketByTicketNcId(ticketValue);
      String ticketIdAuto;
      if (null != ticketDb) {
        ticketIdAuto = ticketValue + StringUtil.joinerStringLastPartIncrement(ticketDb.getTicketNcId(), 7, 1);
      } else {
        ticketIdAuto = ticketValue + StringUtil.intToZeroAddedString(1, 7);
      }
      return ticketIdAuto;
    }
  }

  private Ticket getFirstTicketByTicketNcId(String ticketValue) {
    synchronized (this) {
      final QTicket ticket = QTicket.ticket;
      final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
      return query.from(ticket)
              .where(ticket.ticketNcId.like("%" + ticketValue + "%"))
              .orderBy(ticket.ticketNcId.desc())
              .fetchFirst();
    }
  }

  public TicketResponse getTicketById(String id) {
    var ticket = entityValidationService.validateTicket(id);
    var patientRegInfoDto = this.getPatientRegInfoDto(
            PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
    );
    return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
  }

  @org.springframework.transaction.annotation.Transactional
  public TicketResponse updateTicketById(String id, TicketDto ticketDto) {
    final QTicket qTicket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    var ticketForThisPatient = query.from(qTicket)
            .where(qTicket.id.eq(ticketDto.getId())).fetchFirst();
    if (!Objects.equals(ticketForThisPatient.getDepartmentId(), ticketDto.getDepartmentId())) {
      final JPAQuery<Ticket> query2 = new JPAQuery<>(entityManager);
      var ticketListForToday = query2.from(qTicket)
              .where(
                      qTicket.ticketDate.eq(LocalDate.now())
                              .and(qTicket.patientId.eq(ticketDto.getPatientId()))
                              .and(qTicket.departmentId.eq(ticketDto.getDepartmentId()))
                              .and(qTicket.enabled.eq(true))
              )
              .fetch();
      if (ticketListForToday.size() > 0) {
        throw new UserInformException("Patient can not buy more then one ticket a day for " + ticketDto.getDepartmentName());
      }
    }
    var ticket = entityValidationService.validateTicket(id);
    if (ticket.getTicketStatus() == TicketStatus.Pending) {
      var patientRegInfoDto = this.getPatientRegInfoDto(
              PatientRegistrationSearch.builder().patientRegId(ticketDto.getPatientRegId()).build()
      );
      ticket.setPreviousDepartmentId(ticket.getDepartmentId());
      ticket.setPreviousDepartmentName(ticket.getDepartmentName());
      ticket.setDepartmentId(ticketDto.getDepartmentId());
      ticket.setDepartmentName(ticketDto.getDepartmentName());
      ticket.setUserInputForChiefComplaint(ticketDto.getUserInputForChiefComplaint());
      ticket.setOpdLookupDetailIdForChiefComplaint(ticketDto.getOpdLookupDetailIdForChiefComplaint());
      ticket.setOpdLookupDetailNameForChiefComplaint(ticketDto.getOpdLookupDetailNameForChiefComplaint());
      ticket.setOpdLookupDetailNcIdForChiefComplaint(ticketDto.getOpdLookupDetailNcIdForChiefComplaint());
      ticket = ticketRepository.save(ticket);
      return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDto);
    } else {
      throw new UserInformException("You can not update the ticket. Ticket is invalid or Already have an appointment for this ticket.");
    }
  }

  public Page<TicketResponse> searchTicketPageForPatient(TicketSearchDto searchDto) {
    var patientRegInfoDtoList = this.getPatientRegInfoListForPatient(
            PatientRegistrationSearch.builder().
                    patientAccountId(currentPatientAccountProvider.getCurrentPatientAccount().getId())
                    .page(searchDto.getPage())
                    .size(searchDto.getSize())
                    .build()
    );
    var patientIdList = patientRegInfoDtoList.stream()
            .map(p -> p.getId())
            .distinct()
            .collect(Collectors.toList());
    searchDto.setPatientIdList(patientIdList);
    Predicate predicate = getTicketPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TicketSortKey.sortKeyMap);
    final QTicket t = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Ticket.class));
    var ticketList = querydsl.applySorting(pageable.getSort(), query)
            .from(t)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();
    var resultList = ticketList.stream()
            .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<TicketResponse> searchTicketPage(TicketSearchDto searchDto) {
    Predicate predicate = getTicketPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, TicketSortKey.sortKeyMap);
    final QTicket t = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Ticket.class));
    var ticketList = querydsl.applySorting(pageable.getSort(), query)
            .from(t)
            .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
            .fetch();
    var patientRegIdList = ticketList.stream()
            .map(ticket -> ticket.getPatientRegId())
            .distinct()
            .collect(Collectors.toList());
    var patientRegInfoDtoList = this.getPatientRegInfoList(
            PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );
    var resultList = ticketList.stream()
            .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
            .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  /*public Page<TicketResponse> searchTicketList(TicketSearchDto searchDto) {
    Predicate predicate = getTicketPredicate(searchDto);
    Sort sort = getSort(searchDto, FavoriteSortKey.sortKeyMap);
    final QTicket t = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Ticket.class));
    var ticketList = querydsl.applySorting(sort, query)
      .from(t)
      .where(predicate)
      .fetch();
    var patientRegIdList = ticketList.stream()
      .map(ticket -> ticket.getPatientRegId())
      .distinct()
      .collect(Collectors.toList());
    var patientRegInfoDtoList = this.getPatientRegInfoList(
      PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );
    var resultList = ticketList.stream()
      .map(ticket -> this.prepareTicketResponseDto(ticket, patientRegInfoDtoList))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }*/

  public TicketResponse prepareTicketResponseDto(Ticket ticket, List<PatientRegInfoDto> patientRegInfoDtoList) {
    var patientRegInfoDtoOptional = patientRegInfoDtoList.stream()
            .filter(patientRegInfoDtoT -> Objects.equals(patientRegInfoDtoT.getPatientRegInfoBasicDto().getPatientRegId(), ticket.getPatientRegId()))
            .findFirst();
    if (patientRegInfoDtoOptional.isEmpty()) {
      throw new UserInformException("Patient not found with ticket id " + ticket.getId());
    }
    return TicketTransform.prepareTicketResponse(ticket, patientRegInfoDtoOptional.get());
  }

  public PatientRegInfoDto getPatientRegInfoDto(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfo(patientRegistrationSearch);
  }

  public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfoList(patientRegistrationSearch);
  }

  public List<PatientRegInfoDto> getPatientRegInfoListForPatient(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfoListForPatient(patientRegistrationSearch);
  }

  public byte[] generateRegistrationTicket(TicketSearchDto searchDto) throws Exception {
    InputStream reportFile = functionInputStream.apply("/reports/jrxml/opd_registration_ticket_bn.jrxml");
    if (searchDto.getLanguage().equals(LanguageEnum.EN)) {
      reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_registration_ticket_en.jrxml");
    }
    TicketResponse ticketResponse = getTicketById(searchDto.getTicketId());
    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("age", getAge(getDate(ticketResponse.getDob()), today(), AGE_SHORT_FORMATTER));
    params.put("price", ticketResponse.getPrice().toString());
    params.put("ticketNo", ticketResponse.getTicketNcId());
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);
    params.put("appointmentDate", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd/MM/yyyy"));
    params.put("preparedAt", reportResourceService.getCurrentDateTime());
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(ticketResponse)));
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] generateEmergencyRegistrationTicket(TicketSearchDto searchDto) throws Exception {
    InputStream reportFile = functionInputStream.apply("/reports/jrxml/emergency_registration_ticket_bn.jrxml");
    TicketResponse ticketResponse = getTicketById(searchDto.getTicketId());
    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("age", getAge(getDate(ticketResponse.getDob()), today(), AGE_SHORT_FORMATTER));
    params.put("price", ticketResponse.getPrice().toString());
    params.put("ticketNo", ticketResponse.getTicketNcId());
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);
    params.put("appointmentDate", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd/MM/yyyy"));
    params.put("preparedAt", reportResourceService.getCurrentDateTime());
    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(ticketResponse)));
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  @org.springframework.transaction.annotation.Transactional
  public void updateTicketStatus(String id, TicketStatus status) {
    var ticket = entityValidationService.validateTicket(id);
    ticket.setTicketStatus(status);
    ticketRepository.save(ticket);
  }

  public byte[] generateEmergencyTicketCollectionSummaryReport(TicketSearchDto searchDto) throws JRException {
    searchDto.setPaidFlag(Boolean.TRUE);
    List<Ticket> ticketList = ticketQueryService.getTicketList(searchDto);
    Map<LocalDate, List<Ticket>> groupByTicketDateMap = TicketTransform.groupByTicketDate(ticketList);
    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(
            TicketTransform.getDistinctCreatedById(ticketList));
    List<TicketCollectionSummaryReportDto> ticketCollectionSummaryReportDtoList = groupByTicketDateMap.entrySet().stream()
            .map(itm -> {
              Map<String, List<Ticket>> groupByUserMap = TicketTransform.groupByCreatedBy(itm.getValue());
              return groupByUserMap.entrySet().stream()
                      .map(user -> {
                        List<Ticket> userTicketList = user.getValue();
                        Ticket ticketInfo = TicketTransform.getTicket(userTicketList);
                        return TicketCollectionSummaryReportDto.builder()
                                .ticketDate(ticketInfo.getTicketDate())
                                .ticketFormattedDate(DateUtility
                                        .getStringFromDate(ticketInfo.getTicketDate(), DATE_PATTERN))
                                .totalTicketCount(TicketTransform.getTotalTicketCount(userTicketList))
                                .totalTicketCollection(TicketTransform.getTotalTicketCollection(userTicketList))
                                .collectedById(ticketInfo.getCreatedBy())
                                .collectedByName(employeeDtoMap.containsKey(ticketInfo.getCreatedBy()) ?
                                        employeeDtoMap.get(ticketInfo.getCreatedBy()).getFullName() : "")
                                .build();
                      }).collect(Collectors.toList());
            }).flatMap(List::stream)
            .sorted(Comparator.comparing(TicketCollectionSummaryReportDto::getTicketDate, Comparator.nullsFirst(Comparator.naturalOrder())))
            .collect(Collectors.toList());

    InputStream reportFile = functionInputStream.apply("/reports/jrxml/opd_ticket_collection_summary_report.jrxml");
    Map<String, Object> params = new HashMap<>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("billType", ObjectUtils.isNotEmpty(searchDto.getBillType()) ? searchDto.getBillType().getValue() : "All");
    params.put("collectedByName", StringUtils.isNotEmpty(searchDto.getCreatedBy()) ? searchDto.getCreatedByName() : "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", org.apache.commons.collections.CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList));

    JasperPrint jasperPrint = JasperFillManager
            .fillReport(JasperCompileManager.compileReport(reportFile), params,
                    org.apache.commons.collections.CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList)
                            ? new JRBeanCollectionDataSource(ticketCollectionSummaryReportDtoList) : new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

}
