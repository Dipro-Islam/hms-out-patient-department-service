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

  @Column(name = "drug_item_detail_id")
  private String itemDetailDrugId;

  @Column(name = "drug_name")
  private String drugName;

  @Column(name = "interact_drug_item_detail_id")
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
