package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.time.LocalDate;


@Entity
@Table(name = "opd_drug_diseases_interaction")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DrugDiseaseInteraction extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "patient_id")
    private String patientId;

    @Column(name = "date_of_drug_disease")
    private LocalDate dateOfDrugDisease;

    @Column(name = "identified_doctor")
    private String identifiedDoctor;

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "drug_disease_interact_id")
    private String drugDiseaseInteractId;

    @Column(name = "drug_disease_interact_item_id")
    private String drugDiseaseInteractItemId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_detail_id",
            foreignKey = @ForeignKey(name = "fk_opd_drug_diseases_interaction_item_detail_id"))
    private ItemDetail itemDetail;

    @Column(name = "item_detail_id", insertable = false, updatable = false)
    private String itemDetailId;

    @Column(name = "drug_name")
    private String drugName;

    @Column(name = "disease_opd_lookuplist_id")
    private String diseaseOpdLookupListId;

    @Column(name = "disease_name")
    @Size(max = 200)
    private String diseaseName;

    @Column(name = "interaction_alert_msg")
    @Size(max = 200)
    private String interactionAlertMsg;

    @Column(name = "severity_ind")
    private Integer severityInd;

    @Column(name = "severity_text")
    private String severityText;

    @Column(name = "diseases_id")
    private String diseasesId;

    @Column(name = "diseases_name")
    private String diseasesName;

    @Column(name = "interaction_alert_message")
    private String interactionAlertMessage;

    @Column(name = "severity_indicator")
    private String severityIndicator;


}
