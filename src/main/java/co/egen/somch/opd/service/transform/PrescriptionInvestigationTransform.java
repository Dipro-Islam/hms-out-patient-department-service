package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionInvestigationDto;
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
        .prescribedById(investigationDto.getPrescribedById())
        .prescribedByName(investigationDto.getPrescribedByName())
        .patientId(investigationDto.getPatientId())
        .patientRegId(investigationDto.getPatientRegId())
        .admissionId(investigationDto.getAdmissionId())
        .investigationId(investigationDto.getInvestigationId())
        .investigationName(investigationDto.getInvestigationName())
        .opdLookupDetailNcId(investigationDto.getOpdLookupDetailNcId())
//        .investigationFindingId(investigationDto.getInvestigationFindingId())
//        .investigationFindingName(investigationDto.getInvestigationFindingName())
        .investigationFindingNote(investigationDto.getInvestigationFindingNote())
        .investigationType(investigationDto.getInvestigationType())
        .reportDepartment(investigationDto.getReportDepartment())
        .reportDeliveryStatus(investigationDto.getReportDeliveryStatus())
        .reportId(investigationDto.getReportId())
        .build();
  }


  public static List<PrescriptionInvestigationDto> mapPrescriptionInvestigationDtoList(List<PrescriptionInvestigation> prescriptionInvestigationList) {
    return prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
        .collect(Collectors.toList());
  }

  public static PrescriptionInvestigationDto mapPrescriptionInvestigationDto(PrescriptionInvestigation investigation) {
    return PrescriptionInvestigationDto.builder()
        .id(investigation.getId())
        .prescriptionId(investigation.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(investigation.getPrescriptionNcId())
        .prescribedById(investigation.getPrescribedById())
        .prescribedByName(investigation.getPrescribedByName())
        .patientId(investigation.getPatientId())
        .patientRegId(investigation.getPatientRegId())
        .admissionId(investigation.getAdmissionId())
        .investigationId(investigation.getInvestigationId())
        .investigationName(investigation.getInvestigationName())
        .opdLookupDetailNcId(investigation.getOpdLookupDetailNcId())
//        .investigationFindingId(investigation.getInvestigationFindingId()) //todo add investigationFindingId in dto
//        .investigationFindingName(investigation.getInvestigationFindingName()) //todo add investigationFindingName in dto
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
