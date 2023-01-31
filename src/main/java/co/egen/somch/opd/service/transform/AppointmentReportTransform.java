package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentDetailReportDto;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.dto.report.TicketCollectionDetailReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Ticket;
import co.egen.somch.opd.dto.report.DepartmentWiseAppointmentSummaryReportDto;
import co.egen.somch.opd.entity.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class AppointmentReportTransform {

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
    dto.setAppointmentFormattedDate(DateUtility.getStringFromDate(appointment.getAppointmentDate(),"dd/MM/yyyy"));
    dto.setDepartmentName(appointment.getDepartmentName());
    dto.setRoomNo(appointment.getRoomName());
    dto.setDoctorId(appointment.getDoctorId());
    dto.setDoctorName(appointment.getDoctorName());
    dto.setTotalAppointment(appointmentList.size());
    List<Appointment> prescribedList = appointmentList
        .stream().filter(itm-> itm.getAppointmentStatus().equals(AppointmentStatus.Prescribed))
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
    dto.setRoomId(appointment.getRoomId());
    dto.setRoomName(appointment.getRoomName());
    dto.setPatientNcId(appointment.getPatientRegId());
    dto.setAppointmentNcId(appointment.getAppointmentNcId());
    dto.setDoctorId(appointment.getCreatedBy());
    dto.setSerialNo(appointment.getSerialNo());
    dto.setStatus(appointment.getAppointmentStatus().equals(AppointmentStatus.Prescribed) ? "Prescribed": "Appointed");
    return dto;

  }

  public static  List<DepartmentWiseAppointmentDetailReportDto> toDepartmentWiseAppointmentDetailReportDtoList(List<Appointment> list) {
    return list.stream()
        .map(AppointmentReportTransform::toDepartmentWiseAppointmentDetailReportDto)
        .collect(Collectors.toList());
  }

}
