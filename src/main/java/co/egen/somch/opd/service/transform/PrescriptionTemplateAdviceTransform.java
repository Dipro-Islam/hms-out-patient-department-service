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

  public static PrescriptionTemplateAdvice mapPrescriptionTemplateAdvice(
          PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateAdviceDto prescriptionTemplateAdviceDto) {
    PrescriptionTemplateAdvice prescriptionTemplateAdvice = PrescriptionTemplateAdvice.builder()
            .id(prescriptionTemplateAdviceDto.getId())
            .prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateAdviceDto.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateAdviceDto.getUserInput())
            .opdLookupDetailId(prescriptionTemplateAdviceDto.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateAdviceDto.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateAdviceDto.getOpdLookupDetailNcId())
            .build();
    prescriptionTemplateAdvice.setEnabled(prescriptionTemplateAdviceDto.getEnabled());

    return prescriptionTemplateAdvice;
  }

  public static List<PrescriptionTemplateAdviceDto> mapPrescriptionTemplateAdviceDtoList(List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList) {
    return prescriptionTemplateAdviceList.stream()
            .map(prescriptionTemplateAdvice -> mapPrescriptionTemplateAdviceDto(prescriptionTemplateAdvice))
            .collect(Collectors.toList());
  }

  public static PrescriptionTemplateAdviceDto mapPrescriptionTemplateAdviceDto(PrescriptionTemplateAdvice prescriptionTemplateAdvice) {
    return PrescriptionTemplateAdviceDto.builder()
            .id(prescriptionTemplateAdvice.getId())
            //.prescriptionTemplate(prescriptionTemplate)
            .prescriptionTemplateId(prescriptionTemplateAdvice.getPrescriptionTemplateId())
            .userInput(prescriptionTemplateAdvice.getUserInput())
            .opdLookupDetailId(prescriptionTemplateAdvice.getOpdLookupDetailId())
            .opdLookupDetailName(prescriptionTemplateAdvice.getOpdLookupDetailName())
            .opdLookupDetailNcId(prescriptionTemplateAdvice.getOpdLookupDetailNcId())
            .enabled(prescriptionTemplateAdvice.getEnabled())
            .build();
  }
}
