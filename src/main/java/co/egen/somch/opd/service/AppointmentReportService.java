package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.AppointmentDetailReportDto;
import co.egen.somch.common.dto.opd_service.AppointmentSummaryReportDto;
import co.egen.somch.common.dto.opd_service.TicketCollectionDetailReportDto;
import co.egen.somch.common.dto.opd_service.TicketCollectionSummaryDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.EmployeeInfoService;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.EmployeeSearchDto;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.predicate.AppointmentPredicateReportService;
import co.egen.somch.opd.service.query.AppointmentQueryService;
import co.egen.somch.opd.service.query.TicketQueryService;
import co.egen.somch.opd.service.transform.AppointmentReportTransform;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import co.egen.somch.opd.service.transform.TicketTransform;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentReportService {

  private final EntityManager entityManager;
  private final RegistrationAPI registrationAPI;
  private final String DATE_PATTERN = "dd/MM/yyyy";
  private final ReportResourceService reportResourceService;
  private final AppointmentQueryService appointmentQueryService;
  private final TicketQueryService ticketQueryService;
  private final EmployeeInfoService employeeInfoService;
  private final RegistrationSupport registrationSupport;

  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  public byte[] generateTicketAppointmentDetailReport(AppointmentSearchDto searchDto) throws Exception {


    List<Appointment> appointmentList = appointmentQueryService.getTicketAppointmentDetailList(searchDto);
    List<AppointmentDetailReportDto> appointmentDetailReportDtoList =
        AppointmentTransform.appointmentDetailReportDtoList(appointmentList);

    var patientRegIdList = AppointmentTransform.getPatientIdListFromAppointment(appointmentList);

    var patientRegListMap = registrationAPI
        .searchPatientRegInfo(PatientRegistrationSearch.builder()
            .patientRegIdList(patientRegIdList)
            .build()).getBody().getData().stream()
        .collect(Collectors
            .toMap(itm -> itm.getPatientRegInfoBasicDto().getPatientRegId(), itm -> itm.getPatientRegInfoBasicDto()));

    var doctorIdList = AppointmentTransform.getDoctorIdListFromAppointment(appointmentList);

    Map<String, String> doctorNameListMap = registrationAPI.searchEmployee(EmployeeSearchDto.builder()
            .idList(doctorIdList).build())
        .getBody().getData().getContent().stream()
        .collect(Collectors.toMap(itm-> itm.getEmployeeNcId(), itm-> itm.getFullName()));

    appointmentDetailReportDtoList.stream().forEach(itm -> {
      Optional.ofNullable(doctorNameListMap.get(itm.getDoctorId()))
          .ifPresent(doctorId -> {
            itm.setDoctorName(doctorNameListMap.get(doctorId));
          });
    });

    appointmentDetailReportDtoList.stream().forEach(itm -> {
      Optional.ofNullable(patientRegListMap.get(itm.getPatientRegId()))
          .ifPresent(patient -> {
            itm.setPatientName(patient.getPatientName());
            itm.setGender(Objects.requireNonNullElse(patient.getGenderName(), null));
          });
    });


    InputStream reportFile = function.apply("/reports/jrxml/opd_appointment_ticket_detail_report2.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
    params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(appointmentDetailReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


  public byte[] generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

    final QAppointment appointment = QAppointment.appointment;
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);

    var appointmentList = query.from(appointment)
        .leftJoin(appointment.ticket, ticket).fetchJoin()
        .where(predicate)
        .fetch()
        .stream()
        .collect(Collectors.toList());

    var departmentGroupMap = appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));

    var appointmentSummaryList = departmentGroupMap.entrySet()
        .stream()
        .map(itm -> {

          var departmentName = itm.getValue().stream()
              .map(dept -> dept.getDepartmentName())
              .findFirst().orElseThrow();

          var roomGroupMap = itm.getValue().stream()
              .collect(Collectors.groupingBy(Appointment::getRoomId));

          return roomGroupMap.entrySet()
              .stream()
              .map(room -> {
                var roomName = room.getValue().stream()
                    .map(r -> r.getRoomName())
                    .findFirst()
                    .orElseThrow();

                var totalAppointment = room.getValue().stream()
                    .count();

                var totalPrescribed = room.getValue().stream()
                    .filter(app -> app.getAppointmentStatus().equals(AppointmentStatus.Prescribed))
                    .count();

                return AppointmentSummaryReportDto.builder()
                    .departmentName(departmentName)
                    .roomName(roomName)
                    .totalPatient(totalAppointment)
                    .totalPrescribedPatient(totalPrescribed)
                    .build();
              }).collect(Collectors.toList());
        }).flatMap(List::stream)
        .sorted(Comparator.comparing(AppointmentSummaryReportDto::getDepartmentName))
        .collect(Collectors.toList());

    InputStream reportFile = function.apply("/reports/jrxml/opd_appointment_ticket_summary_report.jrxml");

    var params = new HashMap<String, Object>();
    params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
    params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(appointmentSummaryList));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


  public byte[] generateTicketSummaryReport(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/ticketCollectionSummary.jrxml");

    Predicate predicate = AppointmentPredicateReportService.getTicketPredicate(searchDto);

    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

    List<Tuple> tuples = query.select(ticket.id.count(), ticket.ticketDate, ticket.price.sum())
        .from(ticket)
        .groupBy(ticket.ticketDate)
        .where(predicate)
        .fetch();

    List<TicketCollectionSummaryDto> ticketCollectionSummaryDTOList = tuples.stream().map(tuple -> TicketCollectionSummaryDto.builder()
        .quantity(tuple.get(0, Long.class))
        .ticketDate(tuple.get(1, LocalDate.class).toString())
        .price(tuple.get(2, Double.class))
        .build()
    ).collect(Collectors.toList());

    Map<String, Object> params = new HashMap<>();
    params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
    params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionSummaryDTOList));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] generateTicketDetailReport(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = this.getClass().getResourceAsStream("/reports/jrxml/ticketCollectionDetail.jrxml");

    Predicate predicate = AppointmentPredicateReportService.getTicketPredicate(searchDto);

    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Ticket> query = new JPAQuery<>(entityManager);

    List<TicketCollectionDetailReportDto> ticketCollectionDetailReportDTOList =
        query.select(ticket.ticketDate, ticket.ticketNcId, ticket.price, ticket.invoiceNcId, ticket.createdBy)
            .from(ticket)
            .where(predicate)
            .orderBy(ticket.ticketNcId.asc())
            .fetch()
            .stream()
            .map(tuple -> TicketCollectionDetailReportDto.builder()
                .ticketDate(tuple.get(0, LocalDate.class).toString())
                .ticketNcId(tuple.get(1, String.class))
                .price(tuple.get(2, Double.class))
                .invoiceNumber(tuple.get(3, String.class))
                .collectedBy(tuple.get(4, String.class))
                .build()
            ).collect(Collectors.toList());

    var employeeList = ticketCollectionDetailReportDTOList.stream()
        .map(itm -> itm.getCollectedBy())
        .distinct()
        .collect(Collectors.toList());

    List<EmployeeDto> employeeDtoList = registrationAPI.searchEmployee(EmployeeSearchDto.builder()
            .idList(employeeList).build())
        .getBody().getData().getContent().stream()
        .collect(Collectors.toList());

    ticketCollectionDetailReportDTOList.stream().map(fs ->
        employeeDtoList.stream()
            .filter(sec -> sec.getId().equals(fs.getCollectedBy()))
            .map(itm -> {
              fs.setCollectedBy(itm.getFullName());
              return fs;
            })
            .collect(Collectors.toList())
    ).collect(Collectors.toList());

    var params = new HashMap<String, Object>();
    params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
    params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionDetailReportDTOList));

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }


  public void printEmergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) {

    InputStream reportFile = function.apply("/reports/jrxml/ticketCollectionDetail.jrxml");

    Predicate predicate = AppointmentPredicateReportService.getTicketPredicate(searchDto);

    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));


  }

  public byte[] printEmergencyDepartmentPatientAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {
    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summary.jrxml");

    List<Appointment> appointmentList = appointmentQueryService.getTicketAppointmentDetailList(searchDto);

    Map<String, List<Appointment>> doctorAppointmentMap = AppointmentReportTransform.groupByDoctorId(appointmentList);

    List<DepartmentWiseAppointmentSummaryReportDto> departmentWiseAppointmentSummaryReportDtoList = doctorAppointmentMap.entrySet().stream()
        .map(itm-> {
          var doctorDateWiseAppointmentMap =
              AppointmentReportTransform.groupByAppointmentDate(itm.getValue());
          return doctorDateWiseAppointmentMap.entrySet().stream()
              .map(doctorDateApp-> AppointmentReportTransform
                  .toDepartmentWiseAppointmentSummaryReportDto(doctorDateApp.getValue()))
              .collect(Collectors.toList());
        }).flatMap(x -> x.stream())
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDoctorName))
        .collect(Collectors.toList());

    Map<String, Object> params = new HashMap<>();
