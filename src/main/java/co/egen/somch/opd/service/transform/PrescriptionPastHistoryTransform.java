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

  public static PrescriptionPastHistory mapPrescriptionPastHistory(Prescription prescription, PrescriptionPastHistoryDto pastHistoryDto) {
    PrescriptionPastHistory prescriptionPastHistory = PrescriptionPastHistory.builder()
        .id(pastHistoryDto.getId())
        .prescriptionId(prescription.getId())
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(pastHistoryDto.getAdmissionId())
        .pastHistoryId(pastHistoryDto.getPastHistoryId())
        .pastHistory(pastHistoryDto.getPastHistory())
        .opdLookupDetailNcId(pastHistoryDto.getOpdLookupDetailNcId())
        .duration(pastHistoryDto.getDuration())
        .durationUnitId(pastHistoryDto.getDurationUnitId())
        .durationUnitName(pastHistoryDto.getDurationUnitName())
        .build();
    if (Objects.nonNull(pastHistoryDto.getEnabled()) && pastHistoryDto.getEnabled() == false) {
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
        .prescriptionId(pastHistory.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(pastHistory.getPrescriptionNcId())
        .admissionId(pastHistory.getAdmissionId())
        .pastHistoryId(pastHistory.getPastHistoryId())
        .pastHistory(pastHistory.getPastHistory())
        .opdLookupDetailNcId(pastHistory.getOpdLookupDetailNcId())
        .duration(pastHistory.getDuration())
        .durationUnitId(pastHistory.getDurationUnitId())
        .durationUnitName(pastHistory.getDurationUnitName())
        .createdDate(pastHistory.getCreatedDate())
        .lastModifiedDate(pastHistory.getLastModifiedDate())
        .build();
  }
}
