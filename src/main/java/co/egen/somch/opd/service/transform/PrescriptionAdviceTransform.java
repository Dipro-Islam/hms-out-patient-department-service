package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionAdviceDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAdvice;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionAdviceTransform {
  public static List<PrescriptionAdvice> mapPrescriptionAdviceList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionAdviceDtoList().stream()
        .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdvice mapPrescriptionAdvice(Prescription prescription, PrescriptionAdviceDto prescriptionAdviceDto) {
    return PrescriptionAdvice.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .adviceId(prescriptionAdviceDto.getAdviceId())
        .adviceName(prescriptionAdviceDto.getAdviceName())
        .build();
  }

  public static List<PrescriptionAdviceDto> mapPrescriptionAdviceDtoList(List<PrescriptionAdvice> prescriptionAdviceList, PrescriptionDto prescriptionDto) {
    return prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionDto, prescriptionAdvice))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdviceDto mapPrescriptionAdviceDto(PrescriptionDto prescriptionDto, PrescriptionAdvice advice) {
    return PrescriptionAdviceDto.builder()
        .id(advice.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(advice.getAdmissionId())
        .adviceId(advice.getAdviceId())
        .adviceName(advice.getAdviceName())
        .createdDate(advice.getCreatedDate())
        .lastModifiedDate(advice.getLastModifiedDate())
        .build();
  }
}
