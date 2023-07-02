package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;
import co.egen.somch.opd.entity.PrescriptionTherapy;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;


public class PrescriptionTherapyTransform {

  public static PrescriptionTherapyDto toPrescriptionTherapyDto( PrescriptionTherapy prescriptionTherapy) {

    var prescriptionTherapyDto = new PrescriptionTherapyDto();
    BeanUtils.copyProperties(prescriptionTherapy,prescriptionTherapyDto);
    prescriptionTherapyDto.setEnabled(prescriptionTherapy.getEnabled());
    return prescriptionTherapyDto;
  }

  public static PrescriptionTherapy toPrescriptionTherapy(Prescription prescription, PrescriptionTherapyDto prescriptionTherapyDto) {

    var prescriptionTherapy = new PrescriptionTherapy();
    BeanUtils.copyProperties(prescriptionTherapyDto,prescriptionTherapy);
    prescriptionTherapy.setId(prescriptionTherapyDto.getId());
    prescriptionTherapy.setPrescription(new Prescription(prescription.getId()));
    prescriptionTherapy.setPrescriptionNcId(prescription.getPrescriptionNcId());
    prescriptionTherapy.setEnabled(prescriptionTherapyDto.getEnabled());
    prescriptionTherapy.setPatientId(prescription.getPatientId());
    prescriptionTherapy.setPatientRegId(prescription.getPatientRegId());
    prescriptionTherapy.setAdmissionId(prescription.getAdmissionId());
    prescriptionTherapy.setAdmissionNcId(prescription.getAdmissionNcId());

    return prescriptionTherapy;
  }

}
