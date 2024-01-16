package co.egen.somch.opd.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TotalAppointmentDepartmentWiseResponse {

  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private String departmentId;
  private String departmentName;
  private Integer totalAppointment;

}
