package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.opd.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;

public class PrescriptionTransform {
  public static PrescriptionDto mapPrescriptionDto(Prescription prescription) {
    return PrescriptionDto.builder()
        .id(prescription.getId())
        .appointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            prepareAppointmentDto(prescription.getAppointment()) : null)
        .appointmentId(prescription.getAppointmentId())
      .appointmentNcId(prescription.getAppointmentNcId())
        .prescriptionNcId(prescription.getPrescriptionNcId())

        .prescriptionDate(prescription.getPrescriptionDate())
        .prescribedById(prescription.getPrescribedById())
        .prescribedByName(prescription.getPrescribedByName())
        .patientId(prescription.getPatientId())
        .patientRegId(prescription.getPatientRegId())
        .patientName(prescription.getPatientName())
        .dob(prescription.getDob())
        .genderName(prescription.getGenderName())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
        .roomId(prescription.getRoomId())
        .roomName(prescription.getRoomName())

        //.continueIndicator(prescription.getContinueIndicator())
        //.prescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            //mapPrescriptionDto(prescription.getPrescriptionContinue()) : null)
        //.prescriptionContinueId(prescription.getPrescriptionContinueId())
        //.referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        //.referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            //mapPrescriptionDto(prescription.getReferredPrescription()) : null)
        //.referredPrescriptionId(prescription.getReferredPrescriptionId())

