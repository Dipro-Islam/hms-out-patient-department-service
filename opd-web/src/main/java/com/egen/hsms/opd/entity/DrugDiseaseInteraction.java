package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.Data;

import javax.persistence.*;


@Entity
@Table(name = "emr_drug_disease_interact" )
@Data
public class DrugDiseaseInteraction extends Auditable<String> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "drug_disease_interact_pk_no")
    private Long id;
    @Column(name = "drug_item_pk_no")
    private Long drugItemPkNo;
    @Column(name = "drug_name")
    private String drugName;
    @Column(name = "disease_prs_lookuplist_pk_no")
    private String diseasePrsLookup;
    @Column(name = "disease_name")
    private String diseaseName;
    @Column(name = "interaction_alert_msg")
    private String interactionAlertMessage;
    @Column(name = "severity_ind")
    private Integer severityInd;
    @Column(name = "severity_text")
    private String severityText;

}
