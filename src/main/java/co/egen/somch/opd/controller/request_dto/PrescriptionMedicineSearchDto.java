package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionMedicineSearchDto implements Searchable {
  private String prescriptionId;
  private String admissionId;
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
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
