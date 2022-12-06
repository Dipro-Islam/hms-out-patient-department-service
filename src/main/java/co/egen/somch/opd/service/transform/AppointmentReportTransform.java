package co.egen.somch.opd.service.transform;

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
    dto.setDepartmentName(appointment.getDepartmentName());
    dto.setDoctorId(appointment.getDoctorId());
    dto.setDoctorName(appointment.getDoctorName());
    dto.setTotalAppointment(appointmentList.size());
    return dto;

  }

}
