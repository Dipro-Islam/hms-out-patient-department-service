package co.egen.somch.opd.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "opd_patient_drug_diseases_interaction")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientDrugDiseasesInteraction extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "patient_id")
    private String patientId;

    @Column(name = "date_of_drug_disease")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateOfDrugDisease;

    @Column(name = "identified_doctor")
    private String identifiedDoctor;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id",
            foreignKey = @ForeignKey(name = "fk_opd_patient_drug_disease_interaction_prescription_id"))
    private Prescription prescription;

    @Column(name = "prescription_id", insertable = false, updatable = false)
    private String prescriptionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_disease_interact_id",
            foreignKey = @ForeignKey(name = "fk_opd_patient_drug_disease_interaction_drug_disease_interact_id"))
    private DrugDiseaseInteraction drugDiseaseInteraction;

    @Column(name = "drug_disease_interact_id", insertable = false, updatable = false)
    private String drugDiseaseInteractionId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_detail_id",
            foreignKey = @ForeignKey(name = "fk_opd_patient_drug_disease_interaction_item_detail_id"))
    private ItemDetail itemDetail;

    @Column(name = "item_detail_id", insertable = false, updatable = false)
    private String itemDetailId;


    @Column(name = "drug_name")
    private String drugName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disease_opd_lookup_detail_id",
            foreignKey = @ForeignKey(name = "fk_opd_patient_drug_disease_interaction_disease_opd_lookup_detail_id"))
    private OpdLookupDetail opdLookupDetail;

    @Column(name = "disease_opd_lookup_detail_id", insertable = false, updatable = false)
    private String opdLookupDetailId;

    @Column(name = "diseases_name")
    private String diseasesName;

    @Column(name = "severity_text")
    private String severityText;

    @Column(name = "interaction_alert_message")
    private String interactionAlertMessage;

    @Column(name = "severity_indicator")
    private String severityIndicator;

}
