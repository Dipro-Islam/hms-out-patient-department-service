package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.IpdReferredInfoDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;

public class IpdReferredInfoTransform {

  public static IpdReferredInfoDto toIpdReferredInfoDto(PrescriptionDto prescriptionDto) {
    return IpdReferredInfoDto.builder()
      .prescriptionId(prescriptionDto.getId())
      .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
      .prescriptionDate(prescriptionDto.getPrescriptionDate())
      .prescribedById(prescriptionDto.getPrescribedById())
      .prescribedByName(prescriptionDto.getPrescribedByName())
      .patientId(prescriptionDto.getPatientId())
      .patientRegId(prescriptionDto.getPatientRegId())
      .patientName(prescriptionDto.getPatientName())
      .admissionId(prescriptionDto.getAdmissionId())
      .admissionNcId(prescriptionDto.getAdmissionNcId())
      .dob(prescriptionDto.getDob())
      .genderId(prescriptionDto.getGenderId())
      .genderName(prescriptionDto.getGenderName())
      .departmentId(prescriptionDto.getDepartmentId())
      .departmentName(prescriptionDto.getDepartmentName())
      .referredToDoctorId(prescriptionDto.getReferredDoctorId())
      .referredToDoctorName(prescriptionDto.getReferredDoctorName())
      .referredDepartmentId(prescriptionDto.getReferredDepartmentId())
      .referredDepartmentName(prescriptionDto.getReferredDepartmentName())
      .referredHospitalId(prescriptionDto.getReferredHospitalId())
      .referredHospitalName(prescriptionDto.getReferredHospitalName())
      .build();
  }



}
