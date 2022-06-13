package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionInvestigationDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionInvestigation;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionInvestigationTransform {
  public static List<PrescriptionInvestigation> mapPrescriptionInvestigationList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
        .map(investigationDto -> mapPrescriptionInvestigation(prescription, investigationDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionInvestigation mapPrescriptionInvestigation(Prescription prescription, PrescriptionInvestigationDto investigationDto) {
    return PrescriptionInvestigation.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(investigationDto.getAdmissionId())
        .investigationId(investigationDto.getInvestigationId())
        .investigationName(investigationDto.getInvestigationName())
        .investigationFindingId(investigationDto.getInvestigationFindingId())
        .investigationFindingName(investigationDto.getInvestigationFindingName())
        .investigationFindingNote(investigationDto.getInvestigationFindingNote())
        .investigationType(investigationDto.getInvestigationType())
        .reportDepartment(investigationDto.getReportDepartment())
        .reportDeliveryStatus(investigationDto.getReportDeliveryStatus())
        .reportId(investigationDto.getReportId())
        .build();
  }


  public static List<PrescriptionInvestigationDto> mapPrescriptionInvestigationDtoList(List<PrescriptionInvestigation> prescriptionInvestigationList, PrescriptionDto prescriptionDto) {
    return prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionDto, prescriptionInvestigation))
        .collect(Collectors.toList());
  }

  public static PrescriptionInvestigationDto mapPrescriptionInvestigationDto(PrescriptionDto prescriptionDto, PrescriptionInvestigation investigation) {
    return PrescriptionInvestigationDto.builder()
        .id(investigation.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(investigation.getAdmissionId())
        .investigationId(investigation.getInvestigationId())
        .investigationName(investigation.getInvestigationName())
        .investigationFindingId(investigation.getInvestigationFindingId())
        .investigationFindingName(investigation.getInvestigationFindingName())
        .investigationFindingNote(investigation.getInvestigationFindingNote())
        .investigationType(investigation.getInvestigationType())
        .reportDepartment(investigation.getReportDepartment())
        .reportDeliveryStatus(investigation.getReportDeliveryStatus())
        .reportId(investigation.getReportId())
        .createdDate(investigation.getCreatedDate())
        .lastModifiedDate(investigation.getLastModifiedDate())
        .build();
  }
}
