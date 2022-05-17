package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDetailDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDetail;

import java.util.Objects;

public class PrescriptionDetailTransform {
  public static PrescriptionDetailDto preparePrescriptionDetailDto(PrescriptionDetail prescriptionDetail, PrescriptionDetailDto prescriptionDetailDto) {
    return prescriptionDetailDto
        .setId(prescriptionDetail.getId())
        .setPrescriptionDto(Objects.nonNull(prescriptionDetail.getPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescriptionDetail.getPrescription(), new PrescriptionDto()) : null)
        .setPrescriptionId(prescriptionDetail.getPrescriptionId())
        .setAdmissionId(prescriptionDetail.getAdmissionId())
        .setHeadId(prescriptionDetail.getHeadId())
        .setPrescriptionData(prescriptionDetail.getPrescriptionData())
        .setFinding(prescriptionDetail.getFinding())
        .setQuantity(prescriptionDetail.getQuantity())
        .setBillingIndicator(prescriptionDetail.getBillingIndicator())
        .setDentalTreatmentStep(prescriptionDetail.getDentalTreatmentStep())
        .setReportDeliveryStatus(prescriptionDetail.getReportDeliveryStatus())
        .setOtNoteType(prescriptionDetail.getOtNoteType())
        .setOtRequestId(prescriptionDetail.getOtRequestId())
        .setUpdatePrescriptionData(prescriptionDetail.getUpdatePrescriptionData());
  }

  public static PrescriptionDetail preparePrescriptionDetail(PrescriptionDetail prescriptionDetail, PrescriptionDetailDto prescriptionDetailDto) {
    return prescriptionDetail
        .setId(prescriptionDetailDto.getId())
        .setPrescription(Objects.nonNull(prescriptionDetailDto.getPrescriptionDto()) ?
            PrescriptionTransform.preparePrescription(new Prescription(), prescriptionDetailDto.getPrescriptionDto()) : null)
        .setPrescriptionId(prescriptionDetailDto.getPrescriptionId())
        .setAdmissionId(prescriptionDetailDto.getAdmissionId())
        .setHeadId(prescriptionDetailDto.getHeadId())
        .setPrescriptionData(prescriptionDetailDto.getPrescriptionData())
        .setFinding(prescriptionDetailDto.getFinding())
        .setQuantity(prescriptionDetailDto.getQuantity())
        .setBillingIndicator(prescriptionDetailDto.getBillingIndicator())
        .setDentalTreatmentStep(prescriptionDetailDto.getDentalTreatmentStep())
        .setReportDeliveryStatus(prescriptionDetailDto.getReportDeliveryStatus())
        .setOtNoteType(prescriptionDetailDto.getOtNoteType())
        .setOtRequestId(prescriptionDetailDto.getOtRequestId())
        .setUpdatePrescriptionData(prescriptionDetailDto.getUpdatePrescriptionData());
  }
}
