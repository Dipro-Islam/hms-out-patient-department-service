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
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .prescribedById(investigationDto.getPrescribedById())
        .prescribedByName(investigationDto.getPrescribedByName())
        .patientId(investigationDto.getPatientId())
        .patientRegId(investigationDto.getPatientRegId())
        .admissionId(investigationDto.getAdmissionId())
        .investigationType(investigationDto.getInvestigationType())
        .investigationId(investigationDto.getInvestigationId())
        .investigationCode(investigationDto.getInvestigationCode())
        .investigationName(investigationDto.getInvestigationName())
        .departmentType(investigationDto.getDepartmentType())
        .departmentId(investigationDto.getDepartmentId())
        .departmentName(investigationDto.getDepartmentName())
        .branchId(investigationDto.getBranchId())
        .investigationFindingNote(investigationDto.getInvestigationFindingNote())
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
        .prescriptionNcId(investigation.getPrescriptionNcId())
        .prescribedById(investigation.getPrescribedById())
        .prescribedByName(investigation.getPrescribedByName())
        .patientId(investigation.getPatientId())
        .patientRegId(investigation.getPatientRegId())
        .admissionId(investigation.getAdmissionId())
        .investigationType(investigation.getInvestigationType())
        .investigationId(investigation.getInvestigationId())
        .investigationCode(investigation.getInvestigationCode())
        .investigationName(investigation.getInvestigationName())
        .departmentType(investigation.getDepartmentType())
        .departmentId(investigation.getDepartmentId())
        .departmentName(investigation.getDepartmentName())
        .branchId(investigation.getBranchId())
        .investigationFindingNote(investigation.getInvestigationFindingNote())
        .reportDeliveryStatus(investigation.getReportDeliveryStatus())
        .reportId(investigation.getReportId())
        .createdDate(investigation.getCreatedDate())
        .lastModifiedDate(investigation.getLastModifiedDate())
        .build();
  }
}
