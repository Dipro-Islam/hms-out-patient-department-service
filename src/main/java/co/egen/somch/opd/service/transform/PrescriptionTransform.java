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
        .prescribedById(prescription.getPrescribedById())
        .prescribedByName(prescription.getPrescribedByName())
        .patientId(prescription.getPatientId())
        .patientName(prescription.getPatientName())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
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
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .followupDate(prescription.getFollowupDate())
        .followupDurationUnitName(prescription.getFollowupDurationUnitName())
        .disposalDuration(prescription.getDisposalDuration())
        .disposalDurationUnitName(prescription.getDisposalDurationUnitName())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())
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
        .doctorId(prescription.getPrescribedById())
        .doctorName(prescription.getPrescribedByName())
        .patientId(prescription.getPatientId())
        .patientName(prescription.getPatientName())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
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
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .followupDate(prescription.getFollowupDate())
        .followupMeasurementUnit(prescription.getFollowupDurationUnitName())
        .disposalDuration(prescription.getDisposalDuration())
        .disposalMeasurementUnit(prescription.getDisposalDurationUnitName())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())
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
        .prescribedById(prescriptionDto.getPrescribedById())
        .prescribedByName(prescriptionDto.getPrescribedByName())
        .patientId(prescriptionDto.getPatientId())
        .patientName(prescriptionDto.getPatientName())
        .departmentId(prescriptionDto.getDepartmentId())
        .departmentName(prescriptionDto.getDepartmentName())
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
        .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())
        .followupDate(prescriptionDto.getFollowupDate())
        .followupDurationUnitName(prescriptionDto.getFollowupDurationUnitName())
        .disposalDuration(prescriptionDto.getDisposalDuration())
        .disposalDurationUnitName(prescriptionDto.getDisposalDurationUnitName())
        .referredHospitalId(prescriptionDto.getReferredHospitalId())
        .referredHospitalName(prescriptionDto.getReferredHospitalName())
        .build();
  }

  public static void preparePrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
    prescription.setPrescriptionNcId(prescriptionDto.getPrescriptionNcId());
    prescription.setAppointmentId(prescriptionDto.getAppointmentNcId());
    prescription.setPrescriptionDate(prescriptionDto.getPrescriptionDate());
    prescription.setPrescribedById(prescriptionDto.getPrescribedById());
    prescription.setPrescribedByName(prescriptionDto.getPrescribedByName());
    prescription.setPatientId(prescriptionDto.getPatientId());
    prescription.setPatientName(prescriptionDto.getPatientName());
    prescription.setDepartmentId(prescriptionDto.getDepartmentId());
    prescription.setDepartmentName(prescriptionDto.getDepartmentName());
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
    prescription.setPrescriptionStatus(prescriptionDto.getPrescriptionStatus());
    prescription.setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate());
    prescription.setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription());
    prescription.setFollowupDate(prescriptionDto.getFollowupDate());
    prescription.setFollowupDurationUnitName(prescriptionDto.getFollowupDurationUnitName());
    prescription.setDisposalDuration(prescriptionDto.getDisposalDuration());
    prescription.setDisposalDurationUnitName(prescriptionDto.getDisposalDurationUnitName());
    prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
    prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
  }
}
