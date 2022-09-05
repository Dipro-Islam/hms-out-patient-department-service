package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAdvice;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionAdviceTransform {
  public static List<PrescriptionAdvice> mapPrescriptionAdviceList(Prescription prescription, List<PrescriptionAdviceDto> prescriptionAdviceDtoList) {
    return prescriptionAdviceDtoList.stream()
        .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdvice mapPrescriptionAdvice(Prescription prescription, PrescriptionAdviceDto prescriptionAdviceDto) {
    PrescriptionAdvice prescriptionAdvice = PrescriptionAdvice.builder()
        .id(prescriptionAdviceDto.getId())
        .prescriptionId(prescription.getId())
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .adviceId(prescriptionAdviceDto.getAdviceId())
        .adviceName(prescriptionAdviceDto.getAdviceName())
        .opdLookupDetailNcId(prescriptionAdviceDto.getOpdLookupDetailNcId())
        .build();
    if (Objects.nonNull(prescriptionAdviceDto.getEnabled()) && prescriptionAdviceDto.getEnabled() == false) {
      prescriptionAdvice.setEnabled(false);
    }
    return prescriptionAdvice;
  }

  public static List<PrescriptionAdviceDto> mapPrescriptionAdviceDtoList(List<PrescriptionAdvice> prescriptionAdviceList) {
    return prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdviceDto mapPrescriptionAdviceDto(PrescriptionAdvice advice) {
    return PrescriptionAdviceDto.builder()
        .id(advice.getId())
        .prescriptionId(advice.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(advice.getPrescriptionNcId())
        .admissionId(advice.getAdmissionId())
        .adviceId(advice.getAdviceId())
        .adviceName(advice.getAdviceName())
        .opdLookupDetailNcId(advice.getOpdLookupDetailNcId())
        .createdDate(advice.getCreatedDate())
        .lastModifiedDate(advice.getLastModifiedDate())
        .build();
  }
}
