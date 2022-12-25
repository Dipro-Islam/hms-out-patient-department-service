package co.egen.somch.opd.dto.report;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionDentalTreatmentPlanReportDto {

  private String teethName;
  private String step;
  private String description;
  private String plannedDate; // 24/12/2011
  private String treatmentDate; // 24/12/2011
}
