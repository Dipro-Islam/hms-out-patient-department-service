package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;

public class PrescriptionTemplateTransform {

  public static PrescriptionTemplateDto mapPrescriptionTemplateDto(PrescriptionTemplate prescriptionTemplate) {
    return PrescriptionTemplateDto.builder()
      .id(prescriptionTemplate.getId())
      .name(prescriptionTemplate.getName())
      .prescribedById(prescriptionTemplate.getPrescribedById())
      .prescribedByName(prescriptionTemplate.getPrescribedByName())
      .departmentId(prescriptionTemplate.getDepartmentId())
      .departmentName(prescriptionTemplate.getDepartmentName())
      .disposalId(prescriptionTemplate.getDisposalId())
      .disposalName(prescriptionTemplate.getDisposalName())
      .disposalDuration(prescriptionTemplate.getDisposalDuration())
      .disposalDurationUnitId(prescriptionTemplate.getDisposalDurationUnitId())
      .disposalDurationUnitName(prescriptionTemplate.getDisposalDurationUnitName())
      .familyHistory(prescriptionTemplate.getFamilyHistory())
      .drugHistory(prescriptionTemplate.getDrugHistory())
      .personalHistory(prescriptionTemplate.getPersonalHistory())
      .travelHistory(prescriptionTemplate.getTravelHistory())
      .note(prescriptionTemplate.getNote())
      .manualPrescriptionDate(prescriptionTemplate.getManualPrescriptionDate())
      .placeOfPrescription(prescriptionTemplate.getPlaceOfPrescription())
      .clinicalId(prescriptionTemplate.getClinicalId())
      .clinicalName(prescriptionTemplate.getClinicalName())
      .medicoLegalId(prescriptionTemplate.getMedicoLegalId())
      .medicoLegalName(prescriptionTemplate.getMedicoLegalName())
      .deathTypeEnumKey(prescriptionTemplate.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescriptionTemplate.getDeathTypeEnumValue())
      .policeCaseFlag(prescriptionTemplate.getPoliceCaseFlag())
      .policeCaseNcId(prescriptionTemplate.getPoliceCaseNcId())
      .policeCaseReason(prescriptionTemplate.getPoliceCaseReason())
      .prescriptionTypeKey(prescriptionTemplate.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescriptionTemplate.getPrescriptionTypeValue())
      .build();
  }

  public static PrescriptionTemplate mapPrescriptionTemplate(PrescriptionTemplateDto prescriptionTemplateDto) {
    return PrescriptionTemplate.builder()
      .id(prescriptionTemplateDto.getId())
      .name(prescriptionTemplateDto.getName())
      .prescribedById(prescriptionTemplateDto.getPrescribedById())
      .prescribedByName(prescriptionTemplateDto.getPrescribedByName())
      .departmentId(prescriptionTemplateDto.getDepartmentId())
      .departmentName(prescriptionTemplateDto.getDepartmentName())
      .disposalId(prescriptionTemplateDto.getDisposalId())
      .disposalName(prescriptionTemplateDto.getDisposalName())
      .disposalDuration(prescriptionTemplateDto.getDisposalDuration())
      .disposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId())
      .disposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName())
      .familyHistory(prescriptionTemplateDto.getFamilyHistory())
      .drugHistory(prescriptionTemplateDto.getDrugHistory())
      .personalHistory(prescriptionTemplateDto.getPersonalHistory())
      .travelHistory(prescriptionTemplateDto.getTravelHistory())
      .note(prescriptionTemplateDto.getNote())
      .manualPrescriptionDate(prescriptionTemplateDto.getManualPrescriptionDate())
      .placeOfPrescription(prescriptionTemplateDto.getPlaceOfPrescription())
      .clinicalId(prescriptionTemplateDto.getClinicalId())
      .clinicalName(prescriptionTemplateDto.getClinicalName())
      .medicoLegalId(prescriptionTemplateDto.getMedicoLegalId())
      .medicoLegalName(prescriptionTemplateDto.getMedicoLegalName())
      .deathTypeEnumKey(prescriptionTemplateDto.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescriptionTemplateDto.getDeathTypeEnumValue())
      .policeCaseFlag(prescriptionTemplateDto.getPoliceCaseFlag())
      .policeCaseNcId(prescriptionTemplateDto.getPoliceCaseNcId())
      .policeCaseReason(prescriptionTemplateDto.getPoliceCaseReason())
      .prescriptionTypeKey(prescriptionTemplateDto.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescriptionTemplateDto.getPrescriptionTypeValue())
      .build();
  }

  public static void mapPrescriptionTemplate(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {


    prescriptionTemplate.setId(prescriptionTemplateDto.getId());
    prescriptionTemplate.setName(prescriptionTemplateDto.getName());
    prescriptionTemplate.setPrescribedById(prescriptionTemplateDto.getPrescribedById());
    prescriptionTemplate.setPrescribedByName(prescriptionTemplateDto.getPrescribedByName());
    prescriptionTemplate.setDepartmentId(prescriptionTemplateDto.getDepartmentId());
    prescriptionTemplate.setDepartmentName(prescriptionTemplateDto.getDepartmentName());
    prescriptionTemplate.setDisposalId(prescriptionTemplateDto.getDisposalId());
    prescriptionTemplate.setDisposalName(prescriptionTemplateDto.getDisposalName());
    prescriptionTemplate.setDisposalDuration(prescriptionTemplateDto.getDisposalDuration());
    prescriptionTemplate.setDisposalDurationUnitId(prescriptionTemplateDto.getDisposalDurationUnitId());
    prescriptionTemplate.setDisposalDurationUnitName(prescriptionTemplateDto.getDisposalDurationUnitName());
    prescriptionTemplate.setFamilyHistory(prescriptionTemplateDto.getFamilyHistory());
    prescriptionTemplate.setDrugHistory(prescriptionTemplateDto.getDrugHistory());
    prescriptionTemplate.setPersonalHistory(prescriptionTemplateDto.getPersonalHistory());
    prescriptionTemplate.setTravelHistory(prescriptionTemplateDto.getTravelHistory());
    prescriptionTemplate.setNote(prescriptionTemplateDto.getNote());
    prescriptionTemplate.setManualPrescriptionDate(prescriptionTemplateDto.getManualPrescriptionDate());
    prescriptionTemplate.setPlaceOfPrescription(prescriptionTemplateDto.getPlaceOfPrescription());
    prescriptionTemplate.setClinicalId(prescriptionTemplateDto.getClinicalId());
    prescriptionTemplate.setClinicalName(prescriptionTemplateDto.getClinicalName());
    prescriptionTemplate.setMedicoLegalId(prescriptionTemplateDto.getMedicoLegalId());
    prescriptionTemplate.setMedicoLegalName(prescriptionTemplateDto.getMedicoLegalName());
    prescriptionTemplate.setDeathTypeEnumKey(prescriptionTemplateDto.getDeathTypeEnumKey());
    prescriptionTemplate.setDeathTypeEnumValue(prescriptionTemplateDto.getDeathTypeEnumValue());
    prescriptionTemplate.setPoliceCaseFlag(prescriptionTemplateDto.getPoliceCaseFlag());
    prescriptionTemplate.setPoliceCaseNcId(prescriptionTemplateDto.getPoliceCaseNcId());
    prescriptionTemplate.setPoliceCaseReason(prescriptionTemplateDto.getPoliceCaseReason());
    prescriptionTemplate.setPrescriptionTypeKey(prescriptionTemplate.getPrescriptionTypeKey());
    prescriptionTemplate.setPrescriptionTypeValue(prescriptionTemplate.getPrescriptionTypeValue());
  }
}
