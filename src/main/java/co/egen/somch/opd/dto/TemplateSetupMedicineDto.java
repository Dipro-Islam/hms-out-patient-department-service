package co.egen.somch.opd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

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
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
