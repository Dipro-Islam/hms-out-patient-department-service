package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.OpdLookupEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_procedure")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionProcedure extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "user_input")
  private String userInput;
  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;
  @Column(name = "opd_lookup_detail_name")
  private String opdLookupDetailName;
  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId;

  @Column(name = "opd_lookup_enum_key")
  @Enumerated(EnumType.STRING)
  private OpdLookupEnum opdLookupEnumKey;

  @Column(name = "opd_lookup_enum_value")
  private String opdLookupEnumValue;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_procedure_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "on_behalf_of_doctor_id")
  private String onBehalfOfDoctorId;

  @Column(name = "on_behalf_of_doctor_name")
  private String onBehalfOfDoctorName;

  @Column(name = "given_by_nurse_id")
  private String givenByNurseId;

  @Column(name = "given_by_nurse_name")
  private String givenByNurseName;

  @Column(name = "quantity")
  private String quantity;

  @Column(name = "quantity_unit_id")
  private String quantityUnitId;

  @Column(name = "quantity_unit_name")
  private String quantityUnitName;

  @Column(name = "remark")
  private String remark;
}
