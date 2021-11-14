package com.egen.hsms.opd.entity;

import com.egen.hsms.common.entity.Auditable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;


@Entity
@Table(name = "dmp_s_testtemplate")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiagnosticTestTemplate extends Auditable<String> {
    private static final long serialVersionUID = 8141704936569874330L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "test_temp_pk_no")
    private Long id;

    @Column(name = "test_temp_uid")
    private String uid;

    @Column(name = "temp_name")
    private String name;

    @Column(name = "temp_desc")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "obj_no_frm")
    private PrescriptionLookupList objNoFrom;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "obj_no_rpt")
    private PrescriptionLookupList objNoReport;

    @Column(name = "analyzer_desc")
    private String analyzerDescription;

    @Column(name = "interpretation")
    private String interpretation;

    @Column(name = "plain_text")
    private String plainText;

    @Column(name = "test_method")
    private String testMethod;

    @Column(name = "comments")
    private String comments;

    @Column(name = "note")
    private String note;

    @Column(name = "cuttoff_prompt")
    private String cuttOffPrompt;

    @Column(name = "test_lvl_interpretation_prompt")
    private String testLvlInterpretationPrompt;

    @Column(name = "temp_reportheader")
    private String tempReportheader;

    @Column(name = "interpretation_ind")
    private Integer interpretationInd;

    @Column(name = "test_method_ind")
    private Integer testMethodInd;

    @Column(name = "analyzer_desc_ind")
    private Integer analyzerDescInd;

    @Column(name = "comments_ind")
    private Integer commentsInd;

    @Column(name = "note_ind")
    private Integer noteInd;

    @Column(name = "plain_text_ind")
    private Integer plainTextInd;

    @Column(name = "report_header_ind")
    private Integer reportHeaderInd;

    @Column(name = "cutoff_ind")
    private Integer cutoffInd;

    @Column(name = "test_lvl_interpretation_ind")
    private Integer testLvlInterpretationInd;

    @Column(name = "attr_group_ind")
    private Integer attrGroupInd;

    @Column(name = "obj_no_rpt_dgt")
    private String objNoRtDgt;

    @Column(name = "analyzer_desc_prompt")
    private String analyzerDescPrompt;

    @Column(name = "interpretation_prompt")
    private String interpretationPrompt;

    @Column(name = "plain_text_prompt")
    private String plainTextPrompt;

    @Column(name = "test_method_prompt")
    private String testMethodPrompt;

    @Column(name = "comments_prompt")
    private String commentsPrompt;

    @Column(name = "note_prompt")
    private String notePrompt;

    @Column(name = "form_url")
    private String formUrl;

    @Column(name = "report_url")
    private String reportUrl;

    @Column(name = "status")
    private Integer status = 1;

}