//    params.put("startDate", DateUtility.getStringFromDate(searchDto.getStartDate(), DATE_PATTERN));
//    params.put("endDate", DateUtility.getStringFromDate(searchDto.getEndDate(), DATE_PATTERN));
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("startDate", searchDto.getStartDate());
    params.put("endDate", searchDto.getEndDate());


    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(departmentWiseAppointmentSummaryReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] printEmergencyTicketCollectionDetailReport(TicketSearchDto searchDto) throws JRException {

    List<Ticket> ticketList = ticketQueryService.getTicketList(searchDto);

    List<String> employeeByIdList = TicketTransform.getEmployeeIdList(ticketList);
    List<String> patientRegIdList = TicketTransform.getPatientRegIdList(ticketList);

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(employeeByIdList);

    List<PatientRegInfoDto> patientRegDtoList = registrationSupport
        .getPatientRegInfoList(PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList).build());

    Map<String, PatientRegInfoDto> patientRegInfoDtoMap = AppointmentReportTransform
        .toPatientRegInfoMapList(patientRegDtoList);


    Map<String, List<Ticket>> createByTicketMap = TicketTransform.groupByCreatedBy(ticketList);

    List<co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto> ticketCollectionDetailReportDtoList = createByTicketMap.entrySet().stream()
        .map(itm-> {
          return itm.getValue().stream()
              .map(detailDto-> AppointmentReportTransform.toTicketCollectionDetailReportDto(detailDto))
              .sorted(Comparator.comparing(co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto::getTicketDate))
              .collect(Collectors.toList());
        }).flatMap(x -> x.stream())
        .collect(Collectors.toList());

    ticketCollectionDetailReportDtoList.parallelStream().forEach(itm-> {
      Optional.ofNullable(employeeDtoMap.get(itm.getUserId())).ifPresent(employeeDto -> {
        itm.setUsername(employeeDto.getUsername());
        itm.setFullName(employeeDto.getFullName());
      });
      Optional.ofNullable(patientRegInfoDtoMap.get(itm.getPatientRegId())).ifPresent(patientRegInfoDto -> {
        itm.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      });
    });

    //todo: need to integrate with jasper report
    InputStream reportFile = function.apply("/reports/jrxml/ticket_collection_detail_report.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
//    params.put("startDate", DateUtility.getStringFromDate(searchDto.getFromDate(), DATE_PATTERN));
//    params.put("endDate", DateUtility.getStringFromDate(searchDto.getToDate(), DATE_PATTERN));

        JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionDetailReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }
}
