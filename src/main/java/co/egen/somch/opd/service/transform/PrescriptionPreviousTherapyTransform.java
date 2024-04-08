package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionPreviousTherapyDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionPreviousTherapy;
import co.egen.somch.opd.entity.PrescriptionTherapy;
import org.springframework.beans.BeanUtils;


public class PrescriptionPreviousTherapyTransform {

  public static PrescriptionPreviousTherapyDto toPrescriptionPreviousTherapyDto(PrescriptionPreviousTherapy prescriptionPreviousTherapy) {

    var prescriptionPreviousTherapyDto = new PrescriptionPreviousTherapyDto();
    BeanUtils.copyProperties(prescriptionPreviousTherapy,prescriptionPreviousTherapyDto);
    prescriptionPreviousTherapyDto.setEnabled(prescriptionPreviousTherapy.getEnabled());
    return prescriptionPreviousTherapyDto;
  }

  public static PrescriptionPreviousTherapy toPrescriptionPreviousTherapy(Prescription prescription, PrescriptionTherapyDto prescriptionTherapyDto) {

    var prescriptionPreviousTherapy = new PrescriptionPreviousTherapy();
    BeanUtils.copyProperties(prescriptionTherapyDto,prescriptionPreviousTherapy);
    prescriptionPreviousTherapy.setId(prescriptionTherapyDto.getId());
    prescriptionPreviousTherapy.setPrescription(new Prescription(prescription.getId()));
    prescriptionPreviousTherapy.setPrescriptionNcId(prescription.getPrescriptionNcId());
    prescriptionPreviousTherapy.setEnabled(prescriptionTherapyDto.getEnabled());
    prescriptionPreviousTherapy.setPatientId(prescription.getPatientId());
    prescriptionPreviousTherapy.setPatientRegId(prescription.getPatientRegId());
    prescriptionPreviousTherapy.setAdmissionId(prescription.getAdmissionId());
    prescriptionPreviousTherapy.setAdmissionNcId(prescription.getAdmissionNcId());

    return prescriptionPreviousTherapy;
  }

}
