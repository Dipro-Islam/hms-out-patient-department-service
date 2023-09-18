package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.IpdReferredInfoDto;
import co.egen.somch.opd.entity.Prescription;

public class IpdReferredInfoTransform {

  public static IpdReferredInfoDto toIpdReferredInfoDto(Prescription prescriptionFromDB) {
    return IpdReferredInfoDto.builder()
      .prescriptionId(prescriptionFromDB.getId())
      .prescriptionNcId(prescriptionFromDB.getPrescriptionNcId())
      .prescriptionDate(prescriptionFromDB.getPrescriptionDate())
      .prescribedById(prescriptionFromDB.getPrescribedById())
      .prescribedByName(prescriptionFromDB.getPrescribedByName())
      .patientId(prescriptionFromDB.getPatientId())
      .patientRegId(prescriptionFromDB.getPatientRegId())
      .patientName(prescriptionFromDB.getPatientName())
      .admissionId(prescriptionFromDB.getAdmissionId())
      .admissionNcId(prescriptionFromDB.getAdmissionNcId())
      .dob(prescriptionFromDB.getDob())
      .genderId(prescriptionFromDB.getGenderId())
      .genderName(prescriptionFromDB.getGenderName())
      .departmentId(prescriptionFromDB.getDepartmentId())
      .departmentName(prescriptionFromDB.getDepartmentName())
      .referredDoctorId(prescriptionFromDB.getReferredDoctorId())
      .referredDoctorName(prescriptionFromDB.getReferredDoctorName())
      .referredDepartmentId(prescriptionFromDB.getReferredDepartmentId())
      .referredDepartmentName(prescriptionFromDB.getReferredDepartmentName())
      .referredHospitalId(prescriptionFromDB.getReferredHospitalId())
      .referredHospitalName(prescriptionFromDB.getReferredHospitalName())
      .build();
  }



}
