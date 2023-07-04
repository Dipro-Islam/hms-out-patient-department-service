package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionIpdProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionIpdProcedure;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionIpdProcedureTransform {
  public static List<PrescriptionIpdProcedure> mapPrescriptionIpdProcedureList(Prescription prescription, List<PrescriptionIpdProcedureDto> prescriptionIpdProcedureDtoList) {
    return prescriptionIpdProcedureDtoList.stream()
      .map(ipdProcedureDto -> mapPrescriptionIpdProcedure(prescription, ipdProcedureDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionIpdProcedure mapPrescriptionIpdProcedure(Prescription prescription, PrescriptionIpdProcedureDto ipdProcedureDto) {
    PrescriptionIpdProcedure prescriptionIpdProcedure = PrescriptionIpdProcedure.builder()
      .id(ipdProcedureDto.getId())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .onBehalfOfDoctorId(ipdProcedureDto.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(ipdProcedureDto.getOnBehalfOfDoctorName())
      .entryById(ipdProcedureDto.getEntryById())
      .entryByName(ipdProcedureDto.getEntryByName())
      .serviceItemId(ipdProcedureDto.getServiceItemId())
      .serviceItemName(ipdProcedureDto.getServiceItemName())
      .quantity(ipdProcedureDto.getQuantity())
      .clinicalLookupDetailIdForQuantityUnit(ipdProcedureDto.getClinicalLookupDetailIdForQuantityUnit())
      .clinicalLookupDetailNameForQuantityUnit(ipdProcedureDto.getClinicalLookupDetailNameForQuantityUnit())
      .remark(ipdProcedureDto.getRemark())
      .build();
    if (Objects.nonNull(ipdProcedureDto.getEnabled()) && ipdProcedureDto.getEnabled() == false) {
      prescriptionIpdProcedure.setEnabled(false);
    }
    return prescriptionIpdProcedure;
  }

  public static List<PrescriptionIpdProcedureDto> mapPrescriptionIpdProcedureDtoList(List<PrescriptionIpdProcedure> prescriptionIpdProcedureList) {
    return prescriptionIpdProcedureList.stream()
      .map(prescriptionIpdProcedure -> mapPrescriptionIpdProcedureDto(prescriptionIpdProcedure))
      .collect(Collectors.toList());
  }

  public static PrescriptionIpdProcedureDto mapPrescriptionIpdProcedureDto(PrescriptionIpdProcedure ipdProcedure) {
    return PrescriptionIpdProcedureDto.builder()
      .id(ipdProcedure.getId())
      .prescriptionId(ipdProcedure.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .patientId(ipdProcedure.getPatientId())
      .patientRegId(ipdProcedure.getPatientRegId())
      .prescriptionNcId(ipdProcedure.getPrescriptionNcId())
      .admissionId(ipdProcedure.getAdmissionId())
      .admissionNcId(ipdProcedure.getAdmissionNcId())
      .onBehalfOfDoctorId(ipdProcedure.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(ipdProcedure.getOnBehalfOfDoctorName())
      .entryById(ipdProcedure.getEntryById())
      .entryByName(ipdProcedure.getEntryByName())
      .serviceItemId(ipdProcedure.getServiceItemId())
      .serviceItemName(ipdProcedure.getServiceItemName())
      .quantity(ipdProcedure.getQuantity())
      .clinicalLookupDetailIdForQuantityUnit(ipdProcedure.getClinicalLookupDetailIdForQuantityUnit())
      .clinicalLookupDetailNameForQuantityUnit(ipdProcedure.getClinicalLookupDetailNameForQuantityUnit())
      .remark(ipdProcedure.getRemark())

      .enabled(ipdProcedure.getEnabled())
      .createdDate(ipdProcedure.getCreatedDate())
      .lastModifiedDate(ipdProcedure.getLastModifiedDate())
      .build();
  }
}
