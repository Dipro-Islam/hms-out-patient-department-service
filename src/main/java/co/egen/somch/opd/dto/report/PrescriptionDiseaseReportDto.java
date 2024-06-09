package co.egen.somch.opd.dto.report;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionDiseaseReportDto {
  private String name;
  private Integer ageFrom0To9;
  private Integer ageFrom10To24;
  private Integer ageFrom25To49;
  private Integer ageFrom50To80;
  private Integer ageFrom80Plus;
}
