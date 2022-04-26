package co.egen.somch.opd.entity;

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

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "admission_id")
    private String admissionId;

    @Column(name = "head_id")
    private String headId;

    @Column(name = "prescription_data")
    private String prescriptionData;

    @Column(name = "finding")
    private String finding;

    @Column(name = "quantity")
    private String quantity;

    @Column(name = "billing_indicator")
    private String billingIndicator;

    @Column(name = "dental_treatment_step")
    private String dentalTreatmentStep;

    @Column(name = "report_delivery_status")
    private String reportDeliveryStatus;

    @Column(name = "dental_treatment_plan")
    private String dentalTreatmentPlan;

    @Column(name = "ot_note_type")
    private String otNoteType;

    @Column(name = "ot_request_id")
    private String otRequestId;

    @Column(name = "update_prescription_data")
    private String updatePrescriptionData;

}
