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
public class PrescriptionMedicineDto {
  private String id;
  private String prescriptionNcId;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String admissionId;
  private ItemDetailDto itemDetailDto;
  private String itemDetailId;
  private String itemName;
  private String packType;
  private String dosage;
  private String duration;
  private String brandId;
  private String brandName;
  private String inReportSerial;
  private String quantity;
  private String medicineComment;
  private String relationWithMeal;
  private String route;
  private String strength;
  private String continueIndicator;
  private String durationComment;
  private String durationMeasurementUnit;
  private String medicineDeliveryStatus;
  private String mixMedicineIndicator;
  private String mixMedicineGroup;
  private String doctorId;
  private String doctorName;
  private String nurseEntryIndicator;
  private String nurseId;
  private String nurseName;
  private String singleMedicineQuantityIndicator;
  private String multiDoseIndicator;
  private String additionalNote;
  private String mixMedGroupNo;
  private String mixMedGroupSequence;
  private String otNoteType;
  private String otRequestId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
