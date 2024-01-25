package co.egen.somch.opd.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class TotalPrescriptionDoctorWiseResponse {

  private LocalDate startDate;
  private String startDateFormatted;
  private LocalDate endDate;
  private String endDateFormatted;
  private String doctorId;
  private String doctorName;
  private Integer totalPrescription;

}
