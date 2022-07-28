package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.MedicationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_medication")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedication extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medication_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "medication_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;

  @Column(name = "medicine_pack_type_id")
  private String medicinePackTypeId;

  @Column(name = "medicine_pack_type_name")
  private String medicinePackTypeName;

  @Column(name = "generic_Id")
  private String genericId;

  @Column(name = "generic_name")
  private String genericName;

  @Column(name = "medicine_id")
  private String medicineId;

  @Column(name = "medicine_name")
  private String medicineName;

  @Column(name = "total_medicine_quantity")
  private Double totalMedicineQuantity;

  @Column(name = "total_given_medicine_quantity")
  private Double givenMedicineQuantity;

  @Column(name = "replace_medicine_id")
  private String replaceMedicineId;

  @Column(name = "replace_medicine_name")
  private String replaceMedicineName;

  @Column(name = "total_given_replace_medicine_quantity")
  private Double givenReplaceMedicineQuantity;

  @Column(name = "replace_medicine_given_by")
  private String replaceMedicineGivenBy;

  @Column(name = "route_id")
  private String routeId;

  @Column(name = "route_name")
  private String routeName;

  @Column(name = "detail_note", length = 5000)
  private String detailNote;

  @Column(name = "medication_sequence")
  private Integer medicationSequence;

  @Column(name = "reference_id")
  private String referenceId;

  @OneToMany(mappedBy = "prescriptionMedication", fetch = FetchType.LAZY)
  private List<PrescriptionMedicationDose> prescriptionMedicationDoseList;

}
