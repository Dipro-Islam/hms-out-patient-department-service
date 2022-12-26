package co.egen.somch.opd.dto.prescription_report;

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
  private String plannedDate;
  private String treatmentDate;
}
