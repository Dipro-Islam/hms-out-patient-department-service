package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationRequestDto;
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
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .appointmentDto(Objects.nonNull(prescription.getAppointment()) ?
            prepareAppointmentDto(prescription.getAppointment()) : null)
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
        .prescriptionStatus(prescription.getPrescriptionStatus())
        .manualPrescriptionDate(prescription.getManualPrescriptionDate())
        .placeOfPrescription(prescription.getPlaceOfPrescription())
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
        .createdDate(prescription.getCreatedDate())
        .lastModifiedDate(prescription.getLastModifiedDate())
        .build();
  }

  public static Prescription mapPrescription(PrescriptionDto prescriptionDto) {
    return Prescription.builder()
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
        .referredDoctorId(prescriptionDto.getReferredDoctorId())
        .referredDoctorName(prescriptionDto.getReferredDoctorName())
        .referredDepartmentId(prescriptionDto.getReferredDepartmentId())
        .referredDepartmentName(prescriptionDto.getReferredDepartmentName())
        .referredHospitalId(prescriptionDto.getReferredHospitalId())
        .referredHospitalName(prescriptionDto.getReferredHospitalName())
        .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
        .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
        .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())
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

  public static List<PrescriptionAdvice> mapPrescriptionAdvices(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionAdvice> prescriptionAdviceList = new ArrayList<>();
    for (PrescriptionAdviceDto adviceDto : prescriptionDto.getPrescriptionAdviceDtoList()) {
      PrescriptionAdvice advice = PrescriptionAdvice.builder()
          .prescription(prescription)
          .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
          .adviceId(adviceDto.getAdviceId())
          .adviceName(adviceDto.getAdviceName())
          .build();
      prescriptionAdviceList.add(advice);
    }
    return prescriptionAdviceList;
  }

  public static List<PrescriptionAdviceDto> mapPrescriptionAdviceDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionAdviceDto> prescriptionAdviceDtoList = new ArrayList<>();
    for (PrescriptionAdvice advice : prescription.getPrescriptionAdviceList()) {
      prescriptionAdviceDtoList.add(mapPrescriptionAdviceDto(prescription, prescriptionDto, advice));
    }
    return prescriptionAdviceDtoList;
  }

  public static PrescriptionAdviceDto mapPrescriptionAdviceDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionAdvice advice) {
    return PrescriptionAdviceDto.builder()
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
  }

  public static List<PrescriptionVital> mapPrescriptionVitals(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionVital> prescriptionVitalList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionVitalDtoList())) {
      for (PrescriptionVitalDto vitalDto : prescriptionDto.getPrescriptionVitalDtoList()) {
        PrescriptionVital vital = PrescriptionVital.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(vitalDto.getAdmissionId())
            .heightCm(vitalDto.getHeightCm())
            .heightType(vitalDto.getHeightType())
            .weight(vitalDto.getWeight())
            .temperature(vitalDto.getTemperature())
            .temperatureTime(vitalDto.getTemperatureTime())
            .pulseType(vitalDto.getPulseType())
            .pulse(vitalDto.getPulse())
            .bloodPressureDia(vitalDto.getBloodPressureDia())
            .bloodPressureSys(vitalDto.getBloodPressureSys())
            .bloodPressureTime(vitalDto.getBloodPressureTime())
            .bloodGlucoseValue(vitalDto.getBloodGlucoseValue())
            .bloodGlucoseTime(vitalDto.getBloodGlucoseTime())
            .bloodGlucoseMeasurementUnitId(vitalDto.getBloodGlucoseMeasurementUnitId())
            .bloodGlucoseMeasurementUnitName(vitalDto.getBloodGlucoseMeasurementUnitName())
            .heartRate(vitalDto.getHeartRate())
            .heartRateTime(vitalDto.getHeartRateTime())
            .build();
        prescriptionVitalList.add(vital);
      }
    }
    return prescriptionVitalList;
  }

  public static List<PrescriptionVitalDto> mapPrescriptionVitalDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionVitalDto> prescriptionVitalDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionVitalList())) {
      for (PrescriptionVital vital : prescription.getPrescriptionVitalList()) {
        prescriptionVitalDtoList.add(mapPrescriptionVitalDto(prescription, prescriptionDto, vital));
      }
    }
    return prescriptionVitalDtoList;
  }

  public static PrescriptionVitalDto mapPrescriptionVitalDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionVital vital) {
    return PrescriptionVitalDto.builder()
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
        .bmi(calculateBMI(vital.getHeightCm(), vital.getWeight()))
        .createdDate(vital.getCreatedDate())
        .lastModifiedDate(vital.getLastModifiedDate())
        .build();
  }

  public static List<PrescriptionAllergy> mapPrescriptionAllergys(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionAllergy> prescriptionAllergyList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionAllergyDtoList())) {
      for (PrescriptionAllergyDto allergyDto : prescriptionDto.getPrescriptionAllergyDtoList()) {
        PrescriptionAllergy allergy = PrescriptionAllergy.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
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
        prescriptionAllergyList.add(allergy);
      }
    }
    return prescriptionAllergyList;
  }

  public static List<PrescriptionAllergyDto> mapPrescriptionAllergyDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionAllergyDto> prescriptionAllergyDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionAllergyList())) {
      for (PrescriptionAllergy allergy : prescription.getPrescriptionAllergyList()) {
        prescriptionAllergyDtoList.add(mapPrescriptionAllergyDto(prescription, prescriptionDto, allergy));
      }
    }
    return prescriptionAllergyDtoList;
  }

  public static PrescriptionAllergyDto mapPrescriptionAllergyDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionAllergy allergy) {
    return PrescriptionAllergyDto.builder()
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
  }

  public static List<PrescriptionChiefComplaint> mapPrescriptionChiefComplaints(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionChiefComplaint> prescriptionChiefComplaintList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionChiefComplaintDtoList())) {
      for (PrescriptionChiefComplaintDto chiefComplaintDto : prescriptionDto.getPrescriptionChiefComplaintDtoList()) {
        PrescriptionChiefComplaint chiefComplaint = PrescriptionChiefComplaint.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(chiefComplaintDto.getAdmissionId())
            .chiefComplaintId(chiefComplaintDto.getChiefComplaintId())
            .chiefComplaint(chiefComplaintDto.getChiefComplaint())
            .duration(chiefComplaintDto.getDuration())
            .durationUnitId(chiefComplaintDto.getDurationUnitId())
            .durationUnitName(chiefComplaintDto.getDurationUnitName())
            .build();
        prescriptionChiefComplaintList.add(chiefComplaint);
      }
    }
    return prescriptionChiefComplaintList;
  }

  public static List<PrescriptionChiefComplaintDto> mapPrescriptionChiefComplaintDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionChiefComplaintList())) {
      for (PrescriptionChiefComplaint chiefComplaint : prescription.getPrescriptionChiefComplaintList()) {
        prescriptionChiefComplaintDtoList.add(mapPrescriptionChiefComplaintDto(prescription, prescriptionDto, chiefComplaint));
      }
    }
    return prescriptionChiefComplaintDtoList;
  }

  public static PrescriptionChiefComplaintDto mapPrescriptionChiefComplaintDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionChiefComplaint chiefComplaint) {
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
    return chiefComplaintDto;
  }

  public static List<PrescriptionChronicDisease> mapPrescriptionChronicDiseases(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionChronicDisease> prescriptionChronicDiseaseList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionChronicDiseaseDtoList())) {
      for (PrescriptionChronicDiseaseDto chronicDiseaseDto : prescriptionDto.getPrescriptionChronicDiseaseDtoList()) {
        PrescriptionChronicDisease chronicDisease = PrescriptionChronicDisease.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(chronicDiseaseDto.getAdmissionId())
            .chronicDiseaseId(chronicDiseaseDto.getChronicDiseaseId())
            .chronicDiseaseName(chronicDiseaseDto.getChronicDiseaseName())
            .chronicDiseaseSeverityId(chronicDiseaseDto.getChronicDiseaseSeverityId())
            .chronicDiseaseSeverityName(chronicDiseaseDto.getChronicDiseaseSeverityName())
            .build();
        prescriptionChronicDiseaseList.add(chronicDisease);
      }
    }
    return prescriptionChronicDiseaseList;
  }

  public static List<PrescriptionChronicDiseaseDto> mapPrescriptionChronicDiseaseDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionChronicDiseaseList())) {
      for (PrescriptionChronicDisease chronicDisease : prescription.getPrescriptionChronicDiseaseList()) {
        prescriptionChronicDiseaseDtoList.add(mapPrescriptionChronicDiseaseDto(prescription, prescriptionDto, chronicDisease));
      }
    }
    return prescriptionChronicDiseaseDtoList;
  }

  public static PrescriptionChronicDiseaseDto mapPrescriptionChronicDiseaseDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionChronicDisease chronicDisease) {
    return PrescriptionChronicDiseaseDto.builder()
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
  }

  public static List<PrescriptionDiagnosis> mapPrescriptionDiagnosis(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDiagnosis> prescriptionDiagnosisList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionDiagnosisDtoList())) {
      for (PrescriptionDiagnosisDto diagnosisDto : prescriptionDto.getPrescriptionDiagnosisDtoList()) {
        PrescriptionDiagnosis diagnosis = PrescriptionDiagnosis.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(diagnosisDto.getAdmissionId())
            .diagnosisId(diagnosisDto.getDiagnosisId())
            .diagnosis(diagnosisDto.getDiagnosis())
            .diagnosisType(diagnosisDto.getDiagnosisType())
            .build();
        prescriptionDiagnosisList.add(diagnosis);
      }
    }
    return prescriptionDiagnosisList;
  }

  public static List<PrescriptionDiagnosisDto> mapPrescriptionDiagnosisDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionDiagnosisList())) {
      for (PrescriptionDiagnosis diagnosis : prescription.getPrescriptionDiagnosisList()) {
        prescriptionDiagnosisDtoList.add(mapPrescriptionDiagnosisDto(prescription, prescriptionDto, diagnosis));
      }
    }
    return prescriptionDiagnosisDtoList;
  }

  public static PrescriptionDiagnosisDto mapPrescriptionDiagnosisDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionDiagnosis diagnosis) {
    return PrescriptionDiagnosisDto.builder()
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
  }

  public static List<PrescriptionInvestigation> mapPrescriptionInvestigations(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionInvestigation> prescriptionInvestigationList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionInvestigationDtoList())) {
      for (PrescriptionInvestigationDto investigationDto : prescriptionDto.getPrescriptionInvestigationDtoList()) {
        PrescriptionInvestigation investigation = PrescriptionInvestigation.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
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
        prescriptionInvestigationList.add(investigation);
      }
    }
    return prescriptionInvestigationList;
  }

  public static List<PrescriptionInvestigationDto> mapPrescriptionInvestigationDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionInvestigationList())) {
      for (PrescriptionInvestigation investigation : prescription.getPrescriptionInvestigationList()) {
        prescriptionInvestigationDtoList.add(mapPrescriptionInvestigationDto(prescription, prescriptionDto, investigation));
      }
    }
    return prescriptionInvestigationDtoList;
  }

  public static PrescriptionInvestigationDto mapPrescriptionInvestigationDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionInvestigation investigation) {
    return PrescriptionInvestigationDto.builder()
        .id(investigation.getId())
        .prescriptionId(prescription.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescription.getPrescriptionNcId())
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

  public static List<PrescriptionPastHistory> mapPrescriptionPastHistories(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionPastHistory> prescriptionPastHistoryList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionPastHistoryDtoList())) {
      for (PrescriptionPastHistoryDto pastHistoryDto : prescriptionDto.getPrescriptionPastHistoryDtoList()) {
        PrescriptionPastHistory pastHistory = PrescriptionPastHistory.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(pastHistoryDto.getAdmissionId())
            .pastHistoryId(pastHistoryDto.getPastHistoryId())
            .pastHistory(pastHistoryDto.getPastHistory())
            .duration(pastHistoryDto.getDuration())
            .durationUnitId(pastHistoryDto.getDurationUnitId())
            .durationUnitName(pastHistoryDto.getDurationUnitName())
            .build();
        prescriptionPastHistoryList.add(pastHistory);
      }
    }
    return prescriptionPastHistoryList;
  }

  public static List<PrescriptionPastHistoryDto> mapPrescriptionPastHistoryDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionPastHistoryList())) {
      for (PrescriptionPastHistory pastHistory : prescription.getPrescriptionPastHistoryList()) {
        prescriptionPastHistoryDtoList.add(mapPrescriptionPastHistoryDto(prescription, prescriptionDto, pastHistory));
      }
    }
    return prescriptionPastHistoryDtoList;
  }

  public static PrescriptionPastHistoryDto mapPrescriptionPastHistoryDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionPastHistory pastHistory) {
    return PrescriptionPastHistoryDto.builder()
        .id(pastHistory.getId())
        .prescriptionId(prescription.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescription.getPrescriptionNcId())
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

  public static List<PrescriptionProcedure> mapPrescriptionProcedures(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionProcedure> prescriptionProcedureList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionProcedureDtoList())) {
      for (PrescriptionProcedureDto procedureDto : prescriptionDto.getPrescriptionProcedureDtoList()) {
        PrescriptionProcedure procedure = PrescriptionProcedure.builder()
            .prescription(prescription)
            .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
            .admissionId(procedureDto.getAdmissionId())
            .procedureId(procedureDto.getProcedureId())
            .procedureName(procedureDto.getProcedureName())
            .build();
        prescriptionProcedureList.add(procedure);
      }
    }
    return prescriptionProcedureList;
  }

  public static List<PrescriptionProcedureDto> mapPrescriptionProcedureDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionProcedureDto> prescriptionProcedureDtoList = new ArrayList<>();
    if (Objects.nonNull(prescription.getPrescriptionProcedureList())) {
      for (PrescriptionProcedure procedure : prescription.getPrescriptionProcedureList()) {
        prescriptionProcedureDtoList.add(mapPrescriptionProcedureDto(prescription, prescriptionDto, procedure));
      }
    }
    return prescriptionProcedureDtoList;
  }

  public static PrescriptionProcedureDto mapPrescriptionProcedureDto(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionProcedure procedure) {
    return PrescriptionProcedureDto.builder()
        .id(procedure.getId())
        .prescriptionId(prescription.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescription.getPrescriptionNcId())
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

  public static PrescriptionDose mapPrescriptionDose(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionDoseDto doseDto) {
    return PrescriptionDose.builder()
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(doseDto.getAdmissionId())
        .dosageId(doseDto.getDosageId())
        .dosageName(doseDto.getDosageName())
        .dosageQuantity(doseDto.getDosageQuantity())
        .duration(doseDto.getDuration())
        .durationUnitId(doseDto.getDurationUnitId())
        .durationUnitName(doseDto.getDurationUnitName())
        .itemQuantity(doseDto.getItemQuantity())
        .instructionId(doseDto.getInstructionId())
        .instructionName(doseDto.getInstructionName())
        .strength(doseDto.getStrength())
        .medicineNote(doseDto.getMedicineNote())
        .doseReferenceId(doseDto.getDoseReferenceId())
        .prescriptionMedicationDoseList(mapPrescriptionMedicationDoses(doseDto))
        .build();
  }

  public static PrescriptionMedication mapPrescriptionMedication(Prescription prescription, PrescriptionDto prescriptionDto, PrescriptionMedicationDto medicationDto) {
    return PrescriptionMedication.builder()
        .prescription(prescription)
        .prescriptionId(prescription.getId())
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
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
        .continueIndicator(medicationDto.getContinueIndicator())
        .detailNote(medicationDto.getDetailNote())
        .medicationSequence(medicationDto.getMedicationSequence())
        .medicationReferenceId(medicationDto.getMedicationReferenceId())
        .prescriptionMedicationDoseList(mapPrescriptionMedicationDoses(medicationDto))
        .build();
  }

  public static PrescriptionMedicationDose mapPrescriptionMedicationDose(PrescriptionMedication medication, PrescriptionDose dose) {
    return PrescriptionMedicationDose.builder()
        .prescriptionDose(dose)
        .prescriptionDoseId(dose.getId())
        .prescriptionMedication(medication)
        .prescriptionMedicationId(medication.getId())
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
        .continueIndicator(medication.getContinueIndicator())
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

  public static List<PrescriptionMedicationRequestDto> mapPrescriptionMedicationRequestDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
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
  }

  // todo need to check
  public static List<PrescriptionDoseDto> mapPrescriptionDoseDtos(Prescription prescription, PrescriptionDto prescriptionDto) {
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
  }

  public static List<PrescriptionDose> mapPrescriptionDoses(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionDose> prescriptionDoseList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionDoseDtoList())) {
      for (PrescriptionDoseDto doseDto : prescriptionDto.getPrescriptionDoseDtoList()) {
        PrescriptionDose diagnosis = mapPrescriptionDose(prescription, prescriptionDto, doseDto);
        prescriptionDoseList.add(diagnosis);
      }
    }
    return prescriptionDoseList;
  }

  public static List<PrescriptionMedication> mapPrescriptionMedications(Prescription prescription, PrescriptionDto prescriptionDto) {
    List<PrescriptionMedication> prescriptionMedicationList = new ArrayList<>();
    if (Objects.nonNull(prescriptionDto.getPrescriptionMedicationDtoList())) {
      for (PrescriptionMedicationDto medicationDto : prescriptionDto.getPrescriptionMedicationDtoList()) {
        PrescriptionMedication medication = mapPrescriptionMedication(prescription, prescriptionDto, medicationDto);
        prescriptionMedicationList.add(medication);
      }
    }
    return prescriptionMedicationList;
  }
}
