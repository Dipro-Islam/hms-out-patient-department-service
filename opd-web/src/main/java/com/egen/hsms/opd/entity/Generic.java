package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Table(name = "pms_generic")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Generic extends Auditable<String> {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "generic_pk_no")
    private Long id;

    @Column(name = "generic_uid")
    private String genericUid;

    @Column(name = "generic_name")
    private String genericName;

    @Column(name = "generic_description")
    private String genericDescription;

    @Column(name = "content")
    private String content;

    @Column(name = "usage")
    private String usage;

    @Column(name = "precaution")
    private String precaution;

    @Column(name = "side_effect")
    private String sideEffect;

    @Column(name = "others")
    private String others;

    @Column(name = "red_allert")
    private String redAllert;

    @Column(name = "red_alert_ind")
    private Integer redAlertInd;

    @Column(name = "red_alert_text")
    private String redAlertText;

    @Column(name = "instruction")
    private String instruction;

    @Column(name = "contra_indication")
    private String contraIndication;

    @Column(name = "description")
    private String description;

    @Column(name = "composition")
    private String composition;

    @Column(name = "pharmacology")
    private String pharmacology;

    @Column(name = "doses_administration")
    private String dosesAdministration;

    @Column(name = "pregnancy_lactation")
    private String pregnancyLactation;

    @Column(name = "drug_interaction")
    private String drugInteraction;

    @Column(name = "warning")
    private String warning;

    @Column(name = "color_code")
    private String colorCode;

    @Column(name = "status")
    private Integer status;

}
