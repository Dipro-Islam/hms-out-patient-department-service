package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionInvestigationDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionInvestigation;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionInvestigationTransform {
  public static List<PrescriptionInvestigation> mapPrescriptionInvestigationList(Prescription prescription, List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList) {
    return prescriptionInvestigationDtoList.stream()
      .map(investigationDto -> mapPrescriptionInvestigation(prescription, investigationDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionInvestigation mapPrescriptionInvestigation(Prescription prescription, PrescriptionInvestigationDto investigationDto) {
    PrescriptionInvestigation prescriptionInvestigation = PrescriptionInvestigation.builder()
      .id(investigationDto.getId())
      .prescription(prescription)
      .prescriptionId(prescription.getId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .prescribedById(prescription.getPrescribedById())
      .prescribedByName(prescription.getPrescribedByName())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(investigationDto.getAdmissionId())
      .admissionNcId(investigationDto.getAdmissionNcId())
      .investigationStatusEnumKey(investigationDto.getInvestigationStatusEnumKey())
      .investigationTypeEnumKey(investigationDto.getInvestigationTypeEnumKey())
      .investigationId(investigationDto.getInvestigationId())
      .investigationCode(investigationDto.getInvestigationCode())
      .investigationName(investigationDto.getInvestigationName())
      .departmentId(investigationDto.getDepartmentId())
      .departmentName(investigationDto.getDepartmentName())
      .branchId(investigationDto.getBranchId())
      .investigationFindingNote(investigationDto.getInvestigationFindingNote())
      .reportDeliveryStatus(investigationDto.getReportDeliveryStatus())
      .reportId(investigationDto.getReportId())
      .onBehalfOfDoctorId(investigationDto.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(investigationDto.getOnBehalfOfDoctorName())
      .build();
    if (Objects.nonNull(investigationDto.getEnabled()) && investigationDto.getEnabled() == false) {
      prescriptionInvestigation.setEnabled(false);
    }
    return prescriptionInvestigation;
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
      .admissionNcId(investigation.getAdmissionNcId())
      .investigationStatusEnumKey(investigation.getInvestigationStatusEnumKey())
      .investigationTypeEnumKey(investigation.getInvestigationTypeEnumKey())
      .investigationId(investigation.getInvestigationId())
      .investigationCode(investigation.getInvestigationCode())
      .investigationName(investigation.getInvestigationName())
      .departmentId(investigation.getDepartmentId())
      .departmentName(investigation.getDepartmentName())
      .branchId(investigation.getBranchId())
      .investigationFindingNote(investigation.getInvestigationFindingNote())
      .reportDeliveryStatus(investigation.getReportDeliveryStatus())
      .reportId(investigation.getReportId())
      .createdDate(investigation.getCreatedDate())
      .lastModifiedDate(investigation.getLastModifiedDate())
      .onBehalfOfDoctorId(investigation.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(investigation.getOnBehalfOfDoctorName())
      .enabled(investigation.getEnabled())
      .build();
  }
}
