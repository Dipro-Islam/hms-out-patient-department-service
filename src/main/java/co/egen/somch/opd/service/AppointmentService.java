package co.egen.somch.opd.service;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.service.ReportService;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.common.utill.StringUtil;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.AppointmentSerialSlipDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.response_dto.AppointmentRoomSummeryResponse;
import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.enums.AppointmentSortKey;
import co.egen.somch.opd.enums.AppointmentStatus;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegInfoDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.AppointmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ResourceUtils;

import javax.imageio.ImageIO;
import javax.persistence.EntityManager;
import java.io.File;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.AppointmentPredicateService.getAppointmentPredicate;
import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointment;

@Service
@Transactional
@AllArgsConstructor
public class AppointmentService {
  private final EntityManager entityManager;
  private final EntityValidationService entityValidationService;
  private final AppointmentRepository appointmentRepository;
  private final ReportService reportService;
  private final RegistrationSupport registrationSupport;
  private final TicketService ticketService;

  public AppointmentResponse saveAppointment(AppointmentDto appointmentDto) {
    synchronized (this) {
      Ticket ticket = entityValidationService.validateTicket(appointmentDto.getTicketId());
      if (ticketService.ticketValidityCheck(ticket)) {
        var patientRegInfoDto = this.getPatientRegInfoDto(
          PatientRegistrationSearch.builder().patientRegId(ticket.getPatientRegId()).build()
        );

        //todo: need to implement with distributed lock
        appointmentDto.setAppointmentNcId(this.generateAppointmentNcId());
        appointmentDto.setSerialNo(this.getAppointmentSerialNo(appointmentDto));
        appointmentDto.setAppointmentStatus(AppointmentStatus.Pending);

        Appointment appointment = prepareAppointment(appointmentDto);
        appointment.setTicket(ticket);
        appointment.setTicketNcId(ticket.getTicketNcId());
        appointmentRepository.save(appointment);

        return AppointmentTransform.prepareAppointmentResponse(appointment, patientRegInfoDto);
      } else {
        //todo: need to throw custom exception in here
        throw new NotFoundException("Ticket is invalid.");
      }
    }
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
          //.and(appointment.roomId.eq(appointmentDto.getRoomId()))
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
      .orderBy(appointment.createdDate.desc())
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

    var resultList = appointmentList.stream()
      .map(apnt -> this.prepareAppointmentResponse(apnt, patientRegInfoDtoList))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  private AppointmentResponse prepareAppointmentResponse(Appointment appointment, List<PatientRegInfoDto> patientRegInfoDtoList) {
    var patientRegInfoDto = patientRegInfoDtoList.stream()
      .filter(prid -> Objects.equals(prid.getPatientRegInfoBasicDto().getPatientRegId(), appointment.getTicket().getPatientRegId()))
      .findFirst()
      .get();
    return AppointmentTransform.prepareAppointmentResponse(appointment, patientRegInfoDto);
  }

  public List<String> getAllDepartmentForLoginEmployee() {
    return registrationSupport.getAllEmployeeDepartmentByEmployeeId().stream()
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
        var totalPrescribed = groupByStatus.containsKey(AppointmentStatus.Prescribed) ? groupByStatus.get(AppointmentStatus.Prescribed).size() : 0;

        return AppointmentRoomSummeryResponse.builder()
          .roomId(itm.getKey())
          .totalPending(totalPending)
          .totalPrescribed(totalPrescribed)
          .build();
      }).collect(Collectors.toList());

