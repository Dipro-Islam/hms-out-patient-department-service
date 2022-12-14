package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAllergyDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAllergy;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateAllergyTransform {

  public static List<PrescriptionTemplateAllergy> mapPrescriptionTemplateAllergyList(
          PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAllergyDto> prescriptionTemplateAllergyDtoList) {
    return prescriptionTemplateAllergyDtoList.stream()
            .map(prescriptionTemplateAllergyDto -> mapPrescriptionTemplateAllergy(prescriptionTemplate, prescriptionTemplateAllergyDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateAllergy mapPrescriptionTemplateAllergy(
          PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateAllergyDto prescriptionTemplateAllergyDto) {

    PrescriptionTemplateAllergy prescriptionTemplateAllergy = PrescriptionTemplateAllergy.builder()
            .id(prescriptionTemplateAllergyDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateAllergyDto.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateAllergyDto.getUserInput())
            .opdLookupDetailId(prescriptionTemplateAllergyDto.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateAllergyDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateAllergyDto.getOpdLookupDetailNcId())
            .allergySeverityId(prescriptionTemplateAllergyDto.getAllergySeverityId())
            .allergySeverityName(prescriptionTemplateAllergyDto.getAllergySeverityName())
            .allergyDate(prescriptionTemplateAllergyDto.getAllergyDate())
            .allergyType(prescriptionTemplateAllergyDto.getAllergyType())
            .build();
    prescriptionTemplateAllergy.setEnabled(prescriptionTemplateAllergyDto.getEnabled());

    return prescriptionTemplateAllergy;
  }

  public static List<PrescriptionTemplateAllergyDto> mapPrescriptionTemplateAllergyDtoList(
          List<PrescriptionTemplateAllergy> prescriptionTemplateAllergyList) {
    return prescriptionTemplateAllergyList.stream()
            .map(prescriptionTemplateAllergy -> mapPrescriptionTemplateAllergyDto(prescriptionTemplateAllergy))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateAllergyDto mapPrescriptionTemplateAllergyDto(
          PrescriptionTemplateAllergy prescriptionTemplateAllergy) {
    PrescriptionTemplateAllergyDto prescriptionTemplateAllergyDto = PrescriptionTemplateAllergyDto.builder()
            .id(prescriptionTemplateAllergy.getId())
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateAllergy.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateAllergy.getUserInput())
            .opdLookupDetailId(prescriptionTemplateAllergy.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateAllergy.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateAllergy.getOpdLookupDetailNcId())
            .allergySeverityId(prescriptionTemplateAllergy.getAllergySeverityId())
            .allergySeverityName(prescriptionTemplateAllergy.getAllergySeverityName())
            .allergyDate(prescriptionTemplateAllergy.getAllergyDate())
            .allergyType(prescriptionTemplateAllergy.getAllergyType())
            .enabled(prescriptionTemplateAllergy.getEnabled())
            .build();
    return prescriptionTemplateAllergyDto;
  }
}
