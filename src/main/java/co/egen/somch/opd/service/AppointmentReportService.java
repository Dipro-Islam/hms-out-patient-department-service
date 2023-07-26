package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.AppointmentDetailReportDto;
import co.egen.somch.common.dto.opd_service.AppointmentSummaryReportDto;
import co.egen.somch.common.dto.opd_service.TicketCollectionDetailReportDto;
import co.egen.somch.common.dto.opd_service.TicketCollectionSummaryDto;
import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentDetailReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionSummaryReportDto;
import co.egen.somch.opd.entity.*;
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
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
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

    InputStream reportFile = function.apply("/reports/jrxml/department_patient_appointment_detailV1.jrxml");

    List<Prescription> prescriptionList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentDetailReport(searchDto).stream()
        .collect(Collectors.toList());

    List<Appointment> appointmentList =  prescriptionList.stream()
        .map(itm-> itm.getAppointment())
        .collect(Collectors.toList());

    List<String> doctorIdList = prescriptionList.stream()
        .map(itm-> itm.getCreatedBy())
        .distinct()
        .collect(Collectors.toList());

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(doctorIdList);


    List<DepartmentWiseAppointmentDetailReportDto> detailReportDtoList = AppointmentReportTransform
        .toDepartmentWiseAppointmentDetailReportDtoList(appointmentList);

    Map<String, PatientRegInfoBasicDto> patientRegListMap = registrationAPI
        .searchPatientRegInfo(PatientRegistrationSearch.builder()
            .patientRegIdList(AppointmentTransform.getPatientIdListFromAppointment(appointmentList))
            .build()).getBody().getData().stream()
        .collect(Collectors
            .toConcurrentMap(itm -> itm.getPatientRegInfoBasicDto().getPatientRegId(), itm -> itm.getPatientRegInfoBasicDto()));

    detailReportDtoList.parallelStream().forEach(itm-> {
      if(patientRegListMap.containsKey(itm.getPatientNcId())) {
        var patientBasicInfo = patientRegListMap.get(itm.getPatientNcId());
        itm.setPatientName(patientBasicInfo.getPatientName());
        itm.setGender(patientBasicInfo.getGenderName());
      }
      if(employeeDtoMap.containsKey(itm.getDoctorId())) {
        itm.setDoctorName(employeeDtoMap.get(itm.getDoctorId()).getFullName());
      }
    });


    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("fromDate", DateUtility.getStringFromDate(searchDto.getStartDate(),"dd/MM/yyyy"));
    params.put("toDate", DateUtility.getStringFromDate(searchDto.getEndDate(),"dd/MM/yyyy"));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(detailReportDtoList) ?
            new JRBeanCollectionDataSource(detailReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


  public byte[] generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/opd_department_wise_appointment_summaryV2.jrxml");

    List<Prescription> prescriptionList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    List<String> doctorIdList = prescriptionList.stream()
        .map(itm-> itm.getCreatedBy())
        .distinct()
        .collect(Collectors.toList());

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(doctorIdList);

    List<Appointment> appointmentList = prescriptionList.stream()
        .map(itm-> {
          Appointment appointment = itm.getAppointment();
          appointment.setDoctorId(itm.getCreatedBy());
          if(employeeDtoMap.containsKey(itm.getCreatedBy())) {
            appointment.setDoctorName(employeeDtoMap.get(itm.getCreatedBy()).getFullName());
          }
          return appointment;
        })
        .collect(Collectors.toList());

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
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDoctorName, Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());

    String roomNo = "";
    Optional<Appointment> appointmentOptional = appointmentList.stream().findFirst();

    if(appointmentOptional.isPresent() && StringUtils.isNotEmpty(searchDto.getRoomId())) {
      roomNo = appointmentOptional.get().getRoomName();
    }

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("roomNo", StringUtils.isNotEmpty(roomNo) ? roomNo: "All");
    params.put("fromDate", DateUtility.getStringFromDate(searchDto.getStartDate(),"dd/MM/yyyy"));
    params.put("toDate", DateUtility.getStringFromDate(searchDto.getEndDate(),"dd/MM/yyyy"));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());


    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(departmentWiseAppointmentSummaryReportDtoList) ?
            new JRBeanCollectionDataSource(departmentWiseAppointmentSummaryReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }


  public byte[] generateTicketSummaryReport(TicketSearchDto searchDto) throws Exception {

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

    InputStream reportFile = function.apply("/reports/jrxml/opd_ticket_collection_summary_report.jrxml");
    Map<String, Object> params = new HashMap<>();

    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionSummaryReportDtoList));
    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  public byte[] generateTicketDetailReport(TicketSearchDto searchDto) throws Exception {

    InputStream reportFile = function.apply("/reports/jrxml/opd_ticket_collection_detail_report.jrxml");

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
              .sorted(Comparator.comparing(co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto::getTicketDate,
                Comparator.nullsFirst(Comparator.naturalOrder())))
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


    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
    params.put("billType", Objects.nonNull(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionDetailReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }


  public byte[] printEmergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/emergency_department_patient_appointment_detailV1.jrxml");

    List<Prescription> prescriptionList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentDetailReport(searchDto).stream()
        .collect(Collectors.toList());

//    List<Appointment> appointmentList =  appointmentQueryService
//        .emergencyDepartmentPatientAppointmentDetailReport(searchDto).stream()
//        .collect(Collectors.toList());


    List<Appointment> appointmentList =  prescriptionList.stream()
        .map(itm-> itm.getAppointment())
        .collect(Collectors.toList());

    List<String> doctorIdList = prescriptionList.stream()
        .map(itm-> itm.getCreatedBy())
        .distinct()
        .collect(Collectors.toList());

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(doctorIdList);


    List<DepartmentWiseAppointmentDetailReportDto> detailReportDtoList = AppointmentReportTransform
        .toDepartmentWiseAppointmentDetailReportDtoList(appointmentList);

    Map<String, PatientRegInfoBasicDto> patientRegListMap = registrationAPI
        .searchPatientRegInfo(PatientRegistrationSearch.builder()
            .patientRegIdList(AppointmentTransform.getPatientIdListFromAppointment(appointmentList))
            .build()).getBody().getData().stream()
        .collect(Collectors
            .toConcurrentMap(itm -> itm.getPatientRegInfoBasicDto().getPatientRegId(), itm -> itm.getPatientRegInfoBasicDto()));

    detailReportDtoList.parallelStream().forEach(itm-> {
      if(patientRegListMap.containsKey(itm.getPatientNcId())) {
        var patientBasicInfo = patientRegListMap.get(itm.getPatientNcId());
        itm.setPatientName(patientBasicInfo.getPatientName());
        itm.setGender(patientBasicInfo.getGenderName());
      }
      if(employeeDtoMap.containsKey(itm.getDoctorId())) {
        itm.setDoctorName(employeeDtoMap.get(itm.getDoctorId()).getFullName());
      }
    });


    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("fromDate", DateUtility.getStringFromDate(searchDto.getStartDate(),"dd/MM/yyyy"));
    params.put("toDate", DateUtility.getStringFromDate(searchDto.getEndDate(),"dd/MM/yyyy"));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(detailReportDtoList) ?
                new JRBeanCollectionDataSource(detailReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }

  public byte[] printEmergencyDepartmentPatientAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summaryV2.jrxml");

    List<Prescription> prescriptionList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    List<String> doctorIdList = prescriptionList.stream()
        .map(itm-> itm.getCreatedBy())
        .distinct()
        .collect(Collectors.toList());

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(doctorIdList);

    List<Appointment> appointmentList = prescriptionList.stream()
        .map(itm-> {
          Appointment appointment = itm.getAppointment();
          appointment.setDoctorId(itm.getCreatedBy());
          if(employeeDtoMap.containsKey(itm.getCreatedBy())) {
            appointment.setDoctorName(employeeDtoMap.get(itm.getCreatedBy()).getFullName());
          }
          return appointment;
        })
        .collect(Collectors.toList());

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
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDoctorName, Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());

    String roomNo = "";
    Optional<Appointment> appointmentOptional = appointmentList.stream().findFirst();

    if(appointmentOptional.isPresent() && StringUtils.isNotEmpty(searchDto.getRoomId())) {
      roomNo = appointmentOptional.get().getRoomName();
    }

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("roomNo", StringUtils.isNotEmpty(roomNo) ? roomNo: "All");
    params.put("fromDate", DateUtility.getStringFromDate(searchDto.getStartDate(),"dd/MM/yyyy"));
    params.put("toDate", DateUtility.getStringFromDate(searchDto.getEndDate(),"dd/MM/yyyy"));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());


    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(departmentWiseAppointmentSummaryReportDtoList) ?
            new JRBeanCollectionDataSource(departmentWiseAppointmentSummaryReportDtoList): new JREmptyDataSource());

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
              .sorted(Comparator.comparing(co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto::getTicketDate,
                Comparator.nullsFirst(Comparator.naturalOrder())))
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


    InputStream reportFile = function.apply("/reports/jrxml/ticket_collection_detail_report.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
    params.put("billType", Objects.nonNull(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());

        JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(ticketCollectionDetailReportDtoList));

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }
}
