package com.egen.hsms.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenericDTO {
    private String id;
    private String genericUid;
    private String genericName;
    private String genericDescription;
    private String content;
    private String usage;
    private String precaution;
    private String sideEffect;
    private String others;
    private String redAllert;
    private String redAlertInd; // int
    private String redAlertText;
    private String instruction;
    private String contraIndication;
    private String description;
    private String composition;
    private String pharmacology;
    private String dosesAdministration;
    private String pregnancyLactation;
    private String drugInteraction;
    private String warning;
    private String colorCode;
    private Boolean status; // int
}
