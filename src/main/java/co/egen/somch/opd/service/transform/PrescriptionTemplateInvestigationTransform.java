package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateInvestigation;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateInvestigationTransform {
  public static List<PrescriptionTemplateInvestigation> mapPrescriptionTemplateInvestigationList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateInvestigationDto> prescriptionTemplateInvestigationDtoList) {

    return prescriptionTemplateInvestigationDtoList.stream()
        .map(templateInvestigationDto -> mapPrescriptionTemplateInvestigation(prescriptionTemplate, templateInvestigationDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateInvestigation mapPrescriptionTemplateInvestigation(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateInvestigationDto investigationTemplateDto) {
    PrescriptionTemplateInvestigation prescriptionTemplateInvestigation = PrescriptionTemplateInvestigation.builder()
        .prescriptionTemplate(prescriptionTemplate)
        .prescriptionTemplateId(prescriptionTemplate.getId())
        .prescribedById(investigationTemplateDto.getPrescribedById())
        .prescribedByName(investigationTemplateDto.getPrescribedByName())
        .patientId(investigationTemplateDto.getPatientId())
        .patientRegId(investigationTemplateDto.getPatientRegId())
        .admissionId(investigationTemplateDto.getAdmissionId())
        .investigationType(investigationTemplateDto.getInvestigationType())
        .investigationId(investigationTemplateDto.getInvestigationId())
        .investigationCode(investigationTemplateDto.getInvestigationCode())
        .investigationName(investigationTemplateDto.getInvestigationName())
        .departmentType(investigationTemplateDto.getDepartmentType())
        .departmentId(investigationTemplateDto.getDepartmentId())
        .departmentName(investigationTemplateDto.getDepartmentName())
        .branchId(investigationTemplateDto.getBranchId())
        .investigationFindingNote(investigationTemplateDto.getInvestigationFindingNote())
        .reportDeliveryStatus(investigationTemplateDto.getReportDeliveryStatus())
        .reportId(investigationTemplateDto.getReportId())
        .build();
    if (Objects.nonNull(investigationTemplateDto.getEnabled()) && investigationTemplateDto.getEnabled() == false) {
      prescriptionTemplateInvestigation.setEnabled(false);
    }
    return prescriptionTemplateInvestigation;
  }


  public static List<PrescriptionTemplateInvestigationDto> mapPrescriptionTemplateInvestigationDtoList(List<PrescriptionTemplateInvestigation> prescriptionTemplateInvestigationList) {
    return prescriptionTemplateInvestigationList.stream()
        .map(prescriptionTemplateInvestigation -> mapPrescriptionTemplateInvestigationDto(prescriptionTemplateInvestigation))
        .collect(Collectors.toList());
  }

  public static PrescriptionTemplateInvestigationDto mapPrescriptionTemplateInvestigationDto(PrescriptionTemplateInvestigation prescriptionTemplateInvestigation) {
    return PrescriptionTemplateInvestigationDto.builder()
        .id(prescriptionTemplateInvestigation.getId())
        .prescriptionTemplateId(prescriptionTemplateInvestigation.getPrescriptionTemplateId())
        .prescribedById(prescriptionTemplateInvestigation.getPrescribedById())
        .prescribedByName(prescriptionTemplateInvestigation.getPrescribedByName())
        .patientId(prescriptionTemplateInvestigation.getPatientId())
        .patientRegId(prescriptionTemplateInvestigation.getPatientRegId())
        .admissionId(prescriptionTemplateInvestigation.getAdmissionId())
        .investigationType(prescriptionTemplateInvestigation.getInvestigationType())
        .investigationId(prescriptionTemplateInvestigation.getInvestigationId())
        .investigationCode(prescriptionTemplateInvestigation.getInvestigationCode())
        .investigationName(prescriptionTemplateInvestigation.getInvestigationName())
        .departmentType(prescriptionTemplateInvestigation.getDepartmentType())
        .departmentId(prescriptionTemplateInvestigation.getDepartmentId())
        .departmentName(prescriptionTemplateInvestigation.getDepartmentName())
        .branchId(prescriptionTemplateInvestigation.getBranchId())
        .investigationFindingNote(prescriptionTemplateInvestigation.getInvestigationFindingNote())
        .reportDeliveryStatus(prescriptionTemplateInvestigation.getReportDeliveryStatus())
        .reportId(prescriptionTemplateInvestigation.getReportId())
        .createdDate(prescriptionTemplateInvestigation.getCreatedDate())
        .lastModifiedDate(prescriptionTemplateInvestigation.getLastModifiedDate())
        .build();
  }
}
