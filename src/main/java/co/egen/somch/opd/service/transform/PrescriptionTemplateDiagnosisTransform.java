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
            .id(templateDiagnosisDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(templateDiagnosisDto.getPrescriptionTemplateId())
            .userInput(templateDiagnosisDto.getUserInput())
            .opdLookupDetailId(templateDiagnosisDto.getOpdLookupDetailId())
            .opdLookupDetailName(templateDiagnosisDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(templateDiagnosisDto.getOpdLookupDetailNcId())
            .diagnosisType(templateDiagnosisDto.getDiagnosisType())
            .build();

    prescriptionTemplateDiagnosis.setEnabled(templateDiagnosisDto.getEnabled());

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
           // .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(templateDiagnosis.getPrescriptionTemplateId())
            .userInput(templateDiagnosis.getUserInput())
            .opdLookupDetailId(templateDiagnosis.getOpdLookupDetailId())
            .opdLookupDetailName(templateDiagnosis.getOpdLookupDetailName())
            .opdLookupDetailNcId(templateDiagnosis.getOpdLookupDetailNcId())
            .diagnosisType(templateDiagnosis.getDiagnosisType())
            .enabled(templateDiagnosis.getEnabled())
            .build();
  }
}