    return result;


/*    final QAppointment appointment = QAppointment.appointment;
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

  public byte[] generateDepartmentSerialSlip(String id) throws Exception {

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/opd_department_serial_slip_bn.jrxml");;

    var appointmentSerialSlipDto = AppointmentTransform.prepareAppointmentSerialSlipDto(getAppointmentById(id));

    Map<String, Object> params = new HashMap<>();

    InputStream eGenerationLogo = this.getClass().getResourceAsStream("/reports/images/eGeneration.png");
    InputStream marsLogo = this.getClass().getResourceAsStream("/reports/images/mars.png");

    params.put("eGenerationLogo", ImageIO.read(eGenerationLogo));
    params.put("marsLogo", ImageIO.read(marsLogo));
    params.put("preparedAt", DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd-MM-yyyy, hh:mm a"));

    JasperReport jasperReport = JasperCompileManager.compileReport(reportFile);
    JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, new JRBeanCollectionDataSource(Collections.singleton(appointmentSerialSlipDto)));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


/*
    public Page<AppointmentResponse> searchAppointedPatient(AppointmentSearchDto searchDto) {

        final QAppointment qAppointment = QAppointment.appointment;
        final QTicket qTicket = QTicket.ticket;

        Predicate predicate = AppointmentPredicateService.getPatientAppointmentSearchPredicate(searchDto);

        Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
                Sort.by("appointmentDate").ascending());

        final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);
        query.from(qAppointment)
                .leftJoin(qAppointment.ticket, qTicket)
                .where(predicate)
                .orderBy(qAppointment.appointmentDate.asc())
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        var resultList = query.fetch().stream()
                .map(itm-> {
                    var patientInfo = registrationSupport
                            .getPatientRegInfo(PatientRegistrationSearch.builder()
                                    .patientRegId(itm.getTicket().getPatientRegId())
                                    .build());
                    System.out.println(patientInfo);
                    var  rest = new AppointmentResponse();
                    BeanUtils.copyProperties(itm, rest);
                    var ticket = itm.getTicket();
                    BeanUtils.copyProperties(ticket, rest);
                    BeanUtils.copyProperties(patientInfo, rest);
                    rest.setTicketId(ticket.getId());
                    //rest.setGender(patientInfo.getGenderName());
                    //rest.setAppointmentDate(DateUtility.getStringFromDateTime(itm.getAppointmentDate(), DD_MM_YYYY));
                    return rest;
                }).collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.stream().count());


    }
*/
   /* private Map<String, RoomStatusResponse> prepareRoomStatusResponseMap(Iterable<Appointment> iterable, List<Appointment> list) {
        Map<String, RoomStatusResponse> responseMap = new HashMap<>();
        for (Appointment firstAppointment: list) {
            Iterator<Appointment> secondAppointmentList = iterable.iterator();
            int countOfWaiting = 0;
            int countOfPrescribed = 0;
            while (secondAppointmentList.hasNext()) {
                Appointment secondAppointment = secondAppointmentList.next();
                if (firstAppointment.getRoomId().equals(secondAppointment.getRoomId())) {
                    if (secondAppointment.getAppointmentStatus().equals(AppointmentType.Pending)) {
                        countOfWaiting++;
                        secondAppointmentList.remove();
                    }
                    if (!secondAppointment.getAppointmentStatus().equals(AppointmentType.Pending) &&
                            !secondAppointment.getAppointmentStatus().equals(AppointmentType.Absent)) {
                        countOfPrescribed++;
                        secondAppointmentList.remove();
                    }
                }
            }
            if(responseMap.get(firstAppointment.getRoomId()) == null) {
                responseMap.put(firstAppointment.getRoomId(), RoomStatusResponse.builder()
                        .roomId(firstAppointment.getRoomId())
                        .roomName(firstAppointment.getRoomName())
                        .waitingPatientNo(countOfWaiting)
                        .prescribedPatientNo(countOfPrescribed)
                        .build());
            }
        }
        return responseMap;
    }
*/

  private boolean isAppointmentUsed(AppointmentStatus appointmentType) {
    return !appointmentType.equals(AppointmentStatus.Pending)
      && !appointmentType.equals(AppointmentStatus.Absent);
  }

/*    private List<AppointmentResponse> filterAppointmentResponseByPatientNameAndPhoneNumber(AppointmentSearchDto searchDto, List<AppointmentResponse> resultList) {
        if(!StringUtils.isEmpty(searchDto.getPatientName()) && !StringUtils.isEmpty(searchDto.getPhoneNumber())){
            return resultList.stream().filter(a -> a.getPatientName().equals(searchDto.getPatientName())
                    && a.getPhoneNumber().equals(searchDto.getPhoneNumber())).collect(Collectors.toList());
        }
        else if(!StringUtils.isEmpty(searchDto.getPatientName())) {
            return resultList.stream().filter(a -> a.getPatientName().equals(searchDto.getPatientName())).collect(Collectors.toList());
        }
        else if(!StringUtils.isEmpty(searchDto.getPhoneNumber())) {
            return resultList.stream().filter(a -> a.getPhoneNumber().equals(searchDto.getPhoneNumber())).collect(Collectors.toList());
        }
        return resultList;
    }*/
}
