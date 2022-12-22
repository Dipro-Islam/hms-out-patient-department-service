package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionTherapy;

import java.util.List;
import java.util.stream.Collectors;


public class PrescriptionTherapyTransform {

  public static PrescriptionTherapyDto toPrescriptionTherapyDto( PrescriptionTherapy prescriptionTherapy) {

    PrescriptionTherapyDto prescriptionTherapyDto = PrescriptionTherapyDto.builder()
      .id(prescriptionTherapy.getId())
      .prescriptionId(prescriptionTherapy.getPrescriptionId())
      .prescriptionNcId(prescriptionTherapy.getPrescriptionNcId())
      .enabled(prescriptionTherapy.getEnabled())
      .build();

    return prescriptionTherapyDto;
  }

  public static PrescriptionTherapy toPrescriptionTherapy(Prescription prescription, PrescriptionTherapyDto prescriptionTherapyDto) {

    PrescriptionTherapy prescriptionTherapy = PrescriptionTherapy.builder()
      .id(prescriptionTherapyDto.getId())
      .prescription(prescription)
      .prescriptionId(prescription.getId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .build();
    prescriptionTherapy.setEnabled(prescriptionTherapyDto.getEnabled());

    return prescriptionTherapy;
  }

}
