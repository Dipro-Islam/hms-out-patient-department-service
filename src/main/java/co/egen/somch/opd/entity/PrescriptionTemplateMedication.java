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
@Table(name = "opd_prescription_template_medication")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionTemplateMedication extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_template_medication_prescription_template_id"))
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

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

  @Column(name = "item_id")
  private String itemId;//lookup todo need to remove

  @Column(name = "item_name")
  private String itemName;//lookup todo need to remove

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

  @Column(name = "medicine_pack_type_id")
  private String medicinePackTypeId;

  @Column(name = "medicine_pack_type_name")
  private String medicinePackTypeName;

  @Column(name = "generic_Id")
  private String genericId;

  @Column(name = "generic_name")
  private String genericName;

  @Column(name = "brand_id")
  private String brandId;

  @Column(name = "brand_name")
  private String brandName;

  @Column(name = "route_id")
  private String routeId;

  @Column(name = "route_name")
  private String routeName;

  @Column(name = "detail_note", length = 5000)
  private String detailNote;

  @Column(name = "medication_sequence")
  private Integer medicationSequence;

  @Column(name = "medication_reference_id")
  private String medicationReferenceId;

  @OneToMany(mappedBy = "prescriptionTemplateMedication", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList;

}
