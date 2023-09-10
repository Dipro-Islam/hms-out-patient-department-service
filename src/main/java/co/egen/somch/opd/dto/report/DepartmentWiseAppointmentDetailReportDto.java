package co.egen.somch.opd.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentWiseAppointmentDetailReportDto {

  private LocalDate appointmentDate; // group by
  private String appointmentFormattedDate;
  private String departmentId;
  private String departmentName;
  private String roomId; // group by
  private String roomName;
  private String patientNcId;
  private String patientName;
  private String doctorId;
  private String doctorName;
  private String gender;
  private String appointmentNcId;
  private Integer serialNo;
  private String status;
}
