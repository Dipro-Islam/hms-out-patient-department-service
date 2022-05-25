package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.PrescriptionResponse;
import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;

import java.util.Objects;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;

public class PrescriptionTransform {
  public static PrescriptionDto preparePrescriptionDto(Prescription prescription, PrescriptionDto.PrescriptionDtoBuilder builderDto) {
    return builderDto
        .id(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .appointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            prepareAppointmentDto(prescription.getAppointment(), AppointmentDto.builder()) : null)
        .appointmentNcId(prescription.getAppointmentId())
        .prescriptionDate(prescription.getPrescriptionDate())
        .doctorId(prescription.getDoctorId())
        .doctorName(prescription.getDoctorName())
        .patientId(prescription.getPatientId())
        .patientName(prescription.getPatientName())
        .dob(prescription.getDob())
        .gender(prescription.getGender())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
        .ipdIndicator(prescription.getIpdIndicator())
        .roomId(prescription.getRoomId())
        .roomName(prescription.getRoomName())
        .continueIndicator(prescription.getContinueIndicator())
        .prescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            PrescriptionTransform.preparePrescriptionDto(prescription.getPrescriptionContinue(), PrescriptionDto.builder()) : null)
        .prescriptionContinueId(prescription.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescription.getReferredPrescription(), PrescriptionDto.builder()) : null)
        .referredPrescriptionId(prescription.getReferredPrescriptionId())
        .note(prescription.getNote())
        .disposal(prescription.getDisposal())
        .referredDoctorId(prescription.getReferredDoctorId())
        .referredDoctorName(prescription.getReferredDoctorName())
        .referredDepartmentId(prescription.getReferredDepartmentId())
        .referredDepartmentName(prescription.getReferredDepartmentName())
        .diagnosis(prescription.getDiagnosis())
        .chiefComplaints(prescription.getChiefComplaints())
        .medication(prescription.getMedication())
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .followupDate(prescription.getFollowupDate())
        .followupMeasurementUnit(prescription.getFollowupMeasurementUnit())
        .disposalDuration(prescription.getDisposalDuration())
        .disposalMeasurementUnit(prescription.getDisposalMeasurementUnit())
        .smsSendIndicator(prescription.getSmsSendIndicator())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())
        .careOf(prescription.getCareOf())
        .build();
  }

  public static PrescriptionResponse preparePrescriptionResponse(Prescription prescription, PrescriptionResponse.PrescriptionResponseBuilder builderResponse) {
    return builderResponse
        .id(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .appointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            prepareAppointmentDto(prescription.getAppointment(), AppointmentDto.builder()) : null)
        .appointmentId(prescription.getAppointmentId())
        .prescriptionDate(prescription.getPrescriptionDate())
        .doctorId(prescription.getDoctorId())
        .doctorName(prescription.getDoctorName())
        .patientId(prescription.getPatientId())
        .patientName(prescription.getPatientName())
        .dob(prescription.getDob())
        .gender(prescription.getGender())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
        .ipdIndicator(prescription.getIpdIndicator())
        .roomId(prescription.getRoomId())
        .roomName(prescription.getRoomName())
        .continueIndicator(prescription.getContinueIndicator())
        .prescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            PrescriptionTransform.preparePrescriptionResponse(prescription.getPrescriptionContinue(), PrescriptionResponse.builder()) : null)
        .prescriptionContinueId(prescription.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            PrescriptionTransform.preparePrescriptionResponse(prescription.getReferredPrescription(), PrescriptionResponse.builder()) : null)
        .referredPrescriptionId(prescription.getReferredPrescriptionId())
        .note(prescription.getNote())
        .disposal(prescription.getDisposal())
        .referredDoctorId(prescription.getReferredDoctorId())
        .referredDoctorName(prescription.getReferredDoctorName())
        .referredDepartmentId(prescription.getReferredDepartmentId())
        .referredDepartmentName(prescription.getReferredDepartmentName())
        .diagnosis(prescription.getDiagnosis())
        .chiefComplaints(prescription.getChiefComplaints())
        .medication(prescription.getMedication())
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .followupDate(prescription.getFollowupDate())
        .followupMeasurementUnit(prescription.getFollowupMeasurementUnit())
        .disposalDuration(prescription.getDisposalDuration())
        .disposalMeasurementUnit(prescription.getDisposalMeasurementUnit())
        .smsSendIndicator(prescription.getSmsSendIndicator())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())
        .careOf(prescription.getCareOf())
        .createdDate(prescription.getCreatedDate())
        .lastModifiedDate(prescription.getLastModifiedDate())
        .build();
  }

  public static Prescription preparePrescription(Prescription.PrescriptionBuilder builder, PrescriptionDto prescriptionDto) {
    return builder
        .id(prescriptionDto.getId())
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .appointment(Objects.nonNull(prescriptionDto.getAppointmentDto()) ?
            AppointmentTransform.prepareAppointment(Appointment.builder(), prescriptionDto.getAppointmentDto()) : null)
        .appointmentId(prescriptionDto.getAppointmentNcId())
        .prescriptionDate(prescriptionDto.getPrescriptionDate())
        .doctorId(prescriptionDto.getDoctorId())
        .doctorName(prescriptionDto.getDoctorName())
        .patientId(prescriptionDto.getPatientId())
        .patientName(prescriptionDto.getPatientName())
        .dob(prescriptionDto.getDob())
        .gender(prescriptionDto.getGender())
        .departmentId(prescriptionDto.getDepartmentId())
        .departmentName(prescriptionDto.getDepartmentName())
        .ipdIndicator(prescriptionDto.getIpdIndicator())
        .roomId(prescriptionDto.getRoomId())
        .roomName(prescriptionDto.getRoomName())
        .continueIndicator(prescriptionDto.getContinueIndicator())
        .prescriptionContinue(Objects.nonNull(prescriptionDto.getPrescriptionContinueDto()) ?
            PrescriptionTransform.preparePrescription(Prescription.builder(), prescriptionDto.getPrescriptionContinueDto()) : null)
        .prescriptionContinueId(prescriptionDto.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator())
        .referredPrescription(Objects.nonNull(prescriptionDto.getReferredPrescriptionDto()) ?
            PrescriptionTransform.preparePrescription(Prescription.builder(), prescriptionDto.getReferredPrescriptionDto()) : null)
        .referredPrescriptionId(prescriptionDto.getReferredPrescriptionId())
        .note(prescriptionDto.getNote())
        .disposal(prescriptionDto.getDisposal())
        .referredDoctorId(prescriptionDto.getReferredDoctorId())
        .referredDoctorName(prescriptionDto.getReferredDoctorName())
        .referredDepartmentId(prescriptionDto.getReferredDepartmentId())
        .referredDepartmentName(prescriptionDto.getReferredDepartmentName())
        .diagnosis(prescriptionDto.getDiagnosis())
        .chiefComplaints(prescriptionDto.getChiefComplaints())
        .medication(prescriptionDto.getMedication())
        .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())
        .followupDate(prescriptionDto.getFollowupDate())
        .followupMeasurementUnit(prescriptionDto.getFollowupMeasurementUnit())
        .disposalDuration(prescriptionDto.getDisposalDuration())
        .disposalMeasurementUnit(prescriptionDto.getDisposalMeasurementUnit())
        .smsSendIndicator(prescriptionDto.getSmsSendIndicator())
        .referredHospitalId(prescriptionDto.getReferredHospitalId())
        .referredHospitalName(prescriptionDto.getReferredHospitalName())
        .careOf(prescriptionDto.getCareOf())
        .build();
  }

  public static void preparePrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescription.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
    prescription.setAppointmentId(prescriptionDto.getAppointmentNcId());
    prescription.setPrescriptionDate(prescriptionDto.getPrescriptionDate());
    prescription.setDoctorId(prescriptionDto.getDoctorId());
    prescription.setDoctorName(prescriptionDto.getDoctorName());
    prescription.setPatientId(prescriptionDto.getPatientId());
    prescription.setPatientName(prescriptionDto.getPatientName());
    prescription.setDob(prescriptionDto.getDob());
    prescription.setGender(prescriptionDto.getGender());
    prescription.setDepartmentId(prescriptionDto.getDepartmentId());
    prescription.setDepartmentName(prescriptionDto.getDepartmentName());
    prescription.setIpdIndicator(prescriptionDto.getIpdIndicator());
    prescription.setRoomId(prescriptionDto.getRoomId());
    prescription.setRoomName(prescriptionDto.getRoomName());
    prescription.setContinueIndicator(prescriptionDto.getContinueIndicator());
    prescription.setPrescriptionContinueId(prescriptionDto.getPrescriptionContinueId());
    prescription.setReferredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator());
    prescription.setReferredPrescriptionId(prescriptionDto.getReferredPrescriptionId());
    prescription.setNote(prescriptionDto.getNote());
    prescription.setDisposal(prescriptionDto.getDisposal());
    prescription.setReferredDoctorId(prescriptionDto.getReferredDoctorId());
    prescription.setReferredDoctorName(prescriptionDto.getReferredDoctorName());
    prescription.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
    prescription.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
    prescription.setDiagnosis(prescriptionDto.getDiagnosis());
    prescription.setChiefComplaints(prescriptionDto.getChiefComplaints());
    prescription.setMedication(prescriptionDto.getMedication());
    prescription.setPrescriptionStatus(prescriptionDto.getPrescriptionStatus());
    prescription.setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate());
    prescription.setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription());
    prescription.setFollowupDate(prescriptionDto.getFollowupDate());
    prescription.setFollowupMeasurementUnit(prescriptionDto.getFollowupMeasurementUnit());
    prescription.setDisposalDuration(prescriptionDto.getDisposalDuration());
    prescription.setDisposalMeasurementUnit(prescriptionDto.getDisposalMeasurementUnit());
    prescription.setSmsSendIndicator(prescriptionDto.getSmsSendIndicator());
    prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
    prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
    prescription.setCareOf(prescriptionDto.getCareOf());
  }
}
