package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.*;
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
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .appointmentNcId(prescription.getAppointmentNcId())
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

        .continueIndicator(prescription.getContinueIndicator())
        .prescriptionContinueDto(Objects.nonNull(prescription.getPrescriptionContinue()) ?
            mapPrescriptionDto(prescription.getPrescriptionContinue()) : null)
        .prescriptionContinueId(prescription.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            mapPrescriptionDto(prescription.getReferredPrescription()) : null)
        .referredPrescriptionId(prescription.getReferredPrescriptionId())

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

  public static List<PrescriptionAdvice> mapPrescriptionAdviceList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionAdviceDtoList().stream()
        .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdvice mapPrescriptionAdvice(Prescription prescription, PrescriptionAdviceDto prescriptionAdviceDto) {
    return PrescriptionAdvice.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .adviceId(prescriptionAdviceDto.getAdviceId())
        .adviceName(prescriptionAdviceDto.getAdviceName())
        .build();
  }

  public static List<PrescriptionAdviceDto> mapPrescriptionAdviceDtoList(List<PrescriptionAdvice> prescriptionAdviceList, PrescriptionDto prescriptionDto) {
    return prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionDto, prescriptionAdvice))
        .collect(Collectors.toList());
  }

  public static PrescriptionAdviceDto mapPrescriptionAdviceDto(PrescriptionDto prescriptionDto, PrescriptionAdvice advice) {
    return PrescriptionAdviceDto.builder()
        .id(advice.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(advice.getAdmissionId())
        .adviceId(advice.getAdviceId())
        .adviceName(advice.getAdviceName())
        .createdDate(advice.getCreatedDate())
        .lastModifiedDate(advice.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionVital> mapPrescriptionVitalList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionVitalDtoList().stream()
        .map(prescriptionVitalDto -> mapPrescriptionVital(prescription, prescriptionVitalDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionVital mapPrescriptionVital(Prescription prescription, PrescriptionVitalDto prescriptionVitalDto) {
    return PrescriptionVital.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(prescriptionVitalDto.getAdmissionId())
        .heightCm(prescriptionVitalDto.getHeightCm())
        .heightType(prescriptionVitalDto.getHeightType())
        .weight(prescriptionVitalDto.getWeight())
        .temperature(prescriptionVitalDto.getTemperature())
        .temperatureTime(prescriptionVitalDto.getTemperatureTime())
        .pulseType(prescriptionVitalDto.getPulseType())
        .pulse(prescriptionVitalDto.getPulse())
        .bloodPressureDia(prescriptionVitalDto.getBloodPressureDia())
        .bloodPressureSys(prescriptionVitalDto.getBloodPressureSys())
        .bloodPressureTime(prescriptionVitalDto.getBloodPressureTime())
        .bloodGlucoseValue(prescriptionVitalDto.getBloodGlucoseValue())
        .bloodGlucoseTime(prescriptionVitalDto.getBloodGlucoseTime())
        .bloodGlucoseMeasurementUnitId(prescriptionVitalDto.getBloodGlucoseMeasurementUnitId())
        .bloodGlucoseMeasurementUnitName(prescriptionVitalDto.getBloodGlucoseMeasurementUnitName())
        .heartRate(prescriptionVitalDto.getHeartRate())
        .heartRateTime(prescriptionVitalDto.getHeartRateTime())
        .build();
  }

  public static List<PrescriptionVitalDto> mapPrescriptionVitalDtoList(List<PrescriptionVital> prescriptionVitalList, PrescriptionDto prescriptionDto) {
    return prescriptionVitalList.stream().map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionDto, prescriptionVital)).collect(Collectors.toList());
//    List<PrescriptionVitalDto> prescriptionVitalDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionVitalList())) {
//      for (PrescriptionVital vital : prescription.getPrescriptionVitalList()) {
//        prescriptionVitalDtoList.add(mapPrescriptionVitalDto(prescription, prescriptionDto, vital));
//      }
//    }
//    return prescriptionVitalDtoList;
  }

  public static PrescriptionVitalDto mapPrescriptionVitalDto(PrescriptionDto prescriptionDto, PrescriptionVital vital) {
    return PrescriptionVitalDto.builder()
        .id(vital.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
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
        .bmi(calculateBMI(vital.getHeightCm(), vital.getWeight()))
        .createdDate(vital.getCreatedDate())
        .lastModifiedDate(vital.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionAllergy> mapPrescriptionAllergyList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionAllergyDtoList().stream()
        .map(allergyDto -> mapPrescriptionAllergy(prescription, allergyDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionAllergy mapPrescriptionAllergy(Prescription prescription, PrescriptionAllergyDto allergyDto) {
    return PrescriptionAllergy.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(allergyDto.getAdmissionId())
        .patientId(allergyDto.getPatientId())
        .allergyDate(allergyDto.getAllergyDate())
        .doctorId(allergyDto.getDoctorId())
        .allergyId(allergyDto.getAllergyId())
        .allergyName(allergyDto.getAllergyName())
        .allergySeverityId(allergyDto.getAllergySeverityId())
        .allergySeverityName(allergyDto.getAllergySeverityName())
        .allergyType(allergyDto.getAllergyType())
        .remarks(allergyDto.getRemarks())
        .build();
  }

  public static List<PrescriptionAllergyDto> mapPrescriptionAllergyDtoList(List<PrescriptionAllergy> prescriptionAllergyList, PrescriptionDto prescriptionDto) {
    return prescriptionAllergyList.stream().map(prescriptionAllergy -> mapPrescriptionAllergyDto(prescriptionDto, prescriptionAllergy)).collect(Collectors.toList());
//    List<PrescriptionAllergyDto> prescriptionAllergyDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionAllergyList())) {
//      for (PrescriptionAllergy allergy : prescription.getPrescriptionAllergyList()) {
//        prescriptionAllergyDtoList.add(mapPrescriptionAllergyDto(prescription, prescriptionDto, allergy));
//      }
//    }
//    return prescriptionAllergyDtoList;
  }

  public static PrescriptionAllergyDto mapPrescriptionAllergyDto(PrescriptionDto prescriptionDto, PrescriptionAllergy allergy) {
    return PrescriptionAllergyDto.builder()
        .id(allergy.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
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
  }

  public static List<PrescriptionChiefComplaint> mapPrescriptionChiefComplaintList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionChiefComplaintDtoList().stream()
        .map(prescriptionChiefComplaintDto -> mapPrescriptionChiefComplaint(prescription, prescriptionChiefComplaintDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionChiefComplaint mapPrescriptionChiefComplaint(Prescription prescription,
                                                                          PrescriptionChiefComplaintDto prescriptionChiefComplaintDto) {
    return PrescriptionChiefComplaint.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(prescriptionChiefComplaintDto.getAdmissionId())
        .chiefComplaintId(prescriptionChiefComplaintDto.getChiefComplaintId())
        .chiefComplaint(prescriptionChiefComplaintDto.getChiefComplaint())
        .duration(prescriptionChiefComplaintDto.getDuration())
        .durationUnitId(prescriptionChiefComplaintDto.getDurationUnitId())
        .durationUnitName(prescriptionChiefComplaintDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionChiefComplaintDto> mapPrescriptionChiefComplaintDtoList(List<PrescriptionChiefComplaint> prescriptionChiefComplaintList, PrescriptionDto prescriptionDto) {
    return prescriptionChiefComplaintList.stream()
        .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(prescriptionDto, prescriptionChiefComplaint))
        .collect(Collectors.toList());
    //    List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionChiefComplaintList())) {
//      for (PrescriptionChiefComplaint chiefComplaint : prescription.getPrescriptionChiefComplaintList()) {
//        prescriptionChiefComplaintDtoList.add(mapPrescriptionChiefComplaintDto(prescription, prescriptionDto, chiefComplaint));
//      }
//    }
//    return prescriptionChiefComplaintDtoList;
  }

  public static PrescriptionChiefComplaintDto mapPrescriptionChiefComplaintDto(PrescriptionDto prescriptionDto, PrescriptionChiefComplaint chiefComplaint) {
    PrescriptionChiefComplaintDto chiefComplaintDto = PrescriptionChiefComplaintDto.builder()
        .id(chiefComplaint.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(chiefComplaint.getAdmissionId())
        .chiefComplaintId(chiefComplaint.getChiefComplaintId())
        .chiefComplaint(chiefComplaint.getChiefComplaint())
        .duration(chiefComplaint.getDuration())
        .durationUnitId(chiefComplaint.getDurationUnitId())
        .durationUnitName(chiefComplaint.getDurationUnitName())
        .createdDate(chiefComplaint.getCreatedDate())
        .lastModifiedDate(chiefComplaint.getLastModifiedDate())
        .build();
    return chiefComplaintDto;
  }

  public static List<PrescriptionChronicDisease> mapPrescriptionChronicDiseaseList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionChronicDiseaseDtoList().stream()
        .map(chronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, chronicDiseaseDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionChronicDisease mapPrescriptionChronicDisease(Prescription prescription, PrescriptionChronicDiseaseDto chronicDiseaseDto) {
    return PrescriptionChronicDisease.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(chronicDiseaseDto.getAdmissionId())
        .chronicDiseaseId(chronicDiseaseDto.getChronicDiseaseId())
        .chronicDiseaseName(chronicDiseaseDto.getChronicDiseaseName())
        .chronicDiseaseSeverityId(chronicDiseaseDto.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDiseaseDto.getChronicDiseaseSeverityName())
        .build();
  }

  public static List<PrescriptionChronicDiseaseDto> mapPrescriptionChronicDiseaseDtoList(List<PrescriptionChronicDisease> prescriptionChronicDiseaseList, PrescriptionDto prescriptionDto) {
    return prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionDto, prescriptionChronicDisease))
        .collect(Collectors.toList());
//    List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionChronicDiseaseList())) {
//      for (PrescriptionChronicDisease chronicDisease : prescription.getPrescriptionChronicDiseaseList()) {
//        prescriptionChronicDiseaseDtoList.add(mapPrescriptionChronicDiseaseDto(prescription, prescriptionDto, chronicDisease));
//      }
//    }
//    return prescriptionChronicDiseaseDtoList;
  }

  public static PrescriptionChronicDiseaseDto mapPrescriptionChronicDiseaseDto(PrescriptionDto prescriptionDto, PrescriptionChronicDisease chronicDisease) {
    return PrescriptionChronicDiseaseDto.builder()
        .id(chronicDisease.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(chronicDisease.getAdmissionId())
        .chronicDiseaseId(chronicDisease.getChronicDiseaseId())
        .chronicDiseaseName(chronicDisease.getChronicDiseaseName())
        .chronicDiseaseSeverityId(chronicDisease.getChronicDiseaseSeverityId())
        .chronicDiseaseSeverityName(chronicDisease.getChronicDiseaseSeverityName())
        .createdDate(chronicDisease.getCreatedDate())
        .lastModifiedDate(chronicDisease.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionDiagnosis> mapPrescriptionDiagnosisList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionDiagnosisDtoList().stream()
        .map(diagnosisDto -> mapPrescriptionDiagnosis(prescription, diagnosisDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionDiagnosis mapPrescriptionDiagnosis(Prescription prescription, PrescriptionDiagnosisDto diagnosisDto) {

    return PrescriptionDiagnosis.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(diagnosisDto.getAdmissionId())
        .diagnosisId(diagnosisDto.getDiagnosisId())
        .diagnosis(diagnosisDto.getDiagnosis())
        .diagnosisType(diagnosisDto.getDiagnosisType())
        .build();
  }

  public static List<PrescriptionDiagnosisDto> mapPrescriptionDiagnosisDtoList(List<PrescriptionDiagnosis> prescriptionDiagnosisList, PrescriptionDto prescriptionDto) {
    return prescriptionDiagnosisList.stream()
        .map(prescriptionDiagnosis -> mapPrescriptionDiagnosisDto(prescriptionDto, prescriptionDiagnosis))
        .collect(Collectors.toList());
//    List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionDiagnosisList())) {
//      for (PrescriptionDiagnosis diagnosis : prescription.getPrescriptionDiagnosisList()) {
//        prescriptionDiagnosisDtoList.add(mapPrescriptionDiagnosisDto(prescription, prescriptionDto, diagnosis));
//      }
//    }
//    return prescriptionDiagnosisDtoList;
  }

  public static PrescriptionDiagnosisDto mapPrescriptionDiagnosisDto(PrescriptionDto prescriptionDto, PrescriptionDiagnosis diagnosis) {
    return PrescriptionDiagnosisDto.builder()
        .id(diagnosis.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(diagnosis.getAdmissionId())
        .diagnosisId(diagnosis.getDiagnosisId())
        .diagnosis(diagnosis.getDiagnosis())
        .diagnosisType(diagnosis.getDiagnosisType())
        .createdDate(diagnosis.getCreatedDate())
        .lastModifiedDate(diagnosis.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionInvestigation> mapPrescriptionInvestigationList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionInvestigationDtoList().stream()
        .map(investigationDto -> mapPrescriptionInvestigation(prescription, investigationDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionInvestigation mapPrescriptionInvestigation(Prescription prescription, PrescriptionInvestigationDto investigationDto) {
    return PrescriptionInvestigation.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(investigationDto.getAdmissionId())
        .investigationId(investigationDto.getInvestigationId())
        .investigationName(investigationDto.getInvestigationName())
        .investigationFindingId(investigationDto.getInvestigationFindingId())
        .investigationFindingName(investigationDto.getInvestigationFindingName())
        .investigationFindingNote(investigationDto.getInvestigationFindingNote())
        .investigationType(investigationDto.getInvestigationType())
        .reportDepartment(investigationDto.getReportDepartment())
        .reportDeliveryStatus(investigationDto.getReportDeliveryStatus())
        .reportId(investigationDto.getReportId())
        .build();
  }


  public static List<PrescriptionInvestigationDto> mapPrescriptionInvestigationDtoList(List<PrescriptionInvestigation> prescriptionInvestigationList, PrescriptionDto prescriptionDto) {
    return prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionDto, prescriptionInvestigation))
        .collect(Collectors.toList());
    //    List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionInvestigationList())) {
//      for (PrescriptionInvestigation investigation : prescription.getPrescriptionInvestigationList()) {
//        prescriptionInvestigationDtoList.add(mapPrescriptionInvestigationDto(prescription, prescriptionDto, investigation));
//      }
//    }
//    return prescriptionInvestigationDtoList;
  }

  public static PrescriptionInvestigationDto mapPrescriptionInvestigationDto(PrescriptionDto prescriptionDto, PrescriptionInvestigation investigation) {
    return PrescriptionInvestigationDto.builder()
        .id(investigation.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(investigation.getAdmissionId())
        .investigationId(investigation.getInvestigationId())
        .investigationName(investigation.getInvestigationName())
        .investigationFindingId(investigation.getInvestigationFindingId())
        .investigationFindingName(investigation.getInvestigationFindingName())
        .investigationFindingNote(investigation.getInvestigationFindingNote())
        .investigationType(investigation.getInvestigationType())
        .reportDepartment(investigation.getReportDepartment())
        .reportDeliveryStatus(investigation.getReportDeliveryStatus())
        .reportId(investigation.getReportId())
        .createdDate(investigation.getCreatedDate())
        .lastModifiedDate(investigation.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionPastHistory> mapPrescriptionPastHistoryList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionPastHistoryDtoList().stream()
        .map(pastHistoryDto -> mapPrescriptionPastHistory(prescription, pastHistoryDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionPastHistory mapPrescriptionPastHistory(Prescription prescription, PrescriptionPastHistoryDto pastHistoryDto) {
    return PrescriptionPastHistory.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(pastHistoryDto.getAdmissionId())
        .pastHistoryId(pastHistoryDto.getPastHistoryId())
        .pastHistory(pastHistoryDto.getPastHistory())
        .duration(pastHistoryDto.getDuration())
        .durationUnitId(pastHistoryDto.getDurationUnitId())
        .durationUnitName(pastHistoryDto.getDurationUnitName())
        .build();
  }

  public static List<PrescriptionPastHistoryDto> mapPrescriptionPastHistoryDtoList(List<PrescriptionPastHistory> prescriptionPastHistoryList, PrescriptionDto prescriptionDto) {
    return prescriptionPastHistoryList.stream()
        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionDto, prescriptionPastHistory))
        .collect(Collectors.toList());
    //    List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionPastHistoryList())) {
//      for (PrescriptionPastHistory pastHistory : prescription.getPrescriptionPastHistoryList()) {
//        prescriptionPastHistoryDtoList.add(mapPrescriptionPastHistoryDto(prescription, prescriptionDto, pastHistory));
//      }
//    }
//    return prescriptionPastHistoryDtoList;
  }

  public static PrescriptionPastHistoryDto mapPrescriptionPastHistoryDto(PrescriptionDto prescriptionDto, PrescriptionPastHistory pastHistory) {
    return PrescriptionPastHistoryDto.builder()
        .id(pastHistory.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(pastHistory.getAdmissionId())
        .pastHistoryId(pastHistory.getPastHistoryId())
        .pastHistory(pastHistory.getPastHistory())
        .duration(pastHistory.getDuration())
        .durationUnitId(pastHistory.getDurationUnitId())
        .durationUnitName(pastHistory.getDurationUnitName())
        .createdDate(pastHistory.getCreatedDate())
        .lastModifiedDate(pastHistory.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionProcedure> mapPrescriptionProcedureList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionProcedureDtoList().stream()
        .map(procedureDto -> mapPrescriptionProcedure(prescription, procedureDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionProcedure mapPrescriptionProcedure(Prescription prescription, PrescriptionProcedureDto procedureDto) {

    return PrescriptionProcedure.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(procedureDto.getAdmissionId())
        .procedureId(procedureDto.getProcedureId())
        .procedureName(procedureDto.getProcedureName())
        .build();
  }

  public static List<PrescriptionProcedureDto> mapPrescriptionProcedureDtoList(List<PrescriptionProcedure> prescriptionProcedureList, PrescriptionDto prescriptionDto) {
    return prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionDto, prescriptionProcedure))
        .collect(Collectors.toList());
    //    List<PrescriptionProcedureDto> prescriptionProcedureDtoList = new ArrayList<>();
//    if (Objects.nonNull(prescription.getPrescriptionProcedureList())) {
//      for (PrescriptionProcedure procedure : prescription.getPrescriptionProcedureList()) {
//        prescriptionProcedureDtoList.add(mapPrescriptionProcedureDto(prescription, prescriptionDto, procedure));
//      }
//    }
//    return prescriptionProcedureDtoList;
  }

  public static PrescriptionProcedureDto mapPrescriptionProcedureDto(PrescriptionDto prescriptionDto, PrescriptionProcedure procedure) {
    return PrescriptionProcedureDto.builder()
        .id(procedure.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(procedure.getAdmissionId())
        .procedureId(procedure.getProcedureId())
        .procedureName(procedure.getProcedureName())
        .createdDate(procedure.getCreatedDate())
        .lastModifiedDate(procedure.getLastModifiedDate())
        .build();
  }

  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionMedicationDto medicationDto) {
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
    if (Objects.nonNull(medicationDto.getPrescriptionMedicationDoseDtoList())) {
      for (PrescriptionMedicationDoseDto medicationDoseDto : medicationDto.getPrescriptionMedicationDoseDtoList()) {
        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
      }
    }
    return prescriptionMedicationDoseList;
  }

  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionMedication medication) {
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(medication.getPrescriptionMedicationDoseList())) {
      for (PrescriptionMedicationDose medicationDose : medication.getPrescriptionMedicationDoseList()) {
        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(medication, medicationDose));
      }
    }
    return prescriptionMedicationDoseDtoList;
  }

  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedication medication, PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medication.getId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .createdDate(medication.getCreatedDate())
        .lastModifiedDate(medication.getLastModifiedDate())
        .build();
  }

  private static List<PrescriptionMedicationDose> mapPrescriptionMedicationDoses(PrescriptionDoseDto doseDto) {
    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = new ArrayList<>();
    if (Objects.nonNull(doseDto.getPrescriptionMedicationDoseDtoList())) {
      for (PrescriptionMedicationDoseDto medicationDoseDto : doseDto.getPrescriptionMedicationDoseDtoList()) {
        prescriptionMedicationDoseList.add(mapPrescriptionMedicationDose(medicationDoseDto));
      }
    }
    return prescriptionMedicationDoseList;
  }

  private static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(PrescriptionDose dose) {
    List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(dose.getPrescriptionMedicationDoseList())) {
      for (PrescriptionMedicationDose medicationDose : dose.getPrescriptionMedicationDoseList()) {
        prescriptionMedicationDoseDtoList.add(mapPrescriptionMedicationDoseDto(dose, medicationDose));
      }
    }
    return prescriptionMedicationDoseDtoList;
  }

  private static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedicationDoseDto medicationDoseDto) {
    return PrescriptionMedicationDose.builder()
        .prescriptionMedicationId(medicationDoseDto.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDoseDto.getPrescriptionDoseId())
        .build();
  }

  private static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionDose dose, PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(dose.getId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .build();
  }

  private static Double calculateBMI(Double height, Double weight) {
    if (Objects.nonNull(height) && Objects.nonNull(weight)) {
      double HeightInMeter = height * 0.01;
      double sqHeight = Math.pow(HeightInMeter, 2);
      return weight / sqHeight;
    }
    return Double.NaN;
  }

  public static PrescriptionDose mapPrescriptionDose(Prescription prescription, PrescriptionDoseDto doseDto) {
    return PrescriptionDose.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(doseDto.getAdmissionId())
        .dosageQuantity(doseDto.getDosageQuantity())
        .dosageId(doseDto.getDosageId())
        .dosageName(doseDto.getDosageName())
        .duration(doseDto.getDuration())
        .durationUnitId(doseDto.getDurationUnitId())
        .durationUnitName(doseDto.getDurationUnitName())
        .itemQuantity(doseDto.getItemQuantity())
        .instructionId(doseDto.getInstructionId())
        .instructionName(doseDto.getInstructionName())
        .strength(doseDto.getStrength())
        .medicineNote(doseDto.getMedicineNote())
        .doseSequence(doseDto.getDoseSequence())
        .doseReferenceId(doseDto.getDoseReferenceId())
        .continueIndicator(doseDto.getContinueIndicator())
        .build();
  }

  public static PrescriptionMedication mapPrescriptionMedication(Prescription prescription, PrescriptionMedicationDto medicationDto) {
    return PrescriptionMedication.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(medicationDto.getAdmissionId())
        .medicationType(medicationDto.getMedicationType())
        .itemId(medicationDto.getItemId())
        .itemName(medicationDto.getItemName())
        .medicinePackTypeId(medicationDto.getMedicinePackTypeId())
        .medicinePackTypeName(medicationDto.getMedicinePackTypeName())
        .genericId(medicationDto.getGenericId())
        .genericName(medicationDto.getGenericName())
        .brandId(medicationDto.getBrandId())
        .brandName(medicationDto.getBrandName())
        .routeId(medicationDto.getRouteId())
        .routeName(medicationDto.getRouteName())
        .detailNote(medicationDto.getDetailNote())
        .medicationSequence(medicationDto.getMedicationSequence())
        .medicationReferenceId(medicationDto.getMedicationReferenceId())
        .build();
  }

  public static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedication medication, PrescriptionDose dose) {
    return PrescriptionMedicationDose.builder()
        .prescriptionDose(dose)
        .prescriptionMedication(medication)
        .build();
  }

  public static PrescriptionMedicationDto mapPrescriptionMedicationDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionMedication medication) {
    return PrescriptionMedicationDto.builder()
        .id(medication.getId())
        .prescriptionId(prescription.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(medication.getAdmissionId())
        .medicationType(medication.getMedicationType())
        .itemId(medication.getItemId())
        .itemName(medication.getItemName())
        .medicinePackTypeId(medication.getMedicinePackTypeId())
        .medicinePackTypeName(medication.getMedicinePackTypeName())
        .genericId(medication.getGenericId())
        .genericName(medication.getGenericName())
        .brandId(medication.getBrandId())
        .brandName(medication.getBrandName())
        .routeId(medication.getRouteId())
        .routeName(medication.getRouteName())
        //.continueIndicator(medication.getContinueIndicator())
        .detailNote(medication.getDetailNote())
        .medicationSequence(medication.getMedicationSequence())
        .medicationReferenceId(medication.getMedicationReferenceId())
        .prescriptionMedicationDoseDtoList(mapPrescriptionMedicationDoseDtos(medication))
        .createdDate(medication.getCreatedDate())
        .lastModifiedDate(medication.getLastModifiedDate())
        .build();
  }

  public static PrescriptionDoseDto mapPrescriptionDoseDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionDose dose) {
    return PrescriptionDoseDto.builder()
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
        .doseReferenceId(dose.getDoseReferenceId())
        .prescriptionMedicationDoseDtoList(mapPrescriptionMedicationDoseDtos(dose))
        .createdDate(dose.getCreatedDate())
        .lastModifiedDate(dose.getLastModifiedDate())
        .build();
  }

  public static PrescriptionMedicationDoseDto mapPrescriptionMedicationDoseDto(PrescriptionMedicationDose medicationDose) {
    return PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getPrescriptionDoseId())
        .prescriptionMedicationId(medicationDose.getPrescriptionMedicationId())
        .build();
  }

  public static List<PrescriptionMedicationDoseDto> mapPrescriptionMedicationDoseDtos(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    return prescriptionMedicationDoseList.stream().map(medicationDose -> PrescriptionMedicationDoseDto.builder()
        .id(medicationDose.getId())
        .prescriptionDoseId(medicationDose.getId())
        .prescriptionMedicationId(medicationDose.getId())
        .build()).collect(Collectors.toList());
  }

/*  public static List<PrescriptionMedicationRequestDto> mapPrescriptionMedicationRequestDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    //todo mapPrescriptionMedicationRequestDtos
    List<PrescriptionMedicationRequestDto> prescriptionMedicationRequestDtoList = new ArrayList<>();
    List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
    List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionMedicationList())) {
      for (PrescriptionMedication medication : prescription.getPrescriptionMedicationList()) {
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(prescription, prescriptionDto, medication));



        if (Objects.nonNull(prescription.getPrescriptionDoseList())) {
          for (PrescriptionDose dose : prescription.getPrescriptionDoseList()) {
            prescriptionDoseDtoList.add(mapPrescriptionDoseDto(prescription, prescriptionDto, dose));
          }
        }
      }
    }

    return prescriptionMedicationRequestDtoList;
  }*/

  // todo need to check
/*  public static List<PrescriptionDoseDto> mapPrescriptionDoseDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionDoseList())) {
      for (PrescriptionDose dose : prescription.getPrescriptionDoseList()) {
        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(prescription, prescriptionDto, dose));
      }
    }
    return prescriptionDoseDtoList;
  }

  public static List<PrescriptionMedicationDto> mapPrescriptionMedicationDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionMedicationList())) {
      for (PrescriptionMedication medication : prescription.getPrescriptionMedicationList()) {
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(prescription, prescriptionDto, medication));
      }
    }
    return prescriptionMedicationDtoList;
  }*/

/*  public static List<PrescriptionDose> mapPrescriptionDoses(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDose> prescriptionDoseList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionDoseDtoList())) {
      for (PrescriptionDoseDto doseDto : prescriptionDto.getPrescriptionDoseDtoList()) {
        PrescriptionDose diagnosis = mapPrescriptionDose(prescription, prescriptionDto, doseDto);
        prescriptionDoseList.add(diagnosis);
      }
    }
    return prescriptionDoseList;
  }*/

/*  public static List<PrescriptionMedication> mapPrescriptionMedications(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedication> prescriptionMedicationList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionMedicationDtoList())) {
      for (PrescriptionMedicationDto medicationDto : prescriptionDto.getPrescriptionMedicationDtoList()) {
        PrescriptionMedication medication = mapPrescriptionMedication(prescription, prescriptionDto, medicationDto);
        prescriptionMedicationList.add(medication);
      }
    }
    return prescriptionMedicationList;
  }*/
}
