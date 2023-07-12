package co.egen.somch.opd.dto.prescription_report;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionLabelReportDto {
  private String label;
  private String text;
  private Double treatmentSerial;

}
