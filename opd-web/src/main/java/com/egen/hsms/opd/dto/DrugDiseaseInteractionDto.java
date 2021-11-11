package com.egen.hsms.opd.dto;

import lombok.Data;

@Data
public class DrugDiseaseInteractionDto {

    private Long id;
    private String drugName;
    private String diseasePrsLookup;
    private String diseaseName;
    private String interactionAlertMessage;
    private Integer severityInd;
    private Integer status;
    private String severityText;
}
