package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAdviceDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAdvice;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateAdviceTransform {
  public static List<PrescriptionTemplateAdvice> mapPrescriptionTemplateAdviceList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAdviceDto> prescriptionTemplateAdviceDtoList) {
    return prescriptionTemplateAdviceDtoList.stream()
        .map(prescriptionTemplateAdviceDto -> mapPrescriptionTemplateAdvice(prescriptionTemplate, prescriptionTemplateAdviceDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateAdvice mapPrescriptionTemplateAdvice(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateAdviceDto prescriptionTemplateAdviceDto) {
    PrescriptionTemplateAdvice prescriptionTemplateAdvice = PrescriptionTemplateAdvice.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .adviceId(prescriptionTemplateAdviceDto.getAdviceId())
        .adviceName(prescriptionTemplateAdviceDto.getAdviceName())
        .opdLookupDetailNcId(prescriptionTemplateAdviceDto.getOpdLookupDetailNcId())
        .build();
    if (Objects.nonNull(prescriptionTemplateAdviceDto.getEnabled()) && prescriptionTemplateAdviceDto.getEnabled() == false) {
      prescriptionTemplateAdvice.setEnabled(false);
    }
    return prescriptionTemplateAdvice;
  }

  public static List<PrescriptionTemplateAdviceDto> mapPrescriptionTemplateAdviceDtoList(List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList) {
    return prescriptionTemplateAdviceList.stream()
        .map(prescriptionTemplateAdvice -> mapPrescriptionTemplateAdviceDto(prescriptionTemplateAdvice))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateAdviceDto mapPrescriptionTemplateAdviceDto(PrescriptionTemplateAdvice advice) {
    return PrescriptionTemplateAdviceDto.builder()
        .id(advice.getId())
        .prescriptionTemplateId(advice.getPrescriptionTemplateId())
        .admissionId(advice.getAdmissionId())
        .adviceId(advice.getAdviceId())
        .adviceName(advice.getAdviceName())
        .opdLookupDetailNcId(advice.getOpdLookupDetailNcId())
        .createdDate(advice.getCreatedDate())
        .lastModifiedDate(advice.getLastModifiedDate())
        .build();
  }
}
