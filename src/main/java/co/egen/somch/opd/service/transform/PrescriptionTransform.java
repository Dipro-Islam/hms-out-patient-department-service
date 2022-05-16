package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.response_dto.PrescriptionResponse;
import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;

import java.util.Objects;

public class PrescriptionTransform {
  public static PrescriptionDto preparePrescriptionDto(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto
        .setId(prescription.getId())
        .setAppointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            AppointmentTransform.prepareAppointmentDto(prescription.getAppointment(), new AppointmentDto()) : null)
        .setAppointmentId(prescription.getAppointmentId())
        .setPrescriptionDate(prescription.getPrescriptionDate())
        .setDoctorId(prescription.getDoctorId())
        .setDoctorName(prescription.getDoctorName())
        .setPatientId(prescription.getPatientId())
        .setPatientName(prescription.getPatientName())
        .setDob(prescription.getDob())
        .setGender(prescription.getGender())
        .setDepartmentId(prescription.getDepartmentId())
        .setDepartmentName(prescription.getDepartmentName())
        .setIpdIndicator(prescription.getIpdIndicator())
        .setRoomId(prescription.getRoomId())
        .setRoomName(prescription.getRoomName())
        .setAdmissionId(prescription.getAdmissionId())
        .setBedId(prescription.getBedId())
        .setBedName(prescription.getBedName())
        .setWardId(prescription.getWardId())
        .setWardName(prescription.getWardName())
        .setContinueIndicator(prescription.getContinueIndicator())
        .setPrescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            PrescriptionTransform.preparePrescriptionDto(prescription.getPrescriptionContinue(), new PrescriptionDto()) : null)
        .setPrescriptionContinueId(prescription.getPrescriptionContinueId())
        .setReferredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .setReferredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescription.getReferredPrescription(), new PrescriptionDto()) : null)
        .setReferredPrescriptionId(prescription.getReferredPrescriptionId())
        .setNote(prescription.getNote())
        .setDisposal(prescription.getDisposal())
        .setReferredDoctorId(prescription.getReferredDoctorId())
        .setReferredDoctorName(prescription.getReferredDoctorName())
        .setReferredDepartmentId(prescription.getReferredDepartmentId())
        .setReferredDepartmentName(prescription.getReferredDepartmentName())
        .setDiagnosis(prescription.getDiagnosis())
        .setChiefComplaints(prescription.getChiefComplaints())
        .setMedication(prescription.getMedication())
        .setPrescriptionStatus(prescription.getPrescriptionStatus())
        .setManualPrescriptionDate(prescription.getManualPrescriptionDate())
        .setPlaceOfPrescription(prescription.getPlaceOfPrescription())
        .setFollowupDate(prescription.getFollowupDate())
        .setFollowupDays(prescription.getFollowupDays())
        .setFollowupMeasurementUnit(prescription.getFollowupMeasurementUnit())
        .setDisposalDuration(prescription.getDisposalDuration())
        .setDisposalMeasurementUnit(prescription.getDisposalMeasurementUnit())
        .setSmsSendIndicator(prescription.getSmsSendIndicator())
        .setReferredHospitalId(prescription.getReferredHospitalId())
        .setReferredHospitalName(prescription.getReferredHospitalName())
        .setCareOf(prescription.getCareOf());
  }

  public static PrescriptionResponse preparePrescriptionResponse(Prescription prescription, PrescriptionResponse prescriptionResponse) {
    return prescriptionResponse
        .setId(prescription.getId())
        .setAppointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            AppointmentTransform.prepareAppointmentDto(prescription.getAppointment(), new AppointmentDto()) : null)
        .setAppointmentId(prescription.getAppointmentId())
        .setPrescriptionDate(prescription.getPrescriptionDate())
        .setDoctorId(prescription.getDoctorId())
        .setDoctorName(prescription.getDoctorName())
        .setPatientId(prescription.getPatientId())
        .setPatientName(prescription.getPatientName())
        .setDob(prescription.getDob())
        .setGender(prescription.getGender())
        .setDepartmentId(prescription.getDepartmentId())
        .setDepartmentName(prescription.getDepartmentName())
        .setIpdIndicator(prescription.getIpdIndicator())
        .setRoomId(prescription.getRoomId())
        .setRoomName(prescription.getRoomName())
        .setAdmissionId(prescription.getAdmissionId())
        .setBedId(prescription.getBedId())
        .setBedName(prescription.getBedName())
        .setWardId(prescription.getWardId())
        .setWardName(prescription.getWardName())
        .setContinueIndicator(prescription.getContinueIndicator())
        .setPrescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            PrescriptionTransform.preparePrescriptionResponse(prescription.getPrescriptionContinue(), new PrescriptionResponse()) : null)
        .setPrescriptionContinueId(prescription.getPrescriptionContinueId())
        .setReferredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .setReferredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            PrescriptionTransform.preparePrescriptionResponse(prescription.getReferredPrescription(), new PrescriptionResponse()) : null)
        .setReferredPrescriptionId(prescription.getReferredPrescriptionId())
        .setNote(prescription.getNote())
        .setDisposal(prescription.getDisposal())
        .setReferredDoctorId(prescription.getReferredDoctorId())
        .setReferredDoctorName(prescription.getReferredDoctorName())
        .setReferredDepartmentId(prescription.getReferredDepartmentId())
        .setReferredDepartmentName(prescription.getReferredDepartmentName())
        .setDiagnosis(prescription.getDiagnosis())
        .setChiefComplaints(prescription.getChiefComplaints())
        .setMedication(prescription.getMedication())
        .setPrescriptionStatus(prescription.getPrescriptionStatus())
        .setManualPrescriptionDate(prescription.getManualPrescriptionDate())
        .setPlaceOfPrescription(prescription.getPlaceOfPrescription())
        .setFollowupDate(prescription.getFollowupDate())
        .setFollowupDays(prescription.getFollowupDays())
        .setFollowupMeasurementUnit(prescription.getFollowupMeasurementUnit())
        .setDisposalDuration(prescription.getDisposalDuration())
        .setDisposalMeasurementUnit(prescription.getDisposalMeasurementUnit())
        .setSmsSendIndicator(prescription.getSmsSendIndicator())
        .setReferredHospitalId(prescription.getReferredHospitalId())
        .setReferredHospitalName(prescription.getReferredHospitalName())
        .setCareOf(prescription.getCareOf());
  }

  public static Prescription preparePrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescription
        .setId(prescriptionDto.getId())
        .setAppointment(Objects.nonNull(prescriptionDto.getAppointmentDto()) ?
            AppointmentTransform.prepareAppointment(new Appointment(), prescriptionDto.getAppointmentDto()) : null)
        .setAppointmentId(prescriptionDto.getAppointmentId())
        .setPrescriptionDate(prescriptionDto.getPrescriptionDate())
        .setDoctorId(prescriptionDto.getDoctorId())
        .setDoctorName(prescriptionDto.getDoctorName())
        .setPatientId(prescriptionDto.getPatientId())
        .setPatientName(prescriptionDto.getPatientName())
        .setDob(prescriptionDto.getDob())
        .setGender(prescriptionDto.getGender())
        .setDepartmentId(prescriptionDto.getDepartmentId())
        .setDepartmentName(prescriptionDto.getDepartmentName())
        .setIpdIndicator(prescriptionDto.getIpdIndicator())
        .setRoomId(prescriptionDto.getRoomId())
        .setRoomName(prescriptionDto.getRoomName())
        .setAdmissionId(prescriptionDto.getAdmissionId())
        .setBedId(prescriptionDto.getBedId())
        .setBedName(prescriptionDto.getBedName())
        .setWardId(prescriptionDto.getWardId())
        .setWardName(prescriptionDto.getWardName())
        .setContinueIndicator(prescriptionDto.getContinueIndicator())
        .setPrescriptionContinue(Objects.nonNull(prescriptionDto.getPrescriptionContinueDto()) ?
            PrescriptionTransform.preparePrescription(new Prescription(), prescriptionDto.getPrescriptionContinueDto()) : null)
        .setPrescriptionContinueId(prescriptionDto.getPrescriptionContinueId())
        .setReferredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator())
        .setReferredPrescription(Objects.nonNull(prescriptionDto.getReferredPrescriptionDto()) ?
            PrescriptionTransform.preparePrescription(new Prescription(), prescriptionDto.getReferredPrescriptionDto()) : null)
        .setReferredPrescriptionId(prescriptionDto.getReferredPrescriptionId())
        .setNote(prescriptionDto.getNote())
        .setDisposal(prescriptionDto.getDisposal())
        .setReferredDoctorId(prescriptionDto.getReferredDoctorId())
        .setReferredDoctorName(prescriptionDto.getReferredDoctorName())
        .setReferredDepartmentId(prescriptionDto.getReferredDepartmentId())
        .setReferredDepartmentName(prescriptionDto.getReferredDepartmentName())
        .setDiagnosis(prescriptionDto.getDiagnosis())
        .setChiefComplaints(prescriptionDto.getChiefComplaints())
        .setMedication(prescriptionDto.getMedication())
        .setPrescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription())
        .setFollowupDate(prescriptionDto.getFollowupDate())
        .setFollowupDays(prescriptionDto.getFollowupDays())
        .setFollowupMeasurementUnit(prescriptionDto.getFollowupMeasurementUnit())
        .setDisposalDuration(prescriptionDto.getDisposalDuration())
        .setDisposalMeasurementUnit(prescriptionDto.getDisposalMeasurementUnit())
        .setSmsSendIndicator(prescriptionDto.getSmsSendIndicator())
        .setReferredHospitalId(prescriptionDto.getReferredHospitalId())
        .setReferredHospitalName(prescriptionDto.getReferredHospitalName())
        .setCareOf(prescriptionDto.getCareOf());
  }
}
