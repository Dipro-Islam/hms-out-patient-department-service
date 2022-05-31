package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;

public class PrescriptionTransform {
  public static PrescriptionDto preparePrescriptionDto(Prescription prescription, PrescriptionDto.PrescriptionDtoBuilder builderDto) {
    return builderDto
        .id(prescription.getId())
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .appointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            prepareAppointmentDto(prescription.getAppointment(), AppointmentDto.builder()) : null)
        .appointmentId(prescription.getAppointmentId())
        .appointmentNcId(prescription.getAppointmentNcId())
        .prescriptionDate(prescription.getPrescriptionDate())
        .prescribedById(prescription.getPrescribedById())
        .prescribedByName(prescription.getPrescribedByName())
        .patientId(prescription.getPatientId())
        .patientRegId(prescription.getPatientRegId())
        .patientName(prescription.getPatientName())
        .departmentId(prescription.getDepartmentId())
        .departmentName(prescription.getDepartmentName())
        .roomId(prescription.getRoomId())
        .roomName(prescription.getRoomName())
        .continueIndicator(prescription.getContinueIndicator())
        .prescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            preparePrescriptionDto(prescription.getPrescriptionContinue(), PrescriptionDto.builder()) : null)
        .prescriptionContinueId(prescription.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            preparePrescriptionDto(prescription.getReferredPrescription(), PrescriptionDto.builder()) : null)
        .referredPrescriptionId(prescription.getReferredPrescriptionId())
        .note(prescription.getNote())
        .referredDoctorId(prescription.getReferredDoctorId())
        .referredDoctorName(prescription.getReferredDoctorName())
        .referredDepartmentId(prescription.getReferredDepartmentId())
        .referredDepartmentName(prescription.getReferredDepartmentName())
        .referredHospitalId(prescription.getReferredHospitalId())
        .referredHospitalName(prescription.getReferredHospitalName())
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
        .disposal(prescription.getDisposal())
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
        .createdDate(prescription.getCreatedDate())
        .lastModifiedDate(prescription.getLastModifiedDate())
        .build();
  }

  public static Prescription preparePrescription(Prescription.PrescriptionBuilder builder, PrescriptionDto prescriptionDto) {
    return builder
        .id(prescriptionDto.getId())
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .appointmentId(prescriptionDto.getAppointmentId())
        .appointmentNcId(prescriptionDto.getAppointmentNcId())
        .prescriptionDate(prescriptionDto.getPrescriptionDate())
        .prescribedById(prescriptionDto.getPrescribedById())
        .prescribedByName(prescriptionDto.getPrescribedByName())
        .patientId(prescriptionDto.getPatientId())
        .patientRegId(prescriptionDto.getPatientRegId())
        .patientName(prescriptionDto.getPatientName())
        .departmentId(prescriptionDto.getDepartmentId())
        .departmentName(prescriptionDto.getDepartmentName())
        .roomId(prescriptionDto.getRoomId())
        .roomName(prescriptionDto.getRoomName())
        .continueIndicator(prescriptionDto.getContinueIndicator())
        .prescriptionContinueId(prescriptionDto.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator())
        .referredPrescriptionId(prescriptionDto.getReferredPrescriptionId())
        .note(prescriptionDto.getNote())
        .referredDoctorId(prescriptionDto.getReferredDoctorId())
        .referredDoctorName(prescriptionDto.getReferredDoctorName())
        .referredDepartmentId(prescriptionDto.getReferredDepartmentId())
        .referredDepartmentName(prescriptionDto.getReferredDepartmentName())
        .referredHospitalId(prescriptionDto.getReferredHospitalId())
        .referredHospitalName(prescriptionDto.getReferredHospitalName())
        .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())
        .disposal(prescriptionDto.getDisposal())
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
        .prescriptionAdviceList(getPrescriptionAdvices(prescriptionDto))
        .build();
  }

  public static void preparePrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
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
    prescription.setNote(prescriptionDto.getNote());
    prescription.setReferredDoctorId(prescriptionDto.getReferredDoctorId());
    prescription.setReferredDoctorName(prescriptionDto.getReferredDoctorName());
    prescription.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
    prescription.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
    prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
    prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
    prescription.setPrescriptionStatus(prescriptionDto.getPrescriptionStatus());
    prescription.setManualPrescriptionDate(prescriptionDto.getManualPrescriptionDate());
    prescription.setPlaceOfPrescription(prescriptionDto.getPlaceOfPrescription());
    prescription.setDisposal(prescriptionDto.getDisposal());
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
  }

  private static List<PrescriptionAdvice> getPrescriptionAdvices(PrescriptionDto prescriptionDto) {
    List<PrescriptionAdvice> prescriptionAdviceList = new ArrayList<>();
    for (PrescriptionAdviceDto adviceDto : prescriptionDto.getPrescriptionAdviceList()) {
      PrescriptionAdvice advice = PrescriptionAdvice.builder()
          .prescriptionId(prescriptionDto.getId())
          .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
          .adviceId(adviceDto.getAdviceId())
          .adviceName(adviceDto.getAdviceName())
          .build();
      prescriptionAdviceList.add(advice);
    }
    return prescriptionAdviceList;
  }

  public static List<PrescriptionAdviceDto> preparePrescriptionAdviceDtos(Prescription prescription) {
    List<PrescriptionAdviceDto> prescriptionAdviceDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionAdvice advice : prescription.getPrescriptionAdviceList()) {
      PrescriptionAdviceDto adviceDto = PrescriptionAdviceDto.builder()
          .id(advice.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(advice.getAdmissionId())
          .adviceId(advice.getAdviceId())
          .adviceName(advice.getAdviceName())
          .createdDate(advice.getCreatedDate())
          .lastModifiedDate(advice.getLastModifiedDate())
          .build();
      prescriptionAdviceDtoList.add(adviceDto);
    }
    return prescriptionAdviceDtoList;
  }

  public static List<PrescriptionVitalDto> preparePrescriptionVitalDtos(Prescription prescription) {
    List<PrescriptionVitalDto> prescriptionVitalDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionVital vital : prescription.getPrescriptionVitalList()) {
      PrescriptionVitalDto vitalDto = PrescriptionVitalDto.builder()
          .id(vital.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(vital.getAdmissionId())
          .heightCm(vital.getHeightCm())
          .heightType(vital.getHeightType())
          .weight(vital.getWeight())
          .temperature(vital.getTemperature())
          .temperatureTime(vital.getTemperatureTime())
          .pulseType(vital.getPulseType())
          .pulse(vital.getPulse())
          .bloodPressureDia(vital.getBloodPressureDia())
          .bloodPressureSys(vital.getBloodPressureSys())
          .bloodPressureTime(vital.getBloodPressureTime())
          .bloodGlucoseValue(vital.getBloodGlucoseValue())
          .bloodGlucoseTime(vital.getBloodGlucoseTime())
          .bloodGlucoseMeasurementUnitId(vital.getBloodGlucoseMeasurementUnitId())
          .bloodGlucoseMeasurementUnitName(vital.getBloodGlucoseMeasurementUnitName())
          .heartRate(vital.getHeartRate())
          .heartRateTime(vital.getHeartRateTime())
          .createdDate(vital.getCreatedDate())
          .lastModifiedDate(vital.getLastModifiedDate())
          .build();
      prescriptionVitalDtoList.add(vitalDto);
    }
    return prescriptionVitalDtoList;
  }

  public static List<PrescriptionAllergyDto> preparePrescriptionAllergyDtos(Prescription prescription) {
    List<PrescriptionAllergyDto> prescriptionAllergyDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionAllergy allergy : prescription.getPrescriptionAllergyList()) {
      PrescriptionAllergyDto allergyDto = PrescriptionAllergyDto.builder()
          .id(allergy.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(allergy.getAdmissionId())
          .patientId(allergy.getPatientId())
          .allergyDate(allergy.getAllergyDate())
          .doctorId(allergy.getDoctorId())
          .allergyId(allergy.getAllergyId())
          .allergyName(allergy.getAllergyName())
          .allergySeverityId(allergy.getAllergySeverityId())
          .allergySeverityName(allergy.getAllergySeverityName())
          .allergyType(allergy.getAllergyType())
          .remarks(allergy.getRemarks())
          .createdDate(allergy.getCreatedDate())
          .lastModifiedDate(allergy.getLastModifiedDate())
          .build();
      prescriptionAllergyDtoList.add(allergyDto);
    }
    return prescriptionAllergyDtoList;
  }

  public static List<PrescriptionChiefComplaintDto> preparePrescriptionChiefComplaintDtos(Prescription prescription) {
    List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionChiefComplaint chiefComplaint : prescription.getPrescriptionChiefComplaintList()) {
      PrescriptionChiefComplaintDto chiefComplaintDto = PrescriptionChiefComplaintDto.builder()
          .id(chiefComplaint.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(chiefComplaint.getAdmissionId())
          .chiefComplaintId(chiefComplaint.getChiefComplaintId())
          .chiefComplaint(chiefComplaint.getChiefComplaint())
          .duration(chiefComplaint.getDuration())
          .durationUnitId(chiefComplaint.getDurationUnitId())
          .durationUnitName(chiefComplaint.getDurationUnitName())
          .createdDate(chiefComplaint.getCreatedDate())
          .lastModifiedDate(chiefComplaint.getLastModifiedDate())
          .build();
      prescriptionChiefComplaintDtoList.add(chiefComplaintDto);
    }
    return prescriptionChiefComplaintDtoList;
  }

  public static List<PrescriptionChronicDiseaseDto> preparePrescriptionChronicDiseaseDtos(Prescription prescription) {
    List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionChronicDisease chronicDisease : prescription.getPrescriptionChronicDiseaseList()) {
      PrescriptionChronicDiseaseDto chronicDiseaseDto = PrescriptionChronicDiseaseDto.builder()
          .id(chronicDisease.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(chronicDisease.getAdmissionId())
          .chronicDiseaseId(chronicDisease.getChronicDiseaseId())
          .chronicDiseaseName(chronicDisease.getChronicDiseaseName())
          .chronicDiseaseSeverityId(chronicDisease.getChronicDiseaseSeverityId())
          .chronicDiseaseSeverityName(chronicDisease.getChronicDiseaseSeverityName())
          .createdDate(chronicDisease.getCreatedDate())
          .lastModifiedDate(chronicDisease.getLastModifiedDate())
          .build();
      prescriptionChronicDiseaseDtoList.add(chronicDiseaseDto);
    }
    return prescriptionChronicDiseaseDtoList;
  }

  public static List<PrescriptionDiagnosisDto> preparePrescriptionDiagnosisDtos(Prescription prescription) {
    List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionDiagnosis diagnosis : prescription.getPrescriptionDiagnosisList()) {
      PrescriptionDiagnosisDto diagnosisDto = PrescriptionDiagnosisDto.builder()
          .id(diagnosis.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(diagnosis.getAdmissionId())
          .diagnosisId(diagnosis.getDiagnosisId())
          .diagnosis(diagnosis.getDiagnosis())
          .diagnosisType(diagnosis.getDiagnosisType())
          .createdDate(diagnosis.getCreatedDate())
          .lastModifiedDate(diagnosis.getLastModifiedDate())
          .build();
      prescriptionDiagnosisDtoList.add(diagnosisDto);
    }
    return prescriptionDiagnosisDtoList;
  }

  public static List<PrescriptionDoseDto> preparePrescriptionDoseDtos(Prescription prescription) {
    List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
    PrescriptionDto prescriptionDto = preparePrescriptionDto(prescription, PrescriptionDto.builder());
    for (PrescriptionDose dose : prescription.getPrescriptionDoseList()) {
      PrescriptionDoseDto diagnosisDto = PrescriptionDoseDto.builder()
          .id(dose.getId())
          .prescriptionId(prescription.getId())
          .prescriptionDto(prescriptionDto)
          .prescriptionNcId(prescription.getPrescriptionNcId())
          .admissionId(dose.getAdmissionId())
          .dosageId(dose.getDosageId())
          .dosageName(dose.getDosageName())
          .dosageQuantity(dose.getDosageQuantity())
          .duration(dose.getDuration())
          .durationUnitId(dose.getDurationUnitId())
          .durationUnitName(dose.getDurationUnitName())
          .itemQuantity(dose.getItemQuantity())
          .instructionId(dose.getInstructionId())
          .instructionName(dose.getInstructionName())
          .strength(dose.getStrength())
          .medicineNote(dose.getMedicineNote())
          .createdDate(dose.getCreatedDate())
          .lastModifiedDate(dose.getLastModifiedDate())
//          .prescriptionMedicationDoseList()
          .build();
      prescriptionDoseDtoList.add(diagnosisDto);
    }
    return prescriptionDoseDtoList;
  }
}
