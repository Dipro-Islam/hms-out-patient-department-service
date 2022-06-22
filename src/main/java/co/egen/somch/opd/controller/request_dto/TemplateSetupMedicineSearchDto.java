package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TemplateSetupMedicineSearchDto extends SearchDto {
  private String brandName;
  private String dosage;
  private String duration;
  private String genericName;
  private Integer inReportSerial;
  private String itemDetailId;
  private Double itemQuantity;
  private String medicineComment;
  private Integer prescriptionDataType;
  private String relationWithMeal;
  private String route;
  private String strength;
  private String templateSetupId;
  private Boolean continueIndicator;
  private String durationComment;
  private String durationMonitorUnit;
  private Integer mixMedicineIndicator;
  private Integer singleMedicineQuantityIndicator;
  private String packType;
  private Integer multiDoseIndicator;
  private Integer brandNameUniqueId;
  private String additionalNote;
}
