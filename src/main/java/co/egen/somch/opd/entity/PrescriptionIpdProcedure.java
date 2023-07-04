package co.egen.somch.opd.entity;


import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_ipd_procedure")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionIpdProcedure extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id")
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

  @Column(name = "entry_by_id")
  private String entryById;

  @Column(name = "entry_by_name")
  private String entryByName;

  @Column(name = "service_item_id")
  private String serviceItemId;
  @Column(name = "service_item_name")
  private String serviceItemName;

  @Column(name = "quantity")
  private Double quantity;

  @Column(name = "clinical_lookup_detail_id_for_quantity_unit")
  private String clinicalLookupDetailIdForQuantityUnit;
  @Column(name = "clinical_lookup_detail_name_for_quantity_unit")
  private String clinicalLookupDetailNameForQuantityUnit;

  @Column(name = "remark")
  private String remark;

}
