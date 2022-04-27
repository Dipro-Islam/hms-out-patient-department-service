package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;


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

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "drug_item_id",
            foreignKey = @ForeignKey(name = "fk_opd_drug_diseases_interaction_drug_item_id"))
    private ItemDetail itemDetail;

    @Column(name = "drug_item_id", insertable = false, updatable = false)
    private String drugItemId;

    @Column(name = "drug_name")
    private String drugName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "disease_id",
            foreignKey = @ForeignKey(name = "fk_opd_drug_diseases_interaction_disease_id"))
    private OpdLookupDetail opdLookupDetail;

    @Column(name = "disease_id", insertable = false, updatable = false)
    private String diseaseId;

    @Column(name = "disease_name")
    private String diseaseName;

    @Column(name = "interaction_alert_message")
    private String interactionAlertMessage ;

    @Column(name = "severity_indicator")
    private String severityIndicator ;

    @Column(name = "severity_text")
    private String severityText ;

  @OneToMany(mappedBy = "drugDiseaseInteraction", fetch = FetchType.LAZY)
  private List<PatientDrugDiseasesInteraction> patientDrugDiseasesInteractionList;

}
