package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateTherapyDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateTherapy;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateTherapyTransform {

  public static List<PrescriptionTemplateTherapy> toPrescriptionTemplateTherapyList(
    PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTherapyDto> prescriptionTemplateTherapyDtoList) {

    return prescriptionTemplateTherapyDtoList.stream()
            .map(procedureTemplateDto -> toPrescriptionTemplateTherapy(prescriptionTemplate, procedureTemplateDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateTherapy toPrescriptionTemplateTherapy(
          PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateTherapyDto procedureTemplateDto) {
    PrescriptionTemplateTherapy prescriptionTemplateTherapy = PrescriptionTemplateTherapy.builder()
            .id(procedureTemplateDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(procedureTemplateDto.getPrescriptionTemplateId())
            .userInput(procedureTemplateDto.getUserInput())
            .opdLookupDetailId(procedureTemplateDto.getOpdLookupDetailId())
            .opdLookupDetailName(procedureTemplateDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(procedureTemplateDto.getOpdLookupDetailNcId())
            .build();
    prescriptionTemplateTherapy.setEnabled(procedureTemplateDto.getEnabled());

    return prescriptionTemplateTherapy;
  }

  public static List<PrescriptionTemplateTherapyDto> toPrescriptionTemplateTherapyDtoList(List<PrescriptionTemplateTherapy> prescriptionTemplateTherapyList) {
    return prescriptionTemplateTherapyList.stream()
            .map(prescriptionTemplateTherapy -> toPrescriptionTemplateTherapyDto(prescriptionTemplateTherapy))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateTherapyDto toPrescriptionTemplateTherapyDto(PrescriptionTemplateTherapy prescriptionTemplateTherapy) {
    return PrescriptionTemplateTherapyDto.builder()
            .id(prescriptionTemplateTherapy.getId())
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateTherapy.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateTherapy.getUserInput())
            .opdLookupDetailId(prescriptionTemplateTherapy.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateTherapy.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateTherapy.getOpdLookupDetailNcId())
            .enabled(prescriptionTemplateTherapy.getEnabled())
            .build();
  }
}
