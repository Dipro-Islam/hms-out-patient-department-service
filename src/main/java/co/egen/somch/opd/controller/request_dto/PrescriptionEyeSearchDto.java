package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionEyeSearchDto implements Searchable {
  private String prescriptionId;
  private String admissionId;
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
  private String remarksTxt;
  private String glassType;
  private String usageType;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
