package co.egen.somch.opd.service;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoBasicDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentDetailReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionSummaryReportDto;
import co.egen.somch.opd.entity.Appointment;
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
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class AppointmentReportService {

  private final RegistrationAPI registrationAPI;
  private final ReportResourceService reportResourceService;
  private final AppointmentQueryService appointmentQueryService;
  private final TicketQueryService ticketQueryService;
  private final EmployeeInfoService employeeInfoService;
  private final RegistrationSupport registrationSupport;

  private Function<String, InputStream> function = this.getClass()::getResourceAsStream;

  public byte[] generateTicketAppointmentDetailReport(AppointmentSearchDto searchDto) throws Exception {

    InputStream reportFile = function.apply("/reports/jrxml/department_patient_appointment_detailV1.jrxml");

    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto).stream()
        .sorted(Comparator.comparing(Appointment::getDepartmentName).thenComparing(Appointment::getRoomName))
        .collect(Collectors.toList());

    Map<String, String> employeeDtoMap = appointmentList.stream()
        .filter(itm-> StringUtils.isNotEmpty(itm.getPrescribedById()))
        .collect(Collectors.toMap(Appointment::getPrescribedById, Appointment::getPrescribedByName, (itm1, itm2)-> itm1));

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
        itm.setDoctorName(employeeDtoMap.get(itm.getDoctorId()));
      }
    });

    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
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


  public byte[] generateTicketAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summaryV2.jrxml");

    List<Appointment> appointmentList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    Map<String, List<Appointment>> departmentAppointmentMap = appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));

    List<DepartmentWiseAppointmentSummaryReportDto> reportDtoList =  departmentAppointmentMap.entrySet().stream()
        .map(itm-> {
          Map<String, List<Appointment>> roomMap = itm.getValue().stream()
              .collect(Collectors.groupingBy(Appointment::getRoomId));
          return roomMap.entrySet().stream()
              .map(room-> {
                List<Appointment> roomAppointmentList = room.getValue();
                var reportDto = new DepartmentWiseAppointmentSummaryReportDto();
                roomAppointmentList.stream().findFirst().ifPresent(appointment-> {
                  reportDto.setAppointmentDate(appointment.getAppointmentDate());
                  reportDto.setAppointmentFormattedDate(DateUtility.formatDate(appointment.getAppointmentDate()));
                  reportDto.setDepartmentId(appointment.getDepartmentId());
                  reportDto.setDepartmentName(appointment.getDepartmentName());
                });
                roomAppointmentList.stream().findFirst().ifPresent(appointment-> {
                  reportDto.setRoomId(appointment.getRoomId());
                  reportDto.setRoomNo(appointment.getRoomName());
                });
                reportDto.setTotalAppointment(roomAppointmentList.size());
                reportDto.setTotalPrescription(AppointmentReportTransform.getTotalPrescribed(roomAppointmentList));
                return reportDto;
              }).collect(Collectors.toList());
        }).flatMap(Collection::stream)
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDepartmentName).thenComparing(DepartmentWiseAppointmentSummaryReportDto::getRoomNo))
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
    params.put("isRecordFound", CollectionUtils.isNotEmpty(appointmentList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
            new JRBeanCollectionDataSource(reportDtoList));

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
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(ticketCollectionSummaryReportDtoList) ?
                new JRBeanCollectionDataSource(ticketCollectionSummaryReportDtoList) : new JREmptyDataSource());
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
              .map(AppointmentReportTransform::toTicketCollectionDetailReportDto)
              .sorted(Comparator.comparing(co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto::getTicketDate,
                Comparator.nullsFirst(Comparator.naturalOrder())))
              .collect(Collectors.toList());
        }).flatMap(Collection::stream)
        .collect(Collectors.toList());

    ticketCollectionDetailReportDtoList.parallelStream().forEach(itm-> {
      if(employeeDtoMap.containsKey(itm.getUserId())) {
        EmployeeDto employeeDto = employeeDtoMap.get(itm.getUserId());
        itm.setUsername(employeeDto.getUsername());
        itm.setFullName(employeeDto.getFullName());
      } else {
        itm.setUsername("");
        itm.setFullName("");
      }
      Optional.ofNullable(patientRegInfoDtoMap.get(itm.getPatientRegId())).ifPresent(patientRegInfoDto -> {
        itm.setPatientName(patientRegInfoDto.getPatientRegInfoBasicDto().getPatientName());
      });
    });

    List<co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto> sortedList = ticketCollectionDetailReportDtoList.stream()
        .sorted(Comparator.comparing(TicketCollectionDetailReportDto::getUsername).thenComparing(TicketCollectionDetailReportDto::getTicketDate))
        .collect(Collectors.toList());

    Map<String, Object> params = new HashMap<>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
    params.put("fromDate", searchDto.getFromDate());
    params.put("toDate", searchDto.getToDate());
    params.put("billType", Objects.nonNull(searchDto.getBillType()) ? searchDto.getBillType().getValue(): "All");
    params.put("printFormattedDateTime", reportResourceService.getCurrentDateTime());
    params.put("isRecordFound", CollectionUtils.isNotEmpty(sortedList));

    JasperPrint jasperPrint = JasperFillManager
        .fillReport(JasperCompileManager.compileReport(reportFile), params,
            CollectionUtils.isNotEmpty(sortedList) ? new JRBeanCollectionDataSource(sortedList) : new JREmptyDataSource());

    return JasperExportManager.exportReportToPdf(jasperPrint);

  }


  public byte[] printEmergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/emergency_department_patient_appointment_detailV1.jrxml");

    List<Appointment> appointmentList = appointmentQueryService.searchList(searchDto).stream()
        .sorted(Comparator.comparing(Appointment::getDepartmentName).thenComparing(Appointment::getRoomName))
        .collect(Collectors.toList());

    Map<String, String> employeeDtoMap = appointmentList.stream()
        .filter(itm-> StringUtils.isNotEmpty(itm.getPrescribedById()))
        .collect(Collectors.toMap(Appointment::getPrescribedById, Appointment::getPrescribedByName, (itm1, itm2)-> itm1));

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
        itm.setDoctorName(employeeDtoMap.get(itm.getDoctorId()));
      }
    });

    var params = new HashMap<String, Object>();
    params.put("somchLogo", reportResourceService.getResource(ReportResourceEnum.SOMCH_LOGO));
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

  public byte[] printEmergencyDepartmentPatientAppointmentSummaryReport(AppointmentSearchDto searchDto) throws JRException {

    InputStream reportFile = function.apply("/reports/jrxml/department_wise_appointment_summaryV2.jrxml");

    List<Appointment> appointmentList = appointmentQueryService
        .emergencyDepartmentPatientAppointmentSummaryReport(searchDto);

    Map<String, List<Appointment>> departmentAppointmentMap = appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));

    List<DepartmentWiseAppointmentSummaryReportDto> reportDtoList =  departmentAppointmentMap.entrySet().stream()
        .map(itm-> {
          Map<String, List<Appointment>> roomMap = itm.getValue().stream()
              .collect(Collectors.groupingBy(Appointment::getRoomId));
          return roomMap.entrySet().stream()
              .map(room-> {
                List<Appointment> roomAppointmentList = room.getValue();
                var reportDto = new DepartmentWiseAppointmentSummaryReportDto();
                roomAppointmentList.stream().findFirst().ifPresent(appointment-> {
                  reportDto.setAppointmentDate(appointment.getAppointmentDate());
                  reportDto.setAppointmentFormattedDate(DateUtility.formatDate(appointment.getAppointmentDate()));
                  reportDto.setDepartmentId(appointment.getDepartmentId());
                  reportDto.setDepartmentName(appointment.getDepartmentName());
                });
                roomAppointmentList.stream().findFirst().ifPresent(appointment-> {
                  reportDto.setRoomId(appointment.getRoomId());
                  reportDto.setRoomNo(appointment.getRoomName());
                });
                reportDto.setTotalAppointment(roomAppointmentList.size());
                reportDto.setTotalPrescription(AppointmentReportTransform.getTotalPrescribed(roomAppointmentList));
                return reportDto;
              }).collect(Collectors.toList());
        }).flatMap(Collection::stream)
        .sorted(Comparator.comparing(DepartmentWiseAppointmentSummaryReportDto::getDepartmentName).thenComparing(DepartmentWiseAppointmentSummaryReportDto::getRoomNo))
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
    params.put("isRecordFound", CollectionUtils.isNotEmpty(appointmentList));

    JasperPrint jasperPrint = JasperFillManager.fillReport(JasperCompileManager.compileReport(reportFile), params,
        new JRBeanCollectionDataSource(reportDtoList));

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
