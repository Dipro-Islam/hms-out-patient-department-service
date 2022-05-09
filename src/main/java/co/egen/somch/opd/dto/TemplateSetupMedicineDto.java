package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.ItemDetail;
import co.egen.somch.opd.entity.TemplateSetup;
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
public class TemplateSetupMedicineDto {
  private String id;
  private String brandName;
  private String dosage;
  private String duration;
  private String genericName;
  private Integer inReportSerial;
  private ItemDetailDto itemDetailDto;
  private String itemDetailId;
  private Double itemQuantity;
  private String medicineComment;
  private Integer prescriptionDataType;
  private String relationWithMeal;
  private String route;
  private String strength;
  private TemplateSetupDto templateSetupDto;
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
