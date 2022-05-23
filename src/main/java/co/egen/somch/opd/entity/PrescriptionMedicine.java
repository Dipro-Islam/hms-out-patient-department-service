package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_medicine")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedicine extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medicine_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "admission_id")
  private String admissionId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "item_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medicine_item_id"))
  private ItemDetail itemDetail;

  @Column(name = "item_id", insertable = false, updatable = false)
  private String itemDetailId;

  @Column(name = "item_name", length = 500)
  private String itemName;

  @Column(name = "pack_type", length = 50)
  private String packType;

  @Column(name = "dosage", length = 500)
  private String dosage;

  @Column(name = "duration", length = 500)
  private String duration;

  @Column(name = "brand_id")
  private String brandId;

  @Column(name = "brand_name", length = 500)
  private String brandName;

  @Column(name = "in_report_serial")
  private String inReportSerial;

  @Column(name = "quantity")
  private String quantity;

  @Column(name = "medicine_comment", length = 500)
  private String medicineComment;

  @Column(name = "relation_with_meal", length = 500)
  private String relationWithMeal;

  @Column(name = "route", length = 500)
  private String route;

  @Column(name = "strength", length = 500)
  private String strength;

  @Column(name = "continue_indicator")
  private String continueIndicator;

  @Column(name = "duration_comment", length = 500)
  private String durationComment;

  @Column(name = "duration_measurement_unit", length = 500)
  private String durationMeasurementUnit;

  @Column(name = "medicine_delivery_status")
  private String medicineDeliveryStatus;

  @Column(name = "mix_medicine_indicator")
  private String mixMedicineIndicator;

  @Column(name = "mix_medicine_group", length = 500)
  private String mixMedicineGroup;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "doctor_name", length = 100)
  private String doctorName;

  @Column(name = "nurse_entry_indicator")
  private String nurseEntryIndicator;

  @Column(name = "nurse_id")
  private String nurseId;

  @Column(name = "nurse_name", length = 100)
  private String nurseName;

  @Column(name = "single_medicine_quantity_indicator")
  private String singleMedicineQuantityIndicator;

  @Column(name = "multi_dose_indicator")
  private String multiDoseIndicator;

  @Column(name = "additional_note", length = 500)
  private String additionalNote;

  @Column(name = "mix_med_group_no")
  private String mixMedGroupNo;

  @Column(name = "mix_med_group_sequence")
  private String mixMedGroupSequence;

  @Column(name = "ot_note_type", length = 50)
  private String otNoteType;

  @Column(name = "ot_request_id")
  private String otRequestId;

}
