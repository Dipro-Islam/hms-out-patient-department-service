package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PathologyTestTemplateDTO {
    private String id;
    private String uid;
    private String name;
    private String description;
    private String interpretation;
    private String objNoFrom; // resultEntryPage
    private String resultEntryName;
    private String objNoReport; // Report Template
    private String reportName;
    private String testMethod;
    private String analyzerDescription;
    private String comments;
    private String note;
    private String plainTextInd;
    private String tempReportheader;
    private String cuttOffPrompt;
    private String testLvlInterpretationPrompt;
}
