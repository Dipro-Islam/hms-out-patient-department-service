package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;

public class PrescriptionTransform {
  public static PrescriptionDto preparePrescriptionDto(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto
        .setId(prescription.getId());
  }
}
