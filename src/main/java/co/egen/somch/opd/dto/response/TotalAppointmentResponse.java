package co.egen.somch.opd.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TotalAppointmentResponse {

  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private Integer totalAppointment;

}
