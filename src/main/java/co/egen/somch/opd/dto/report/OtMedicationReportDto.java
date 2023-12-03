package co.egen.somch.opd.dto.report;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OtMedicationReportDto {

  private String medicineName;
  private String routeName;
  private String frequency;
  private String duration;
  private String quantity;
}
