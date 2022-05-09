package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.ItemDetail;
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
public class PrescriptionMedicineDto {
  private String id;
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
  private String singleMedicineQuantityInd;
  private String multiDoseIndicator;
  private String additionalNote;
  private String mixMedGroupNo;
  private String mixMedGroupSequence;
  private String otNoteType;
  private String otRequestId;
}
