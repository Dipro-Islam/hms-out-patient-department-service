package co.egen.somch.opd.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentWiseAppointmentSummaryReportDto {

  private String departmentId;
  private String departmentName;
  private String doctorId;
  private String doctorName;
  private LocalDate appointmentDate;
  private String appointmentFormattedDate;
  private String roomId;
  private String roomNo;
  private Integer totalAppointment;
  private Integer totalPrescription;
}
