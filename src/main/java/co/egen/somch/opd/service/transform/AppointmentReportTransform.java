package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.clinical_service.PatientAdmissionStatus;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.utill.AgeUtil;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.dto.report.AppointmentDailyReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentDetailReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class AppointmentReportTransform {

  public static Map<String, List<Appointment>> groupByPrescribedById(List<Appointment> appointmentList) {
    return appointmentList.stream()
            .map(itm->{
                if(StringUtils.isEmpty(itm.getPrescribedById())) {
                    itm.setPrescribedById(StringUtils.EMPTY);
                }
                return itm;
            }).collect(Collectors.groupingBy(Appointment::getPrescribedById));
  }

    public static Map<String, List<Appointment>> groupByDoctorId(List<Appointment> appointmentList) {
        return appointmentList.stream()
                .filter(itm -> Objects.nonNull(itm.getDoctorId()))
                .collect(Collectors.groupingBy(Appointment::getDoctorId));
    }

  public static Map<LocalDate, List<Appointment>> groupByAppointmentDate(List<Appointment> appointmentList) {
    return appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getAppointmentDate));
  }

  public static DepartmentWiseAppointmentSummaryReportDto toDepartmentWiseAppointmentSummaryReportDto(List<Appointment> appointmentList) {

    var appointment = appointmentList.stream().findFirst().orElseThrow();
    var dto = new DepartmentWiseAppointmentSummaryReportDto();
    dto.setAppointmentDate(appointment.getAppointmentDate());
    dto.setAppointmentFormattedDate(DateUtility.formatDate(appointment.getAppointmentDate()));
    dto.setDepartmentId(appointment.getDepartmentId());
    dto.setDepartmentName(appointment.getDepartmentName());
    dto.setRoomId(appointment.getRoomId());
    dto.setRoomNo(appointment.getRoomName());
    dto.setDoctorId(appointment.getDoctorId());
    dto.setDoctorName(appointment.getDoctorName());
    dto.setTotalAppointment(appointmentList.size());
    List<Appointment> prescribedList = appointmentList
        .stream().filter(itm-> StringUtils.isNotEmpty(itm.getPrescribedById()))
        .collect(Collectors.toList());
    dto.setTotalPrescription(prescribedList.size());
    return dto;

  }

  public static TicketCollectionDetailReportDto toTicketCollectionDetailReportDto(Ticket ticket) {

    var dto = new TicketCollectionDetailReportDto();
    dto.setUserId(ticket.getCreatedBy());
    dto.setTicketDate(ticket.getTicketDate());
    dto.setTicketFormattedDate(DateUtility.getStringFromDate(ticket.getTicketDate(),"dd/MM/yyyy"));
    dto.setPatientRegId(ticket.getPatientRegId());
    dto.setTicketNcId(ticket.getTicketNcId());
    dto.setInvoiceNo(ticket.getInvoiceNcId());
    dto.setPrice(ticket.getPrice());
    return dto;

  }


  public static Map<String, PatientRegInfoDto> toPatientRegInfoMapList(List<PatientRegInfoDto> patientRegDtoList) {
    return patientRegDtoList.stream()
        .collect(Collectors.toMap(itm-> itm.getPatientRegInfoBasicDto().getPatientRegId(), itm -> itm));
  }


  public static DepartmentWiseAppointmentDetailReportDto toDepartmentWiseAppointmentDetailReportDto(Appointment appointment) {

    var dto = new DepartmentWiseAppointmentDetailReportDto();
    dto.setAppointmentDate(appointment.getAppointmentDate());
    dto.setAppointmentFormattedDate(DateUtility.getStringFromDate(appointment.getAppointmentDate(),"dd/MM/yyyy"));
    dto.setDepartmentId(appointment.getDepartmentId());
    dto.setDepartmentName(appointment.getDepartmentName());
    dto.setRoomId(appointment.getRoomId());
    dto.setRoomName(appointment.getRoomName());
    dto.setPatientNcId(appointment.getPatientRegId());
    dto.setAppointmentNcId(appointment.getAppointmentNcId());
    if(StringUtils.isNotEmpty(appointment.getPrescribedById())) {
      dto.setDoctorId(appointment.getPrescribedById());
    }
    dto.setSerialNo(appointment.getSerialNo());
    dto.setStatus(appointment.getAppointmentStatus().equals(AppointmentStatus.Prescribed) ? "Prescribed": "Appointed");
    return dto;

  }

  public static  List<DepartmentWiseAppointmentDetailReportDto> toDepartmentWiseAppointmentDetailReportDtoList(List<Appointment> list) {
    return list.stream()
        .map(AppointmentReportTransform::toDepartmentWiseAppointmentDetailReportDto)
        .collect(Collectors.toList());
  }

  public static AppointmentDailyReportDto toAppointmentDailyReportDto(Appointment appointment) {
    var reportDto = new AppointmentDailyReportDto();
    reportDto.setAppointmentDate(appointment.getAppointmentDate());
    reportDto.setAppointmentDateFormatted(DateUtility.formatDate(appointment.getAppointmentDate()));
    reportDto.setDepartmentId(appointment.getDepartmentId());
    reportDto.setDepartmentName(appointment.getDepartmentName());
    reportDto.setGender(appointment.getTicket().getGenderName());
    reportDto.setAge(AgeUtil.getAge(appointment.getTicket().getDob(), appointment.getAppointmentDate()));
    return reportDto;
  }

  public static List<AppointmentDailyReportDto> toAppointmentDailyReportDtoList(List<Appointment> list) {
    return list.parallelStream()
        .map(AppointmentReportTransform::toAppointmentDailyReportDto)
        .collect(Collectors.toList());
  }

  public static AppointmentDailyReportDto toAppointmentDailyReportDto(PatientAdmissionInfoDto admissionInfoDto) {
    var reportDto = new AppointmentDailyReportDto();
    reportDto.setAppointmentDate(admissionInfoDto.getAdmissionDateTime().toLocalDate());
    reportDto.setAppointmentDateFormatted(DateUtility.formatDate(admissionInfoDto.getAdmissionDateTime().toLocalDate()));
    reportDto.setDepartmentId(admissionInfoDto.getDepartmentId());
    reportDto.setDepartmentName(admissionInfoDto.getDepartmentName());
    reportDto.setGender(admissionInfoDto.getGenderName());
    reportDto.setAge(AgeUtil.getAge(admissionInfoDto.getDob(), LocalDate.now()));
    reportDto.setIndoor(Boolean.TRUE);
    return reportDto;
  }

  public static List<AppointmentDailyReportDto> toAppointmentDailyReportDtoListFromPatientAdmissionInfoDto(List<PatientAdmissionInfoDto> list) {
    return list.parallelStream()
        .map(AppointmentReportTransform::toAppointmentDailyReportDto)
        .collect(Collectors.toList());
  }

  public static List<AppointmentDailyReportDto> toGroupByDepartmentWiseAppointmentDailyReportDtoList(List<AppointmentDailyReportDto> reportDtoList) {

    Map<String, List<AppointmentDailyReportDto>> appointmentMap = reportDtoList.stream()
        .collect(Collectors.groupingBy(AppointmentDailyReportDto::getDepartmentId));

    return appointmentMap.entrySet().stream()
        .map(itm-> {
          var reportDto = new AppointmentDailyReportDto();
          AppointmentDailyReportDto dto = itm.getValue().stream().findFirst().orElseThrow();
          BeanUtils.copyProperties(dto, reportDto);
          reportDto.setZeroTo4Male(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Male")
                  && itm2.getAge() >= 0 && itm2.getAge() <=4
                  && !itm2.isIndoor())
              .count());
          reportDto.setZeroTo4Female(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Female")
                  && itm2.getAge() >= 0 && itm2.getAge() <=4
                  && !itm2.isIndoor())
              .count());
          reportDto.setZeroTo4Total();

          reportDto.setFiveTo14Male(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Male")
                  && itm2.getAge() >= 5 && itm2.getAge() <=14
                  && !itm2.isIndoor())
              .count());
          reportDto.setFiveTo14Female(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Female")
                  && itm2.getAge() >= 5 && itm2.getAge() <=14
                  && !itm2.isIndoor())
              .count());
          reportDto.setFiveTo14Total();

          reportDto.setFifteenTo24Male(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Male")
                  && itm2.getAge() >= 15 && itm2.getAge() <=24
                  && !itm2.isIndoor())
              .count());
          reportDto.setFifteenTo24Female(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Female")
                  && itm2.getAge() >= 15 && itm2.getAge() <=24
                  && !itm2.isIndoor())
              .count());
          reportDto.setFifteenTo24Total();

          reportDto.setTwentyFiveTo49Male(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Male")
                  && itm2.getAge() >= 25 && itm2.getAge() <=49
                  && !itm2.isIndoor())
              .count());
          reportDto.setTwentyFiveTo49Female(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Female")
                  && itm2.getAge() >= 25 && itm2.getAge() <=49
                  && !itm2.isIndoor())
              .count());
          reportDto.setTwentyFiveTo49Total();

          reportDto.setAbove50Male(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Male")
                  && itm2.getAge() >= 50
                  && !itm2.isIndoor())
              .count());
          reportDto.setAbove50Female(itm.getValue().stream()
              .filter(itm2-> itm2.getGender().equalsIgnoreCase("Female")
                  && itm2.getAge() >= 50
                  && !itm2.isIndoor())
              .count());
          reportDto.setAbove50Total();

          reportDto.setGrandTotalMale();
          reportDto.setGrandTotalFemale();
          reportDto.setGrantTotalAll();

          reportDto.setIndoorTotalMale(itm.getValue().stream().filter(itm2-> itm2.getGender().equalsIgnoreCase("Male") && itm2.isIndoor()).count());
          reportDto.setIndoorTotalFemale(itm.getValue().stream().filter(itm2-> itm2.getGender().equalsIgnoreCase("Female") && itm2.isIndoor()).count());

          return reportDto;
        }).sorted(Comparator.comparing(AppointmentDailyReportDto::getDepartmentName)).collect(Collectors.toList());
  }

  public static int getTotalPrescribed(List<Appointment> appointmentList) {
    return (int) appointmentList.stream()
        .filter(itm-> itm.getAppointmentStatus().equals(AppointmentStatus.Prescribed)).count();
  }

  public static PatientAdmissionInfoSearchDto toPatientAdmissionInfoSearchDto(AppointmentSearchDto searchDto) {
   return PatientAdmissionInfoSearchDto.builder()
        .departmentId(searchDto.getDepartmentId())
        .admissionDateTimeFrom(LocalDateTime.of(searchDto.getStartDate(), LocalTime.now()))
        .admissionDateTimeTo(LocalDateTime.of(searchDto.getEndDate(), LocalTime.now()))
        .patientAdmissionStatusKeyList(List.of(
            PatientAdmissionStatus.ADMITTED,
            PatientAdmissionStatus.EMERGENCY_TO_IPD_TRANSFERRED,
            PatientAdmissionStatus.EMERGENCY_TO_ICU_TRANSFERRED,
            PatientAdmissionStatus.EMERGENCY_TO_LABOR_ROOM_TRANSFERRED,
            PatientAdmissionStatus.IPD_TO_IPD_TRANSFERRED,
            PatientAdmissionStatus.IPD_TO_ICU_TRANSFERRED,
            PatientAdmissionStatus.IPD_TO_LABOR_ROOM_TRANSFERRED,
            PatientAdmissionStatus.ICU_TO_IPD_TRANSFERRED,
            PatientAdmissionStatus.ICU_TO_LABOR_ROOM_TRANSFERRED,
            PatientAdmissionStatus.ICU_TO_ICU_TRANSFERRED,
            PatientAdmissionStatus.LABOR_ROOM_TO_IPD_TRANSFERRED,
            PatientAdmissionStatus.LABOR_ROOM_TO_ICU_TRANSFERRED,
            PatientAdmissionStatus.LABOR_ROOM_TO_LABOR_ROOM_TRANSFERRED,
            PatientAdmissionStatus.RECEIVED,
            PatientAdmissionStatus.DISCHARGE_REQUESTED,
            PatientAdmissionStatus.BILL_SETTLED,
            PatientAdmissionStatus.DEATH))
        .build();
  }


  public static Map<String, List<Appointment>> groupByDepartmentId(List<Appointment> appointmentList) {
    return appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getDepartmentId));
  }

  public static Map<String, List<Appointment>> groupByRoomId(List<Appointment> appointmentList) {
    return appointmentList.stream()
        .collect(Collectors.groupingBy(Appointment::getRoomId));
  }

}
