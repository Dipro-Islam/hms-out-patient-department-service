package co.egen.somch.opd.service;

import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.dto.registration_service.PrintTypeEnum;
import co.egen.somch.common.enums.clinical_service.PatientAdmissionStatus;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.enums.opd_service.TicketStatus;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.AppointmentSerialSlipDto;
import co.egen.somch.opd.controller.request_dto.AppointmentStatusUpdateDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.response_dto.AppointmentRoomSummeryResponse;
import co.egen.somch.opd.dto.report.AppointmentDailyReportDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.proxy.EmployeeInfoService;
import co.egen.somch.opd.proxy.clinical_service.support.ClinicalSupport;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.repository.ReferredAppointmentInfoRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.AppointmentSortKey;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.query.AppointmentQueryService;
import co.egen.somch.opd.service.transform.AppointmentReportTransform;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import co.egen.somch.opd.service.validator.TicketValidatorService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.AppointmentPredicateService.getAppointmentPredicate;
import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointment;
import static java.time.temporal.ChronoUnit.DAYS;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentService {

  private final EntityManager entityManager;
  private final EntityValidationService entityValidationService;
  private final AppointmentRepository appointmentRepository;
  private final ReferredAppointmentInfoRepository referredAppointmentInfoRepository;
  private final ReportResourceService reportResourceService;
  private final RegistrationSupport registrationSupport;
  private final TicketService ticketService;
  private final EmployeeInfoService employeeInfoService;
  private final CurrentPatientAccountProvider currentPatientAccountProvider;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final AppointmentQueryService appointmentQueryService;
  private final TicketValidatorService ticketValidatorService;
  private final DoctorQueueDisplayService doctorQueueDisplayService;
  private final ClinicalSupport clinicalSupport;

  private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;

  public AppointmentResponse saveAppointment(AppointmentDto appointmentDto) {
    synchronized (this) {
      Ticket ticket = entityValidationService.validateTicket(appointmentDto.getTicketId());

      ticketValidatorService.ifTicketNotPaidThrow(ticket);

      if (ticketValidityCheckForAppointment(ticket)) {
        if (patientCanAppointmentCheck(appointmentDto) || !StringUtils.isEmpty(appointmentDto.getReferredAppointmentInfoId())) {

          var patientRegInfoDto = this.getPatientRegInfoDto(
            PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
          );

          //todo: need to implement with distributed lock
          appointmentDto.setAppointmentNcId(this.generateAppointmentNcId());
          appointmentDto.setSerialNo(this.getAppointmentSerialNo(appointmentDto));
          appointmentDto.setAppointmentStatus(AppointmentStatus.Pending);

          Appointment appointment = prepareAppointment(appointmentDto,patientRegInfoDto);
          appointment.setTicket(ticket);
          appointment.setTicketNcId(ticket.getTicketNcId());
          appointmentRepository.save(appointment);
          ticketService.updateTicketStatus(appointmentDto.getTicketId(), TicketStatus.Appointed);

          if (!StringUtils.isEmpty(appointmentDto.getReferredAppointmentInfoId())) {
            final QReferredAppointmentInfo qReferredAppointmentInfo = QReferredAppointmentInfo.referredAppointmentInfo;
            final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
            var referredAppointmentInfo = query.from(qReferredAppointmentInfo)
              .where(
                qReferredAppointmentInfo.id.eq(appointmentDto.getReferredAppointmentInfoId())
              )
              .fetchFirst();
            referredAppointmentInfo.setIsAppointed(true);
            referredAppointmentInfoRepository.save(referredAppointmentInfo);
          }

          return AppointmentTransform.prepareAppointmentResponse(appointment, patientRegInfoDto);
        } else {
          //todo: need to throw custom exception in here
          throw new UserInformException("Patient can not have more then one appointment a day.");
        }
      } else {
        //todo: need to throw custom exception in here
        throw new UserInformException("Ticket is invalid.");
      }
    }
  }

  public boolean ticketValidityCheckForAppointment(Ticket ticket) {

    if (Objects.equals(ticket.getTicketStatus(), TicketStatus.Invalid)) {
      throw new UserInformException("Ticket is invalid, So can not do appointment");
    }
    if (!ticket.getPaidFlag().equals(true)) {
      throw new UserInformException("Ticket is not paid");
    }
    if (DAYS.between(LocalDate.now(), ticket.getTicketDate()) > 3) {
      throw new UserInformException("Ticket is bought more then 3 days earlier");
    }
    final QAppointment qAppointment = QAppointment.appointment;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    var t = query.from(qAppointment)
      .where(
        qAppointment.ticketId.eq(ticket.getId())
          .and(qAppointment.appointmentDate.eq(LocalDate.now()))
      )
      .fetchFirst();
    if (Objects.nonNull(t) && CollectionUtils.isEmpty(t.getReferredAppointmentInfoList())) {
      throw new UserInformException("This ticket is already used today");
    }
    return true;
  }

  private String generateAppointmentNcId() {
    //todo: need to implement with distributed lock
    synchronized (this) {
      LocalDate localDate = LocalDate.now();
      String year = localDate.format(DateTimeFormatter.ofPattern("yy"));
      String month = localDate.format(DateTimeFormatter.ofPattern("MM"));
      String appointmentValue = "S" + "01" + year + month;
      var appointmentDb = this.getFirstTicketByTicketNcId(appointmentValue);
      String appointmentIdAuto;
      if (null != appointmentDb) {
        appointmentIdAuto = appointmentValue + StringUtil.joinerStringLastPartIncrement(appointmentDb.getAppointmentNcId(), 7, 1);
      } else {
        appointmentIdAuto = appointmentValue + StringUtil.intToZeroAddedString(1, 7);
      }
      return appointmentIdAuto;
    }

  }

  private Appointment getFirstTicketByTicketNcId(String appointmentValue) {
    synchronized (this) {
      final QAppointment appointment = QAppointment.appointment;
      final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
      return query.from(appointment)
        .where(
          appointment.appointmentNcId.like("%" + appointmentValue + "%")
        )
        .orderBy(appointment.appointmentNcId.desc())
        .fetchFirst();
    }
  }


  private boolean patientCanAppointmentCheck(AppointmentDto appointmentDto) {
    //one appointment per department daily
    if (CollectionUtils.isEmpty(this.patientDepartmentWiseDailyAppointmentList(appointmentDto))) {
      return true;
    }
    return false;
  }

  private List<Appointment> patientDepartmentWiseDailyAppointmentList(AppointmentDto appointmentDto) {

    final QAppointment appointment = QAppointment.appointment;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);

    return query.from(appointment)
      .where(
        appointment.appointmentDate.eq(LocalDate.now())
          .and(appointment.patientRegId.eq(appointmentDto.getPatientRegId()))
          .and(appointment.departmentId.eq(appointmentDto.getDepartmentId()))
          .and(appointment.enabled.eq(true))
      )
      .fetch();
  }

  public PatientRegInfoDto getPatientRegInfoDto(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfo(patientRegistrationSearch);
  }

  public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfoList(patientRegistrationSearch);
  }

  private Integer getAppointmentSerialNo(AppointmentDto appointmentDto) {
    synchronized (this) {
      //todo: need to implement distributed lock

      final QAppointment appointment = QAppointment.appointment;
      final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
      Appointment appointmentDb = query.from(appointment)
        .where(
          appointment.appointmentDate.eq(appointmentDto.getAppointmentDate() != null ? appointmentDto.getAppointmentDate() : LocalDate.now())
            .and(appointment.departmentId.eq(appointmentDto.getDepartmentId()))
            .and(appointment.roomId.eq(appointmentDto.getRoomId()))
          //.and(appointment.doctorId.eq(appointmentDto.getDoctorId()))
        )
        .orderBy(appointment.serialNo.desc())
        .fetchFirst();

      if (null == appointmentDb) {
        return 1;
      } else {
        return appointmentDb.getSerialNo() + 1;
      }
    }
  }

  public AppointmentResponse getAppointmentById(String id) throws Exception {
    Appointment appointment = entityValidationService.validateAppointment(id);
    Ticket ticket = entityValidationService.validateTicket(appointment.getTicketId());
    appointment.setTicket(ticket);

    var patientRegInfoDto = this.getPatientRegInfoDto(
      PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
    );

    return AppointmentTransform.prepareAppointmentResponse(appointment, patientRegInfoDto);
  }

  public void appointmentStatusUpdate(AppointmentStatusUpdateDto appointmentStatusUpdateDto) {
    Appointment appointment = entityValidationService.validateAppointment(appointmentStatusUpdateDto.getId());
    if (!Objects.equals(appointment.getPrescribingById(), currentEmployeeProvider.getCurrentEmployee().getId())
      && appointment.getAppointmentStatus().equals(AppointmentStatus.Prescribing)
      && ChronoUnit.SECONDS.between(appointment.getPrescribingAt(), LocalDateTime.now()) < 30 * 60) {
      throw new UserInformException(appointment.getPrescribingByName()
        + " is prescribing now, so wait 30 minutes");
    }
    appointment.setAppointmentStatus(appointmentStatusUpdateDto.getAppointmentStatus());
    appointment.setPrescribingAt(LocalDateTime.now());
    appointment.setPrescribingById(currentEmployeeProvider.getCurrentEmployee().getId());
    appointment.setPrescribingByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    appointmentRepository.save(appointment);
    doctorQueueDisplayService.updateFromPrescription(appointment);
  }

  /*    public AppointmentResponse updateAppointmentById(String id, AppointmentDto appointmentDto) {
   *//*        Appointment appointment = entityValidationService.validateAppointment(id);
        var ref = new Object() {
            Appointment updatedAppointment;
        };
        //AppointmentType appointmentType = AppointmentType.parse(appointmentRequest.getAppointmentStatus());
        appointment.setDepartmentId(appointmentRequest.getDepartmentId());
        appointment.setRoomId(appointmentRequest.getRoomId());
        appointment.setTicket(entityValidationService.validateTicket(appointmentRequest.getTicketId()));
        //appointment.setAppointmentDate(getDateTime(appointmentRequest.getAppointmentDate(), YYYY_MM_DD_TIME));
        appointment.setMajorComplaint(appointmentRequest.getMajorComplaint());
        //appointment.setAppointmentStatus(appointmentType.getValue());
        ref.updatedAppointment = appointmentRepository.save(appointment);*//*

        if(isAppointmentUsed(appointmentType)){
            Ticket ticket = entityValidationService.validateTicket(appointmentRequest.getTicketId());
            ticket.setTicketTypeEnumKey(TicketType.INVALID);
        }
        return new AppointmentResponse();//appointmentTransform.prepareAppointmentResponse(ref.updatedAppointment);
    }*/
  public Appointment updateAppointmentStatusForPrescriptionSaveAndUpdate(String appointmentId) {
    Appointment appointment = entityValidationService.validateAppointment(appointmentId);
    appointment.setAppointmentStatus(AppointmentStatus.Prescribed);
    appointment.setPrescribedAt(LocalDateTime.now());
    appointment.setPrescribedById(currentEmployeeProvider.getCurrentEmployee().getId());
    appointment.setPrescribedByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
    return appointmentRepository.save(appointment);
  }

  public Page<AppointmentResponse> getAllAppointmentList(AppointmentSearchDto searchDto) {
    Predicate predicate = getAppointmentPredicate(searchDto);

    final QAppointment appointment = QAppointment.appointment;
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    var appointmentList = query.from(appointment)
      .leftJoin(appointment.ticket, ticket)
      .where(predicate)
      .fetch();

    var patientRegIdList = appointmentList.stream()
      .map(apnt -> apnt.getTicket().getPatientRegId())
      .distinct()
      .collect(Collectors.toList());

    var patientRegInfoDtoList = this.getPatientRegInfoList(
      PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );

    var resultList = appointmentList.stream()
      .map(apnt -> this.prepareAppointmentResponse(apnt, patientRegInfoDtoList))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList);
  }

  public Page<AppointmentResponse> searchAppointment(AppointmentSearchDto searchDto) {
    Predicate predicate = getAppointmentPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, AppointmentSortKey.sortKeyMap);

    final QAppointment appointment = QAppointment.appointment;
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Appointment.class));
    var appointmentList = querydsl.applySorting(pageable.getSort(), query)
      .from(appointment)
      .leftJoin(appointment.ticket, ticket)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();

    var patientRegIdList = appointmentList.stream()
      .map(apnt -> apnt.getTicket().getPatientRegId())
      .distinct()
      .collect(Collectors.toList());

    var patientRegInfoDtoList = this.getPatientRegInfoList(
      PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build()
    );

    var appointmentResponseList = appointmentList.stream()
      .map(appointment1 -> this.prepareAppointmentResponse(appointment1, patientRegInfoDtoList))
      .filter(Objects::nonNull)
      .collect(Collectors.toList());

    /*var appointmentIdList= appointmentList.stream().map(e-> e.getId()).collect(Collectors.toList());

    final QPrescription qPrescription = QPrescription.prescription;
    final JPAQuery<Prescription> prescriptionJPAQuery = new JPAQuery<>(entityManager);
    var prescriptionList = prescriptionJPAQuery.from(qPrescription)
      .where(qPrescription.appointmentId.in(appointmentIdList))
      .fetch();

    var appointmentResponseListWithPrescription =appointmentResponseList
      .stream().map(e-> {
        var p = this.getPrescription(prescriptionList,e);
        if(Objects.nonNull(p)){
          return e.setPrescriptionId(p.getId()).setPrescriptionNcId(p.getPrescriptionNcId());
        }
        return e;
      }).collect(Collectors.toList());*/

    return new PageImpl<>(appointmentResponseList, pageable, query.fetchCount());
  }


  /*public Prescription getPrescription(List<Prescription> prescriptionList,AppointmentResponse appointmentResponse){
    return prescriptionList.stream().filter(e-> Objects.equals(e.getId(),appointmentResponse.getPrescriptionId()))
      .findFirst().orElse(null);
  }*/


  public Page<AppointmentResponse> searchAppointmentForPatient(AppointmentSearchDto searchDto) {
    var patientRegInfoDtoList = this.getPatientRegInfoListForPatient(
      PatientRegistrationSearch.builder()
        .patientAccountId(currentPatientAccountProvider.getCurrentPatientAccount().getId())
        .page(0)
        .size(500)
        .build()
    );

    var patientIdList = patientRegInfoDtoList.stream()
      .map(p -> p.getId())
      .distinct()
      .collect(Collectors.toList());

    searchDto.setPatientIdList(patientIdList);

    Predicate predicate = getAppointmentPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, AppointmentSortKey.sortKeyMap);

    final QAppointment appointment = QAppointment.appointment;
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(Appointment.class));
    var appointmentList = querydsl.applySorting(pageable.getSort(), query)
      .from(appointment)
      .leftJoin(appointment.ticket, ticket)
      .where(predicate)
      //.orderBy(appointment.createdDate.desc())
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();

    var resultList = appointmentList.stream()
      .map(appointment1 -> this.prepareAppointmentResponse(appointment1, patientRegInfoDtoList))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public List<PatientRegInfoDto> getPatientRegInfoListForPatient(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfoListForPatient(patientRegistrationSearch);
  }


  private AppointmentResponse prepareAppointmentResponse(Appointment appointment, List<PatientRegInfoDto> patientRegInfoDtoList) {
    var patientRegInfoDto = patientRegInfoDtoList.parallelStream()
      .filter(patientRegInfoDto1 ->
        Objects.nonNull(patientRegInfoDto1)
          && Objects.nonNull(patientRegInfoDto1.getPatientRegInfoBasicDto())
          && Objects.nonNull(patientRegInfoDto1.getPatientRegInfoBasicDto().getPatientRegId())
          && Objects.nonNull(appointment)
          && Objects.nonNull(appointment.getTicket())
          && Objects.nonNull(appointment.getTicket().getPatientRegId())
          && Objects.equals(patientRegInfoDto1.getPatientRegInfoBasicDto().getPatientRegId(), appointment.getTicket().getPatientRegId())
      )
      .findFirst();
    return patientRegInfoDto.map(e -> AppointmentTransform.prepareAppointmentResponse(appointment, e)).orElse(null);
  }

  public List<String> getAllDepartmentForLoginEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    return registrationSupport.getAllEmployeeDepartmentByEmployeeId(resourceWiseAccessEnumList).stream()
      .map(de -> de.getDepartmentId())
      .distinct()
      .collect(Collectors.toList());
  }


  public List<AppointmentRoomSummeryResponse> appointmentRoomSummery(String departmentId) {

    final QAppointment appointment = QAppointment.appointment;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    var appointmentList = query.from(appointment)
      .where(
        appointment.departmentId.eq(departmentId)
          .and(appointment.appointmentDate.eq(LocalDate.now()))
      )
      .fetch();

    var groupByRoom = appointmentList.stream()
      .collect(Collectors.groupingBy(item -> item.getRoomId()));

    var result = groupByRoom.entrySet().stream()
      .map(itm -> {
        var groupByStatus = itm.getValue().stream()
          .collect(Collectors.groupingBy(item -> item.getAppointmentStatus()));

        var totalPending = groupByStatus.containsKey(AppointmentStatus.Pending) ? groupByStatus.get(AppointmentStatus.Pending).size() : 0;
        var totalPrescribing = groupByStatus.containsKey(AppointmentStatus.Prescribing) ? groupByStatus.get(AppointmentStatus.Prescribing).size() : 0;
        var totalPrescribed = groupByStatus.containsKey(AppointmentStatus.Prescribed) ? groupByStatus.get(AppointmentStatus.Prescribed).size() : 0;

        return AppointmentRoomSummeryResponse.builder()
          .roomId(itm.getKey())
          .totalPending(totalPending + totalPrescribing)
          .totalPrescribed(totalPrescribed)
          .build();
      }).collect(Collectors.toList());

    return result;


/* do not delete plz


   final QAppointment appointment = QAppointment.appointment;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    var appointmentList = query.from(appointment)
        .where(
            appointment.departmentId.eq(departmentId)
                .and(appointment.appointmentDate.eq(LocalDate.now()))
        )
        .fetch();

    var groupByRoom = appointmentList.stream()
        .collect(Collectors.groupingBy(item -> item.getRoomId()));

    var result = groupByRoom.entrySet().stream()
        .map(itm -> {

          var groupByDoctor = itm.getValue().stream()
              .collect(Collectors.groupingBy(item -> item.getDoctorId()));

          return groupByDoctor.entrySet().stream()
              .map(abc -> {
                var groupByStatus = abc.getValue().stream()
                    .collect(Collectors.groupingBy(item -> item.getAppointmentStatus()));

                var totalPending = groupByStatus.containsKey(AppointmentStatus.Pending) ? groupByStatus.get(AppointmentStatus.Pending).size() : 0;
                var totalPrescribed = groupByStatus.containsKey(AppointmentStatus.Prescribed) ? groupByStatus.get(AppointmentStatus.Prescribed).size() : 0;

                return AppointmentRoomSummery.builder()
                    .roomId(itm.getKey())
                    .doctorId(abc.getKey())
                    .totalPending(totalPending)
                    .totalPrescribed(totalPrescribed)
                    .build();
              }).collect(Collectors.toList());

        }).collect(Collectors.toList());

    return result.stream().flatMap(item -> item.stream()).collect(Collectors.toList());*/
  }

  public byte[] generateDepartmentSerialSlip(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_department_serial_slip_bn.jrxml");

    AppointmentSerialSlipDto appointmentSerialSlipDto = AppointmentTransform
      .prepareAppointmentSerialSlipDto(getAppointmentById(searchDto.getAppointmentId()));

    var params = new HashMap<String, Object>();

    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);
    params.put("preparedAt", reportResourceService.getCurrentDateTime());

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(appointmentSerialSlipDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


  private boolean isAppointmentUsed(AppointmentStatus appointmentType) {
    return !appointmentType.equals(AppointmentStatus.Pending)
      && !appointmentType.equals(AppointmentStatus.Absent);
  }

  public void updateAllAppointmentDateToToday() {
    //todo need to remove the sevice. use it with caution. do not use it on production.
    var appointmentList = appointmentRepository.findAll();
    appointmentList.forEach(appointment -> {
      appointment.setAppointmentDate(LocalDate.now());
      appointmentRepository.save(appointment);
    });
  }


  public List<AppointmentDto> searchAppointmentDtoList(AppointmentSearchDto appointmentSearchDto) {
    Predicate predicate = getAppointmentPredicate(appointmentSearchDto);
    final QAppointment qAppointment = QAppointment.appointment;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
    var appointmentList = query.from(qAppointment)
      .where(predicate)
      .fetch();
    List<AppointmentDto> appointmentDtoList = appointmentList.stream()
      .map(a -> AppointmentTransform.prepareAppointmentDto(a))
      .collect(Collectors.toList());
    return appointmentDtoList;
  }


  public byte[] generateTicketAppointmentSlip(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = functionInputStream.apply("/reports/jrxml/ticketWithAppointmentSlipV1.jrxml");

    AppointmentSerialSlipDto appointmentSerialSlipDto = AppointmentTransform
      .prepareAppointmentSerialSlipDto(getAppointmentById(searchDto.getAppointmentId()));

    var params = new HashMap<String, Object>();

    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("preparedAt", reportResourceService.getCurrentDateTime());
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(appointmentSerialSlipDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] generateEmergencyDepartmentSerialSlip(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/emergency_department_serial_slip_bn.jrxml");

    AppointmentSerialSlipDto appointmentSerialSlipDto = AppointmentTransform
      .prepareAppointmentSerialSlipDto(getAppointmentById(searchDto.getAppointmentId()));

    var params = new HashMap<String, Object>();

    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);
    params.put("preparedAt", reportResourceService.getCurrentDateTime());

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(appointmentSerialSlipDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] downloadTicketAppointmentSlipForPrivileged(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = functionInputStream.apply("/reports/jrxml/ticketWithAppointmentSlipFreeV1.jrxml");

    AppointmentSerialSlipDto appointmentSerialSlipDto = AppointmentTransform
      .prepareAppointmentSerialSlipDto(getAppointmentById(searchDto.getAppointmentId()));

    var params = new HashMap<String, Object>();

    params.put("eGenerationLogo", reportResourceService.getResource(ReportResourceEnum.E_GENERATION_LOGO));
    params.put("marsLogo", reportResourceService.getResource(ReportResourceEnum.MARS_LOGO));
    params.put("preparedAt", reportResourceService.getCurrentDateTime());
    params.put("duplicate", searchDto.getPrintType().equals(PrintTypeEnum.DUPLICATE_PRINT) ? "Duplicate" : null);

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(appointmentSerialSlipDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] downloadDailyAppointmentPatientList(AppointmentSearchDto searchDto) throws Exception {


    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto)
      .stream()
      .filter(itm -> StringUtils.isNotEmpty(itm.getDepartmentId())
          && StringUtils.isNotEmpty(itm.getDepartmentName())
          && ObjectUtils.isNotEmpty(itm.getTicket())
          && ObjectUtils.isNotEmpty(itm.getTicket().getDob()))
      .collect(Collectors.toList());

    List<AppointmentDailyReportDto> reportDtoList = AppointmentReportTransform
      .toAppointmentDailyReportDtoList(appointmentList);

    var admissionSearchDto = AppointmentReportTransform.toPatientAdmissionInfoSearchDto(searchDto);

    List<PatientAdmissionInfoDto> admittedPatientList = clinicalSupport.searchPatientAdmissionInfo(admissionSearchDto);
    reportDtoList.addAll(AppointmentReportTransform
        .toAppointmentDailyReportDtoListFromPatientAdmissionInfoDto(admittedPatientList));

    Map<LocalDate, List<AppointmentDailyReportDto>> appointmentDailyReportDtoMap = reportDtoList.stream()
      .collect(Collectors.groupingBy(AppointmentDailyReportDto::getAppointmentDate));

    List<AppointmentDailyReportDto> appointmentDailyReportDtoList = appointmentDailyReportDtoMap.values()
      .stream()
      .map(AppointmentReportTransform::toGroupByDepartmentWiseAppointmentDailyReportDtoList)
      .flatMap(Collection::stream)
      .sorted(Comparator.comparing(AppointmentDailyReportDto::getAppointmentDate)
        .thenComparing(AppointmentDailyReportDto::getDepartmentName))
      .collect(Collectors.toList());

    InputStream reportFile = functionInputStream.apply("/reports/jrxml/opd_appointment_daily_patient_list.jrxml");

    var params = new HashMap<String, Object>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("appointmentStartDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("appointmentEndDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("preparedAt", reportResourceService.getCurrentDateTime());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", ObjectUtils.isNotEmpty(appointmentDailyReportDtoList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager
                    .compileReport(reportFile), params, new JRBeanCollectionDataSource(appointmentDailyReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


}
