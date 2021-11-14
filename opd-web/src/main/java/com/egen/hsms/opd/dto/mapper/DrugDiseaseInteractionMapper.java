package com.egen.hsms.opd.dto.mapper;

import com.egen.hsms.opd.dto.DrugDiseaseInteractionDto;
import com.egen.hsms.opd.entity.DrugDiseaseInteraction;
import org.springframework.stereotype.Service;

@Service
public class DrugDiseaseInteractionMapper {

    public DrugDiseaseInteraction request(DrugDiseaseInteractionDto dto) {

        DrugDiseaseInteraction drugDiseaseInteraction = new DrugDiseaseInteraction();

        drugDiseaseInteraction.setDrugName(dto.getDrugName());
        drugDiseaseInteraction.setDiseaseName(dto.getDiseaseName());
        drugDiseaseInteraction.setInteractionAlertMessage(dto.getInteractionAlertMessage());
        drugDiseaseInteraction.setSeverityInd(dto.getSeverityInd());
        drugDiseaseInteraction.setSeverityText(dto.getSeverityText());
        drugDiseaseInteraction.setStatus(dto.getStatus());

        return drugDiseaseInteraction;
    }



    public DrugDiseaseInteractionDto response( DrugDiseaseInteraction drugDiseaseInteraction) {

        DrugDiseaseInteractionDto dto = new DrugDiseaseInteractionDto();

        dto.setDrugName(drugDiseaseInteraction.getDrugName());
        dto.setDiseaseName(drugDiseaseInteraction.getDiseaseName());
        dto.setInteractionAlertMessage(drugDiseaseInteraction.getInteractionAlertMessage());
        dto.setSeverityInd(drugDiseaseInteraction.getSeverityInd());
        dto.setSeverityText(drugDiseaseInteraction.getSeverityText());
        dto.setStatus(drugDiseaseInteraction.getStatus());

        return dto;
    }

}
