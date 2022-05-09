package co.egen.somch.opd.entity;

import co.egen.somch.opd.enums.OtNoteType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_detail")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDetail extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_detail_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "head_id")
  private String headId; //department, Opd_service_item, Opd_setup_detail, reg_lookup-detail

  @Column(name = "prescription_data", length = 500)
  private String prescriptionData;

  @Column(name = "finding", length = 500)
  private String finding;

  @Column(name = "quantity", length = 500)
  private String quantity;

  @Column(name = "billing_indicator")
  private Integer billingIndicator;

  @Column(name = "dental_treatment_step")
  private Integer dentalTreatmentStep;

  @Column(name = "report_delivery_status", length = 20)
  private String reportDeliveryStatus;

  @Column(name = "dental_treatment_plan", length = 2000)
  private String dentalTreatmentPlan;

  @Column(name = "ot_note_type")
  @Enumerated(EnumType.STRING)
  private OtNoteType otNoteType;

  @Column(name = "ot_request_id")
  private String otRequestId;

  @Column(name = "update_prescription_data", length = 500)
  private String updatePrescriptionData;

}
