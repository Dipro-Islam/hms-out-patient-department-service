package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_prescription_template_medication")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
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

  @Column(name = "pack_type_key")
  @Enumerated(EnumType.STRING)
  private PackTypeEnum packTypeEnumKey;

  @Column(name = "pack_type_value")
  private String packTypeEnumValue;

  @Column(name = "generic_Id")
  private String genericId;

  @Column(name = "generic_name")
  private String genericName;

  @Column(name = "medicine_id")
  private String medicineId;

  @Column(name = "medicine_name")
  private String medicineName;

  @Column(name = "total_medicine_quantity")
  private Double totalMedicineQuantity; //21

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

  @OneToMany(mappedBy = "prescriptionTemplateMedication", fetch = FetchType.LAZY)
  private List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList;

}
