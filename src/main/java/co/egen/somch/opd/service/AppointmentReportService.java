package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentDetailReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionSummaryReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Auditable;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.proxy.EmployeeInfoService;
import co.egen.somch.opd.proxy.registration_service.RegistrationAPI;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.common.ReportResourceService;
import co.egen.somch.opd.service.enums.ReportResourceEnum;
import co.egen.somch.opd.service.query.AppointmentQueryService;
import co.egen.somch.opd.service.query.TicketQueryService;
import co.egen.somch.opd.service.transform.AppointmentReportTransform;
import co.egen.somch.opd.service.transform.AppointmentTransform;
import co.egen.somch.opd.service.transform.TicketTransform;
import lombok.RequiredArgsConstructor;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentReportService {

  private final RegistrationAPI registrationAPI;
  private final ReportResourceService reportResourceService;
  private final AppointmentQueryService appointmentQueryService;
  private final TicketQueryService ticketQueryService;
  private final EmployeeInfoService employeeInfoService;
  private final RegistrationSupport registrationSupport;

  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  @org.springframework.transaction.annotation.Transactional
  public byte[] generateTicketAppointmentDetailReport(AppointmentSearchDto searchDto) throws Exception {

    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto);

    Map<String, String> employeeDtoMap = appointmentList.stream()
        .filter(itm-> StringUtils.isNotEmpty(itm.getPrescribedById()))
        .collect(Collectors.toMap(Appointment::getPrescribedById, Appointment::getPrescribedByName, (itm1, itm2)-> itm1));

    List<DepartmentWiseAppointmentDetailReportDto> detailReportDtoList = AppointmentReportTransform
        .toDepartmentWiseAppointmentDetailReportDtoList(appointmentList).stream()
        .sorted(Comparator.comparing(DepartmentWiseAppointmentDetailReportDto::getDepartmentName, Comparator.nullsFirst(Comparator.naturalOrder()))
            .thenComparing(DepartmentWiseAppointmentDetailReportDto::getRoomName, Comparator.nullsFirst(Comparator.naturalOrder()))
            .thenComparing(DepartmentWiseAppointmentDetailReportDto::getAppointmentNcId, Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());

    Map<String, PatientRegInfoBasicDto> patientRegListMap = registrationAPI
        .searchPatientRegInfo(PatientRegistrationSearch.builder()
            .patientRegIdList(AppointmentTransform.getPatientIdListFromAppointment(appointmentList))
            .build()).getBody().getData().stream()
        .collect(Collectors
            .toConcurrentMap(itm -> itm.getPatientRegInfoBasicDto().getPatientRegId(), PatientRegInfoDto::getPatientRegInfoBasicDto));

    detailReportDtoList.parallelStream().forEach(itm-> {
      if(patientRegListMap.containsKey(itm.getPatientNcId())) {
        var patientBasicInfo = patientRegListMap.get(itm.getPatientNcId());
        itm.setPatientName(patientBasicInfo.getPatientName());
        itm.setGender(patientBasicInfo.getGenderName());
      }
      if(employeeDtoMap.containsKey(itm.getDoctorId())) {
        itm.setDoctorName(employeeDtoMap.get(itm.getDoctorId()));
      }
    });

    InputStream reportFile = function.apply("/reports/jrxml/department_patient_appointment_detailV1.jrxml");

    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("fromDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(detailReportDtoList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(detailReportDtoList) ?
            new JRBeanCollectionDataSource(detailReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summaryV2.jrxml");

    List<Appointment> appointmentList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    List<DepartmentWiseAppointmentSummaryReportDto> reportDtoList = AppointmentReportTransform.groupByDepartmentId(appointmentList).entrySet().stream()
        .map(itm-> AppointmentReportTransform.groupByRoomId(itm.getValue()).entrySet().stream()
            .map(roomId-> AppointmentReportTransform
                .groupByAppointmentDate(roomId.getValue()).entrySet().stream()
                .map(doctorDateApp-> AppointmentReportTransform
                    .toDepartmentWiseAppointmentSummaryReportDto(doctorDateApp.getValue()))
                .collect(Collectors.toList())).flatMap(Collection::stream).collect(Collectors.toList()))
        .flatMap(Collection::stream)
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDepartmentName, Comparator.nullsFirst(Comparator.naturalOrder()))
            .thenComparing(DepartmentWiseAppointmentSummaryReportDto::getRoomNo, Comparator.nullsFirst(Comparator.naturalOrder()))
            .thenComparing(DepartmentWiseAppointmentSummaryReportDto::getAppointmentDate,Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(reportDtoList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        CollectionUtils.isNotEmpty(reportDtoList) ?
            new JRBeanCollectionDataSource(reportDtoList) : new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] generateTicketSummaryReport(TicketSearchDto searchDto) throws Exception {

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
                    .ticketFormattedDate(DateUtility.formatDate(ticketInfo.getTicketDate()))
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
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("billType", ObjectUtils.isNotEmpty(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("collectedByName", StringUtils.isNotEmpty(searchDto.getCreatedBy()) ? searchDto.getCreatedByName(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList)
                ? new JRBeanCollectionDataSource(ticketCollectionSummaryReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] generateTicketDetailReport(TicketSearchDto searchDto) throws Exception {

    searchDto.setPaidFlag(Boolean.TRUE);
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
              .map(AppointmentReportTransform::toTicketCollectionDetailReportDto)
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

    InputStream reportFile = function.apply("/reports/jrxml/opd_ticket_collection_detail_report.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("billType", Objects.nonNull(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(ticketCollectionDetailReportDtoList));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(ticketCollectionDetailReportDtoList) ?
                new JRBeanCollectionDataSource(ticketCollectionDetailReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] printEmergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) throws JRException {

    List<Prescription> prescriptionList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentDetailReport(searchDto).stream()
        .collect(Collectors.toList());

    List<Appointment> appointmentList =  prescriptionList.stream()
        .map(Prescription::getAppointment)
        .collect(Collectors.toList());

    List<String> doctorIdList = prescriptionList.stream()
        .map(Auditable::getCreatedBy)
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

    InputStream reportFile = function.apply("/reports/jrxml/emergency_department_patient_appointment_detailV1.jrxml");

    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("departmentName", searchDto.getDepartmentName());
    params.put("fromDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(detailReportDtoList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager
            .compileReport(reportFile), params, CollectionUtils.isNotEmpty(detailReportDtoList)
                ? new JRBeanCollectionDataSource(detailReportDtoList) : new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] printEmergencyDepartmentPatientAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    List<Appointment> appointmentList =  appointmentQueryService
            .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    Map<String, List<Appointment>> doctorAppointmentMap = AppointmentReportTransform.groupByPrescribedById(appointmentList);

    List<DepartmentWiseAppointmentSummaryReportDto> departmentWiseAppointmentSummaryReportDtoList = doctorAppointmentMap.entrySet().stream()
        .map(itm-> {
          var doctorDateWiseAppointmentMap = AppointmentReportTransform.groupByAppointmentDate(itm.getValue());

          return doctorDateWiseAppointmentMap.entrySet().stream()
              .map(doctorDateApp-> AppointmentReportTransform
                  .toDepartmentWiseAppointmentSummaryReportDto(doctorDateApp.getValue()))
              .collect(Collectors.toList());
        }).flatMap(Collection::stream)
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDoctorName, Comparator.nullsFirst(Comparator.naturalOrder())))
        .collect(Collectors.toList());

    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summaryV2.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getStartDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getEndDate()));
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(departmentWiseAppointmentSummaryReportDtoList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(departmentWiseAppointmentSummaryReportDtoList)
    ? new JRBeanCollectionDataSource(departmentWiseAppointmentSummaryReportDtoList) : new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

  @org.springframework.transaction.annotation.Transactional
  public byte[] printEmergencyTicketCollectionDetailReport(TicketSearchDto searchDto) throws JRException {

    searchDto.setPaidFlag(Boolean.TRUE);
    List<Ticket> ticketList = ticketQueryService.getTicketList(searchDto);

    List<String> employeeByIdList = TicketTransform.getEmployeeIdList(ticketList);
    List<String> patientRegIdList = TicketTransform.getPatientRegIdList(ticketList);

    Map<String, EmployeeDto> employeeDtoMap = employeeInfoService.getEmployeeDtoMap(employeeByIdList.stream().distinct().collect(Collectors.toList()));

    List<PatientRegInfoDto> patientRegDtoList = registrationSupport
        .getPatientRegInfoList(PatientRegistrationSearch.builder().patientRegIdList(patientRegIdList.stream().distinct().collect(Collectors.toList())).build());

    Map<String, PatientRegInfoDto> patientRegInfoDtoMap = AppointmentReportTransform
        .toPatientRegInfoMapList(patientRegDtoList);


    Map<String, List<Ticket>> createByTicketMap = TicketTransform.groupByCreatedBy(ticketList);

    List<co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto> ticketCollectionDetailReportDtoList = createByTicketMap.entrySet().stream()
        .map(itm-> {
          return itm.getValue().stream()
              .map(AppointmentReportTransform::toTicketCollectionDetailReportDto)
              .sorted(Comparator.comparing(co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto::getTicketDate,
                Comparator.nullsFirst(Comparator.naturalOrder())))
              .collect(Collectors.toList());
        }).flatMap(Collection::stream)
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
    InputStream reportFile = function.apply("/reports/jrxml/opd_ticket_collection_detail_report.jrxml");

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("headerAddress", reportResourceService.getReportAddress());
    params.put("headerContact", reportResourceService.getReportContact());
    params.put("fromDate", DateUtility.formatDate(searchDto.getFromDate()));
    params.put("toDate", DateUtility.formatDate(searchDto.getToDate()));
    params.put("billType", Objects.nonNull(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(ticketCollectionDetailReportDtoList));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(ticketCollectionDetailReportDtoList) ?
                new JRBeanCollectionDataSource(ticketCollectionDetailReportDtoList): new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);
  }

}
