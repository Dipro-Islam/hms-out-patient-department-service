package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionPastHistoryDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionPastHistory;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionPastHistoryTransform {
  public static List<PrescriptionPastHistory> mapPrescriptionPastHistoryList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionPastHistoryDtoList().stream()
        .map(pastHistoryDto -> mapPrescriptionPastHistory(prescription, pastHistoryDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionPastHistory mapPrescriptionPastHistory(Prescription prescription, PrescriptionPastHistoryDto pastHistoryDto) {
    return PrescriptionPastHistory.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(pastHistoryDto.getAdmissionId())
        .pastHistoryId(pastHistoryDto.getPastHistoryId())
        .pastHistory(pastHistoryDto.getPastHistory())
        .duration(pastHistoryDto.getDuration())
        .durationUnitId(pastHistoryDto.getDurationUnitId())
        .durationUnitName(pastHistoryDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionPastHistoryDto> mapPrescriptionPastHistoryDtoList(List<PrescriptionPastHistory> prescriptionPastHistoryList, PrescriptionDto prescriptionDto) {
    return prescriptionPastHistoryList.stream()
        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionDto, prescriptionPastHistory))
        .collect(Collectors.toList());
  }

  public static PrescriptionPastHistoryDto mapPrescriptionPastHistoryDto(PrescriptionDto prescriptionDto, PrescriptionPastHistory pastHistory) {
    return PrescriptionPastHistoryDto.builder()
        .id(pastHistory.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(pastHistory.getAdmissionId())
        .pastHistoryId(pastHistory.getPastHistoryId())
        .pastHistory(pastHistory.getPastHistory())
        .duration(pastHistory.getDuration())
        .durationUnitId(pastHistory.getDurationUnitId())
        .durationUnitName(pastHistory.getDurationUnitName())
        .createdDate(pastHistory.getCreatedDate())
        .lastModifiedDate(pastHistory.getLastModifiedDate())
        .build();
  }
}
