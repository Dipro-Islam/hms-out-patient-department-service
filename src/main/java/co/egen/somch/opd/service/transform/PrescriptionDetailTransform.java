package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDetailDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDetail;

import java.util.Objects;

public class PrescriptionDetailTransform {
  public static PrescriptionDetailDto preparePrescriptionDetailDto(PrescriptionDetail prescriptionDetail, PrescriptionDetailDto.PrescriptionDetailDtoBuilder builderDto) {
    return builderDto
        .id(prescriptionDetail.getId())
        .prescriptionDto(Objects.nonNull(prescriptionDetail.getPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescriptionDetail.getPrescription(), PrescriptionDto.builder()) : null)
        .prescriptionId(prescriptionDetail.getPrescriptionId())
        .admissionId(prescriptionDetail.getAdmissionId())
        .headId(prescriptionDetail.getHeadId())
        .prescriptionData(prescriptionDetail.getPrescriptionData())
        .finding(prescriptionDetail.getFinding())
        .quantity(prescriptionDetail.getQuantity())
        .billingIndicator(prescriptionDetail.getBillingIndicator())
        .dentalTreatmentStep(prescriptionDetail.getDentalTreatmentStep())
        .reportDeliveryStatus(prescriptionDetail.getReportDeliveryStatus())
        .otNoteType(prescriptionDetail.getOtNoteType())
        .otRequestId(prescriptionDetail.getOtRequestId())
        .updatePrescriptionData(prescriptionDetail.getUpdatePrescriptionData())
        .createdDate(prescriptionDetail.getCreatedDate())
        .lastModifiedDate(prescriptionDetail.getLastModifiedDate())
        .build();
  }

  public static PrescriptionDetail preparePrescriptionDetail(PrescriptionDetail.PrescriptionDetailBuilder builder, PrescriptionDetailDto prescriptionDetailDto) {
    return builder
        .id(prescriptionDetailDto.getId())
        .prescription(Objects.nonNull(prescriptionDetailDto.getPrescriptionDto()) ?
            PrescriptionTransform.preparePrescription(Prescription.builder(), prescriptionDetailDto.getPrescriptionDto()) : null)
        .prescriptionId(prescriptionDetailDto.getPrescriptionId())
        .admissionId(prescriptionDetailDto.getAdmissionId())
        .headId(prescriptionDetailDto.getHeadId())
        .prescriptionData(prescriptionDetailDto.getPrescriptionData())
        .finding(prescriptionDetailDto.getFinding())
        .quantity(prescriptionDetailDto.getQuantity())
        .billingIndicator(prescriptionDetailDto.getBillingIndicator())
        .dentalTreatmentStep(prescriptionDetailDto.getDentalTreatmentStep())
        .reportDeliveryStatus(prescriptionDetailDto.getReportDeliveryStatus())
        .otNoteType(prescriptionDetailDto.getOtNoteType())
        .otRequestId(prescriptionDetailDto.getOtRequestId())
        .updatePrescriptionData(prescriptionDetailDto.getUpdatePrescriptionData())
        .build();
  }

  public static void preparePrescriptionDetail(PrescriptionDetail prescriptionDetail, PrescriptionDetailDto prescriptionDetailDto) {
    prescriptionDetail.setPrescriptionId(prescriptionDetailDto.getPrescriptionId());
    prescriptionDetail.setAdmissionId(prescriptionDetailDto.getAdmissionId());
    prescriptionDetail.setHeadId(prescriptionDetailDto.getHeadId());
    prescriptionDetail.setPrescriptionData(prescriptionDetailDto.getPrescriptionData());
    prescriptionDetail.setFinding(prescriptionDetailDto.getFinding());
    prescriptionDetail.setQuantity(prescriptionDetailDto.getQuantity());
    prescriptionDetail.setBillingIndicator(prescriptionDetailDto.getBillingIndicator());
    prescriptionDetail.setDentalTreatmentStep(prescriptionDetailDto.getDentalTreatmentStep());
    prescriptionDetail.setReportDeliveryStatus(prescriptionDetailDto.getReportDeliveryStatus());
    prescriptionDetail.setOtNoteType(prescriptionDetailDto.getOtNoteType());
    prescriptionDetail.setOtRequestId(prescriptionDetailDto.getOtRequestId());
    prescriptionDetail.setUpdatePrescriptionData(prescriptionDetailDto.getUpdatePrescriptionData());
  }
}
