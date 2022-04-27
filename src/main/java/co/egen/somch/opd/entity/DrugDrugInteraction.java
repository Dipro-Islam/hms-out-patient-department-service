package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;


@Entity
@Table(name = "opd_drug_drug_interaction")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor

public class DrugDrugInteraction extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "drug_item_detail_id",
    foreignKey = @ForeignKey(name = "fk_opd_drug_drug_interaction_drug_item_detail_id"))
  private ItemDetail itemDetailDrug;

  @Column(name = "drug_item_detail_id", insertable = false, updatable = false)
  private String itemDetailDrugId;

  @Column(name = "drug_name")
  private String drugName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "interact_drug_item_detail_id",
    foreignKey = @ForeignKey(name = "fk_opd_drug_drug_interaction_interact_drug_item_detail_id"))
  private ItemDetail itemDetailInteractDrug;

  @Column(name = "interact_drug_item_detail_id", insertable = false, updatable = false)
  private String itemDetailInteractDrugId;

  @Column(name = "interact_drug_name")
  private String interactDrugName;

  @Column(name = "interaction_alert_msg")
  private String interactionAlertMsg;

  @Column(name = "severity_ind")
  private String severityInd;

  @Column(name = "severity_text")
  private String severityText;

}
