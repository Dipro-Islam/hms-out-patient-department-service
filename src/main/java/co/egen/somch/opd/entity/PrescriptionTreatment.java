package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_treatment")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTreatment extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  private Double treatmentSerial;

  @Column(name = "medication_type_key")
  @Enumerated(EnumType.STRING)
  private MedicationType medicationTypeKey;     //SINGLE_MEDICATION_SINGLE_DOSE   SINGLE_MEDICATION_MULTI_DOSE  MULTI_MEDICATION_SINGLE_DOSE

  @Column(name = "multi_Medication_Ref_Id")
  private String multiMedicationRefId;    // reference id for multi medication

  @Column(name = "multi_Dose_Ref_Id")
  private String multiDoseRefId;     // reference id for multi dose

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id")
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "prescribed_by_id")
  private String prescribedById;  //doctor id

  @Column(name = "prescribed_by_name")
  private String prescribedByName;  //doctor id

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "pack_type_enum_key")
  @Enumerated(EnumType.STRING)
  private PackTypeEnum packTypeEnumKey;

  @Column(name = "pack_type_enum_value")
  private String packTypeEnumValue;

  @Column(name = "generic_Id")
  private String genericId;    // lookupdetail id

  @Column(name = "generic_name")
  private String genericName;  // lookupdetail name

  @Column(name = "medicine_id")
  private String medicineId; // lookupdetail id

  @Column(name = "medicine_name")
  private String medicineName; // lookupdetail name

  @Column(name = "route_id")
  private String routeId;

  @Column(name = "route_name")
  private String routeName;

  @Column(name = "detail_note", length = 5000)
  private String detailNote;

  @Column(name = "medication_sequence")
  private Integer medicationSequence;

  @Column(name = "dose_id")
  private String doseId;     // uuid lookupDetailId by lookupEnum Dose

  @Column(name = "dose_name")
  private String doseName;  // 1+1+1 lookupDetailName by lookupEnum Dose

  @Column(name = "number_of_dose")
  private Integer numberOfDose; // 3  // napa 3 piece everyday

  @Column(name = "dose_quantity")
  private String doseQuantity; //2ml

  @Column(name = "duration")
  private Integer duration; // 7

  @Column(name = "duration_unit_id")
  private String durationUnitId; //uuid lookupDetailId by lookupEnum Duration

  @Column(name = "duration_unit_name")
  private String durationUnitName; //day lookupDetailName by lookupEnum Duration

  @Column(name = "total_medicine")
  private Double totalMedicine; // 21

  @Column(name = "instruction_id")
  private String instructionId; //uuid lookupDetailId by lookupEnum Instruction

  @Column(name = "instruction_name")
  private String instructionName; //uuid lookupDetailName by lookupEnum Instruction

  @Column(name = "strength")
  private String strength;

  @Column(name = "medicine_note", length = 5000)
  private String medicineNote;

  @Column(name = "dose_sequence")
  private Integer doseSequence;

  @Column(name = "continue_indicator")
  private Boolean continueIndicator;

  @Column(name = "replace_medicine_id")
  private String replaceMedicineId;  //from pharmacy

  @Column(name = "replace_medicine_name")
  private String replaceMedicineName;  //from pharmacy

  @Column(name = "given_total_medicine")
  private Double givenTotalMedicine;  //from pharmacy

  @Column(name = "given_total_medicine_for_replace")
  private Double givenTotalMedicineForReplace;  //from pharmacy

  @Column(name = "replace_medicine_given_by")
  private String replaceMedicineGivenBy;  //from pharmacy


}
