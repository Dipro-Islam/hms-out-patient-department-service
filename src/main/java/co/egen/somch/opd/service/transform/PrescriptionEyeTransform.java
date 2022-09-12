package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.opd.entity.PrescriptionEye;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

public class PrescriptionEyeTransform {
  public static PrescriptionEyeDto mapPrescriptionEyeDto(PrescriptionEye prescriptionEye) {
    return PrescriptionEyeDto.builder()
        .id(prescriptionEye.getId())
        .prescriptionNcId(prescriptionEye.getPrescriptionNcId())
        .prescriptionDto(Objects.nonNull(prescriptionEye.getPrescription()) ?
            mapPrescriptionDto(prescriptionEye.getPrescription()) : null)
        .prescriptionId(prescriptionEye.getPrescriptionId())
        .admissionId(prescriptionEye.getAdmissionId())

        .createdDate(prescriptionEye.getCreatedDate())
        .lastModifiedDate(prescriptionEye.getLastModifiedDate())
        .build();
  }

  public static PrescriptionEye mapPrescriptionEye(PrescriptionEyeDto prescriptionEyeDto) {
    return PrescriptionEye.builder()
        .id(prescriptionEyeDto.getId())
        .prescriptionNcId(prescriptionEyeDto.getPrescriptionNcId())
        .prescriptionId(prescriptionEyeDto.getPrescriptionId())
        .admissionId(prescriptionEyeDto.getAdmissionId())

        .build();
  }

  public static void mapPrescriptionEye(PrescriptionEye prescriptionEye, PrescriptionEyeDto prescriptionEyeDto) {
    prescriptionEye.setPrescriptionNcId(prescriptionEyeDto.getPrescriptionNcId());
    prescriptionEye.setPrescriptionId(prescriptionEyeDto.getPrescriptionId());
    prescriptionEye.setAdmissionId(prescriptionEyeDto.getAdmissionId());

  }
}