        .referredDoctorId(prescription.getReferredDoctorId())
        .referredDoctorName(prescription.getReferredDoctorName())
        .referredDepartmentId(prescription.getReferredDepartmentId())
        .referredDepartmentName(prescription.getReferredDepartmentName())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())

        .disposalId(prescription.getDisposalId())
        .disposalName(prescription.getDisposalName())
        .disposalDuration(prescription.getDisposalDuration())
        .disposalDurationUnitId(prescription.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescription.getDisposalDurationUnitName())
        .followupDate(prescription.getFollowupDate())
        .followupDuration(prescription.getFollowupDuration())
        .followupDurationUnitId(prescription.getFollowupDurationUnitId())
        .followupDurationUnitName(prescription.getFollowupDurationUnitName())

        .familyHistory(prescription.getFamilyHistory())
        .drugHistory(prescription.getDrugHistory())
        .personalHistory(prescription.getPersonalHistory())
        .travelHistory(prescription.getTravelHistory())
        .note(prescription.getNote())

        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .createdDate(prescription.getCreatedDate())
        .lastModifiedDate(prescription.getLastModifiedDate())
        .build();
  }

  public static Prescription mapPrescription(PrescriptionDto prescriptionDto) {
    return Prescription.builder()
        .id(prescriptionDto.getId())
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .appointment(new Appointment(prescriptionDto.getAppointmentDto().getId()))
        .appointmentNcId(prescriptionDto.getAppointmentNcId())
        .prescriptionDate(prescriptionDto.getPrescriptionDate())
        .prescribedById(prescriptionDto.getPrescribedById())
        .prescribedByName(prescriptionDto.getPrescribedByName())
        .patientId(prescriptionDto.getPatientId())
        .patientRegId(prescriptionDto.getPatientRegId())
        .patientName(prescriptionDto.getPatientName())
        .dob(prescriptionDto.getDob())
        .genderName(prescriptionDto.getGenderName())
        .departmentId(prescriptionDto.getDepartmentId())
        .departmentName(prescriptionDto.getDepartmentName())
        .roomId(prescriptionDto.getRoomId())
        .roomName(prescriptionDto.getRoomName())
        .continueIndicator(prescriptionDto.getContinueIndicator())
        .prescriptionContinue(prescriptionDto.getPrescriptionContinueDto() != null ? new Prescription(prescriptionDto.getPrescriptionContinueDto().getId()) : null)
        .referredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator())
        .referredPrescription(prescriptionDto.getReferredPrescriptionDto() != null ? new Prescription(prescriptionDto.getReferredPrescriptionDto().getId()) : null)

        .referredDoctorId(prescriptionDto.getReferredDoctorId())
        .referredDoctorName(prescriptionDto.getReferredDoctorName())
        .referredDepartmentId(prescriptionDto.getReferredDepartmentId())
        .referredDepartmentName(prescriptionDto.getReferredDepartmentName())
        .referredHospitalId(prescriptionDto.getReferredHospitalId())
        .referredHospitalName(prescriptionDto.getReferredHospitalName())

        .disposalId(prescriptionDto.getDisposalId())
        .disposalName(prescriptionDto.getDisposalName())
        .disposalDuration(prescriptionDto.getDisposalDuration())
        .disposalDurationUnitId(prescriptionDto.getDisposalDurationUnitId())
        .disposalDurationUnitName(prescriptionDto.getDisposalDurationUnitName())
        .followupDate(prescriptionDto.getFollowupDate())
        .followupDuration(prescriptionDto.getFollowupDuration())
        .followupDurationUnitId(prescriptionDto.getFollowupDurationUnitId())
        .followupDurationUnitName(prescriptionDto.getFollowupDurationUnitName())

        .familyHistory(prescriptionDto.getFamilyHistory())
        .drugHistory(prescriptionDto.getDrugHistory())
        .personalHistory(prescriptionDto.getPersonalHistory())
        .travelHistory(prescriptionDto.getTravelHistory())
        .note(prescriptionDto.getNote())

        .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())
        .build();
  }

  public static void mapPrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescription.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
    prescription.setAppointmentId(prescriptionDto.getAppointmentId());
    prescription.setAppointmentNcId(prescriptionDto.getAppointmentNcId());
    prescription.setPrescriptionDate(prescriptionDto.getPrescriptionDate());
    prescription.setPrescribedById(prescriptionDto.getPrescribedById());
    prescription.setPrescribedByName(prescriptionDto.getPrescribedByName());
    prescription.setPatientId(prescriptionDto.getPatientId());
    prescription.setPatientRegId(prescriptionDto.getPatientRegId());
    prescription.setPatientName(prescriptionDto.getPatientName());
    prescription.setDepartmentId(prescriptionDto.getDepartmentId());
    prescription.setDepartmentName(prescriptionDto.getDepartmentName());
    prescription.setRoomId(prescriptionDto.getRoomId());
    prescription.setRoomName(prescriptionDto.getRoomName());
    prescription.setContinueIndicator(prescriptionDto.getContinueIndicator());
    prescription.setPrescriptionContinueId(prescriptionDto.getPrescriptionContinueId());
    prescription.setReferredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator());
    prescription.setReferredPrescriptionId(prescriptionDto.getReferredPrescriptionId());
    prescription.setReferredDoctorId(prescriptionDto.getReferredDoctorId());
    prescription.setReferredDoctorName(prescriptionDto.getReferredDoctorName());
    prescription.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
    prescription.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
    prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
    prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
    prescription.setPrescriptionStatus(prescriptionDto.getPrescriptionStatus());
    prescription.setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate());
    prescription.setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription());
    prescription.setDisposalId(prescriptionDto.getDisposalId());
    prescription.setDisposalName(prescriptionDto.getDisposalName());
    prescription.setDisposalDuration(prescriptionDto.getDisposalDuration());
    prescription.setDisposalDurationUnitId(prescriptionDto.getDisposalDurationUnitId());
    prescription.setDisposalDurationUnitName(prescriptionDto.getDisposalDurationUnitName());
    prescription.setFollowupDate(prescriptionDto.getFollowupDate());
    prescription.setFollowupDuration(prescriptionDto.getFollowupDuration());
    prescription.setFollowupDurationUnitId(prescriptionDto.getFollowupDurationUnitId());
    prescription.setFollowupDurationUnitName(prescriptionDto.getFollowupDurationUnitName());
    prescription.setFamilyHistory(prescriptionDto.getFamilyHistory());
    prescription.setDrugHistory(prescriptionDto.getDrugHistory());
    prescription.setPersonalHistory(prescriptionDto.getPersonalHistory());
    prescription.setTravelHistory(prescriptionDto.getTravelHistory());
    prescription.setNote(prescriptionDto.getNote());
  }
}
