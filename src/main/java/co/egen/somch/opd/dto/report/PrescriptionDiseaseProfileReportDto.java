package co.egen.somch.opd.dto.report;

import lombok.*;

import java.util.Objects;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionDiseaseProfileReportDto {
  private String diseaseName;
  private Long age0To9;
  private Long age10To24;
  private Long age25To49;
  private Long age50To80;
  private Long age80Plus;
  private Long totalCount;
  public void setTotalCount() {
    this.totalCount = Objects.requireNonNullElse(age0To9, 0L)
      + Objects.requireNonNullElse(age10To24, 0L)
      + Objects.requireNonNullElse(age25To49, 0L)
      + Objects.requireNonNullElse(age50To80, 0L)
      + Objects.requireNonNullElse(age80Plus, 0L);
  }
}
