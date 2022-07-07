package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateDiagnosisTransform {
  public static List<PrescriptionTemplateDiagnosis> mapPrescriptionTemplateDiagnosisList(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDto prescriptionTemplateDto) {
    return prescriptionTemplateDto.getPrescriptionTemplateDiagnosisDtoList().stream()
        .map(templateDiagnosisDto -> mapPrescriptionTemplateDiagnosis(prescriptionTemplate, templateDiagnosisDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionTemplateDiagnosis mapPrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDiagnosisDto templateDiagnosisDto) {
    return PrescriptionTemplateDiagnosis.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .prescriptionTemplateNcId(prescriptionTemplate.getPrescriptionTemplateNcId())
        .admissionId(templateDiagnosisDto.getAdmissionId())
        .diagnosisId(templateDiagnosisDto.getDiagnosisId())
        .diagnosis(templateDiagnosisDto.getDiagnosis())
        .opdLookupDetailNcId(templateDiagnosisDto.getOpdLookupDetailNcId())
        .diagnosisType(templateDiagnosisDto.getDiagnosisType())
        .build();
  }

  public static List<PrescriptionTemplateDiagnosisDto> mapPrescriptionTemplateDiagnosisDtoList(List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList) {
    return prescriptionTemplateDiagnosisList.stream()
        .map(templateDiagnosis -> mapPrescriptionTemplateDiagnosisDto(templateDiagnosis))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateDiagnosisDto mapPrescriptionTemplateDiagnosisDto(PrescriptionTemplateDiagnosis templateDiagnosis) {
    return PrescriptionTemplateDiagnosisDto.builder()
        .id(templateDiagnosis.getId())
        .prescriptionTemplateId(templateDiagnosis.getPrescriptionTemplateId())
        .prescriptionTemplateNcId(templateDiagnosis.getPrescriptionTemplateNcId())
        .admissionId(templateDiagnosis.getAdmissionId())
        .diagnosisId(templateDiagnosis.getDiagnosisId())
        .diagnosis(templateDiagnosis.getDiagnosis())
        .opdLookupDetailNcId(templateDiagnosis.getOpdLookupDetailNcId())
        .diagnosisType(templateDiagnosis.getDiagnosisType())
        .createdDate(templateDiagnosis.getCreatedDate())
        .lastModifiedDate(templateDiagnosis.getLastModifiedDate())
        .build();
  }
}
