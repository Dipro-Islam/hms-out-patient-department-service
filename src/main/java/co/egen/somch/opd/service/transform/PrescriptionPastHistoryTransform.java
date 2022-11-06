package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionPastHistoryDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionPastHistory;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionPastHistoryTransform {
  public static List<PrescriptionPastHistory> mapPrescriptionPastHistoryList(Prescription prescription, List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList) {

    return prescriptionPastHistoryDtoList.stream()
      .map(pastHistoryDto -> mapPrescriptionPastHistory(prescription, pastHistoryDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionPastHistory mapPrescriptionPastHistory(Prescription prescription, PrescriptionPastHistoryDto prescriptionPastHistoryDto) {
    PrescriptionPastHistory prescriptionPastHistory = PrescriptionPastHistory.builder()
      .id(prescriptionPastHistoryDto.getId())
      .userInput(prescriptionPastHistoryDto.getUserInput())
      .opdLookupDetailId(prescriptionPastHistoryDto.getOpdLookupDetailId())
      .opdLookupDetailName(prescriptionPastHistoryDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(prescriptionPastHistoryDto.getOpdLookupDetailNcId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .admissionId(prescriptionPastHistoryDto.getAdmissionId())

      .duration(prescriptionPastHistoryDto.getDuration())
      .durationUnitId(prescriptionPastHistoryDto.getDurationUnitId())
      .durationUnitName(prescriptionPastHistoryDto.getDurationUnitName())
      .build();
    if (Objects.nonNull(prescriptionPastHistoryDto.getEnabled()) && prescriptionPastHistoryDto.getEnabled() == false) {
      prescriptionPastHistory.setEnabled(false);
    }
    return prescriptionPastHistory;
  }

  public static List<PrescriptionPastHistoryDto> mapPrescriptionPastHistoryDtoList(List<PrescriptionPastHistory> prescriptionPastHistoryList) {
    return prescriptionPastHistoryList.stream()
      .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionPastHistory))
      .collect(Collectors.toList());
  }

  public static PrescriptionPastHistoryDto mapPrescriptionPastHistoryDto(PrescriptionPastHistory pastHistory) {
    return PrescriptionPastHistoryDto.builder()
      .id(pastHistory.getId())

      .opdLookupDetailNcId(pastHistory.getOpdLookupDetailNcId())
      .opdLookupDetailNcId(pastHistory.getOpdLookupDetailNcId())
      .opdLookupDetailNcId(pastHistory.getOpdLookupDetailNcId())
      .opdLookupDetailNcId(pastHistory.getOpdLookupDetailNcId())

      .prescriptionId(pastHistory.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .prescriptionNcId(pastHistory.getPrescriptionNcId())
      .admissionId(pastHistory.getAdmissionId())

      .duration(pastHistory.getDuration())
      .durationUnitId(pastHistory.getDurationUnitId())
      .durationUnitName(pastHistory.getDurationUnitName())
      .createdDate(pastHistory.getCreatedDate())
      .lastModifiedDate(pastHistory.getLastModifiedDate())
      .build();
  }
}
