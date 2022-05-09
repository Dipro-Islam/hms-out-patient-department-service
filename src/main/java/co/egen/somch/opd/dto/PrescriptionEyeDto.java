package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.Prescription;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionEyeDto {
  private String id;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String admission_id;
  private String axisLeftDailyValue;
  private String axisRightDailyValue;
  private String cylinderLensLeftDailyValue;
  private String cylinderLensRightDailyValue;
  private String sphericLensLeftDailyValue;
  private String sphericLensRightDailyValue;
  private String visualAcuityLeftDailyValue;
  private String visualAcuityRightDailyValue;
  private String axisLeftNormalValue;
  private String axisRightNormalValue;
  private String cylinderLensLeftNormalValue;
  private String cylinderLensRightNormalValue;
  private String sphericLensLeftNormalValue;
  private String sphericLensRightNormalValue;
  private String visualAcuityLeftNormalValue;
  private String visualAcuityRightNormalValue;
  private String addLeft;
  private String addRight;
  private Integer indicator;
  private String remarks;
  private String glassType;
  private String usageType;
}
