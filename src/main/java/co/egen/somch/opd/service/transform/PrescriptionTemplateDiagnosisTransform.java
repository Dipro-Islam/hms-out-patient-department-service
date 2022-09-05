package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateDiagnosisTransform {
  public static List<PrescriptionTemplateDiagnosis> mapPrescriptionTemplateDiagnosisList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoList) {
    return prescriptionTemplateDiagnosisDtoList.stream()
        .map(templateDiagnosisDto -> mapPrescriptionTemplateDiagnosis(prescriptionTemplate, templateDiagnosisDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateDiagnosis mapPrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDiagnosisDto templateDiagnosisDto) {
    PrescriptionTemplateDiagnosis prescriptionTemplateDiagnosis = PrescriptionTemplateDiagnosis.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .admissionId(templateDiagnosisDto.getAdmissionId())
        .diagnosisId(templateDiagnosisDto.getDiagnosisId())
        .diagnosis(templateDiagnosisDto.getDiagnosis())
        .opdLookupDetailNcId(templateDiagnosisDto.getOpdLookupDetailNcId())
        .diagnosisType(templateDiagnosisDto.getDiagnosisType())
        .build();
    if (Objects.nonNull(templateDiagnosisDto.getEnabled()) && templateDiagnosisDto.getEnabled() == false) {
      prescriptionTemplateDiagnosis.setEnabled(false);
    }
    return prescriptionTemplateDiagnosis;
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
