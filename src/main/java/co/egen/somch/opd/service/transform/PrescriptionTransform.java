package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.clinical_service.AdmissionRequestDto;
import co.egen.somch.common.dto.clinical_service.DeathDeclarationInfoDto;
import co.egen.somch.common.dto.clinical_service.DischargeRequestDto;
import co.egen.somch.common.dto.clinical_service.TransferRequestDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.dto.registration_service.DepartmentDto;
import co.egen.somch.common.enums.clinical_service.TransferRequestType;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;
import org.springframework.beans.BeanUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;
import static co.egen.somch.opd.service.transform.PrescriptionDentalTreatmentPlanTransform.mapPrescriptionDentalTreatmentPlanDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEyeDto;
import static co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList;


public class PrescriptionTransform {

  public static PrescriptionDto mapPrescriptionDto(Prescription prescription) {
    return PrescriptionDto.builder()
      .id(prescription.getId())
      .appointmentDto(Objects.nonNull(prescription.getAppointment()) ? prepareAppointmentDto(prescription.getAppointment()) : null)
      .appointmentId(prescription.getAppointmentId())
      .appointmentNcId(prescription.getAppointmentNcId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .prescriptionDate(prescription.getPrescriptionDate())
      .prescribedById(prescription.getPrescribedById())
      .prescribedByName(prescription.getPrescribedByName())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .patientName(prescription.getPatientName())
      .dob(prescription.getDob())
      .genderId(prescription.getGenderId())
      .genderName(prescription.getGenderName())
      .patientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .patientTypeEnumValue(prescription.getPatientTypeEnumValue())
      .departmentId(prescription.getDepartmentId())
      .departmentName(prescription.getDepartmentName())
      .roomId(prescription.getRoomId())
      .roomName(prescription.getRoomName())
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
      .generalExamination(prescription.getGeneralExamination())
      .localExamination(prescription.getLocalExamination())
      .systemicExamination(prescription.getSystemicExamination())
      .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
      .manualPrescriptionDate(prescription.getManualPrescriptionDate())
      .placeOfPrescription(prescription.getPlaceOfPrescription())
      .clinicalId(prescription.getClinicalId())
      .clinicalName(prescription.getClinicalName())
      .medicoLegalId(prescription.getMedicoLegalId())
      .medicoLegalName(prescription.getMedicoLegalName())
      .deathTypeEnumKey(prescription.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescription.getDeathTypeEnumValue())
      .deathAt(prescription.getDeathAt())
      .deathReason(prescription.getDeathReason())
      .policeCaseFlag(prescription.getPoliceCaseFlag())
      .policeCaseId(prescription.getPoliceCaseId())
      .policeCaseNcId(prescription.getPoliceCaseNcId())
      .policeCaseReason(prescription.getPoliceCaseReason())
      .dischargeDoctorId(prescription.getDischargeDoctorId())
      .dischargeDoctorName(prescription.getDischargeDoctorName())
      .dischargeTypeEnumKey(prescription.getDischargeTypeEnumKey())
      .dischargeTypeEnumValue(prescription.getDischargeTypeEnumValue())
      .createdDate(prescription.getCreatedDate())
      .lastModifiedDate(prescription.getLastModifiedDate())
      .admissionRequestDepartmentId(prescription.getAdmissionRequestDepartmentId())
      .admissionRequestDepartmentName(prescription.getAdmissionRequestDepartmentName())
      .admissionRequestWardId(prescription.getAdmissionRequestWardId())
      .admissionRequestWardName(prescription.getAdmissionRequestWardName())
      .lifeStyle(prescription.getLifeStyle())
      .dischargeNote(prescription.getDischargeNote())
      .build();
  }

  public static PrescriptionDto mapPrescriptionWithEyeDto(Prescription prescription) {
    return PrescriptionDto.builder()
      .id(prescription.getId())
      .appointmentDto(Objects.nonNull(prescription.getAppointment()) ? prepareAppointmentDto(prescription.getAppointment()) : null)
      .appointmentId(prescription.getAppointmentId())
      .appointmentNcId(prescription.getAppointmentNcId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .prescriptionDate(prescription.getPrescriptionDate())
      .prescribedById(prescription.getPrescribedById())
      .prescribedByName(prescription.getPrescribedByName())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .patientName(prescription.getPatientName())
      .dob(prescription.getDob())
      .genderId(prescription.getGenderId())
      .genderName(prescription.getGenderName())
      .patientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .patientTypeEnumValue(prescription.getPatientTypeEnumValue())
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

      .generalExamination(prescription.getGeneralExamination())
      .localExamination(prescription.getLocalExamination())
      .systemicExamination(prescription.getSystemicExamination())

      .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
      .manualPrescriptionDate(prescription.getManualPrescriptionDate())
      .placeOfPrescription(prescription.getPlaceOfPrescription())

      .clinicalId(prescription.getClinicalId())
      .clinicalName(prescription.getClinicalName())
      .medicoLegalId(prescription.getMedicoLegalId())
      .medicoLegalName(prescription.getMedicoLegalName())
      .deathTypeEnumKey(prescription.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescription.getDeathTypeEnumValue())
      .deathAt(prescription.getDeathAt())
      .deathReason(prescription.getDeathReason())
      .policeCaseFlag(prescription.getPoliceCaseFlag())
      .policeCaseNcId(prescription.getPoliceCaseNcId())
      .policeCaseReason(prescription.getPoliceCaseReason())
      .prescriptionEyeDto(mapPrescriptionEyeDto(prescription.getPrescriptionEye()))
      .createdDate(prescription.getCreatedDate())
      .lastModifiedDate(prescription.getLastModifiedDate())
      .build();
  }

  public static PrescriptionDto mapPrescriptionWithDentalClinicalFindingDto(Prescription prescription) {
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
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .patientName(prescription.getPatientName())
      .dob(prescription.getDob())
      .genderId(prescription.getGenderId())
      .genderName(prescription.getGenderName())
      .patientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .patientTypeEnumValue(prescription.getPatientTypeEnumValue())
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

      .generalExamination(prescription.getGeneralExamination())
      .localExamination(prescription.getLocalExamination())
      .systemicExamination(prescription.getSystemicExamination())

      .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
      .manualPrescriptionDate(prescription.getManualPrescriptionDate())
      .placeOfPrescription(prescription.getPlaceOfPrescription())

      .clinicalId(prescription.getClinicalId())
      .clinicalName(prescription.getClinicalName())
      .medicoLegalId(prescription.getMedicoLegalId())
      .medicoLegalName(prescription.getMedicoLegalName())
      .deathTypeEnumKey(prescription.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescription.getDeathTypeEnumValue())
      .deathAt(prescription.getDeathAt())
      .deathReason(prescription.getDeathReason())
      .policeCaseFlag(prescription.getPoliceCaseFlag())
      .policeCaseNcId(prescription.getPoliceCaseNcId())
      .policeCaseReason(prescription.getPoliceCaseReason())
      //.prescriptionDentalClinicalFindingDtoList(mapPrescriptionDentalClinicalFindingDtoList(prescription.getPrescriptionDentalClinicalFindingList()))
      .prescriptionDentalTreatmentPlanDtoList(mapPrescriptionDentalTreatmentPlanDtoList(prescription.getPrescriptionDentalTreatmentPlanList()))
      .createdDate(prescription.getCreatedDate())
      .lastModifiedDate(prescription.getLastModifiedDate())
      .build();
  }

  public static PrescriptionDto mapPrescriptionWithDentalTreatmentPlanDto(Prescription prescription) {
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
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .patientName(prescription.getPatientName())
      .dob(prescription.getDob())
      .genderId(prescription.getGenderId())
      .genderName(prescription.getGenderName())
      .patientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .patientTypeEnumValue(prescription.getPatientTypeEnumValue())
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

      .generalExamination(prescription.getGeneralExamination())
      .localExamination(prescription.getLocalExamination())
      .systemicExamination(prescription.getSystemicExamination())

      .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
      .manualPrescriptionDate(prescription.getManualPrescriptionDate())
      .placeOfPrescription(prescription.getPlaceOfPrescription())

      .clinicalId(prescription.getClinicalId())
      .clinicalName(prescription.getClinicalName())
      .medicoLegalId(prescription.getMedicoLegalId())
      .medicoLegalName(prescription.getMedicoLegalName())
      .deathTypeEnumKey(prescription.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescription.getDeathTypeEnumValue())
      .deathAt(prescription.getDeathAt())
      .deathReason(prescription.getDeathReason())
      .policeCaseFlag(prescription.getPoliceCaseFlag())
      .policeCaseNcId(prescription.getPoliceCaseNcId())
      .policeCaseReason(prescription.getPoliceCaseReason())
      .prescriptionDentalTreatmentPlanDtoList(mapPrescriptionDentalTreatmentPlanDtoList(prescription.getPrescriptionDentalTreatmentPlanList()))
      .createdDate(prescription.getCreatedDate())
      .lastModifiedDate(prescription.getLastModifiedDate())
      .build();
  }

  public static Prescription mapPrescription(PrescriptionDto prescriptionDto) {
    return Prescription.builder()
      .id(prescriptionDto.getId())
      .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
      .appointment(Objects.nonNull(prescriptionDto.getAppointmentDto()) ? new Appointment(prescriptionDto.getAppointmentDto().getId()) : null)
      .appointmentNcId(prescriptionDto.getAppointmentNcId())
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
      .patientTypeEnumKey(prescriptionDto.getPatientTypeEnumKey())
      .patientTypeEnumValue(prescriptionDto.getPatientTypeEnumValue())
      .departmentId(prescriptionDto.getDepartmentId())
      .departmentName(prescriptionDto.getDepartmentName())
      .roomId(prescriptionDto.getRoomId())
      .roomName(prescriptionDto.getRoomName())
      //.continueIndicator(prescriptionDto.getContinueIndicator())
      //.prescriptionContinue(prescriptionDto.getPrescriptionContinueDto() != null ? new Prescription(prescriptionDto.getPrescriptionContinueDto().getId()) : null)
      //.referredPrescriptionIndicator(prescriptionDto.getReferredPrescriptionIndicator())
      //.referredPrescription(prescriptionDto.getReferredPrescriptionDto() != null ? new Prescription(prescriptionDto.getReferredPrescriptionDto().getId()) : null)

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

      .generalExamination(prescriptionDto.getGeneralExamination())
      .localExamination(prescriptionDto.getLocalExamination())
      .systemicExamination(prescriptionDto.getSystemicExamination())

      .prescriptionTypeKey(prescriptionDto.getPrescriptionTypeKey())
      .prescriptionTypeValue(prescriptionDto.getPrescriptionTypeValue())
      .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
      .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())

      .clinicalId(prescriptionDto.getClinicalId())
      .clinicalName(prescriptionDto.getClinicalName())
      .medicoLegalId(prescriptionDto.getMedicoLegalId())
      .medicoLegalName(prescriptionDto.getMedicoLegalName())
      .deathTypeEnumKey(prescriptionDto.getDeathTypeEnumKey())
      .deathTypeEnumValue(prescriptionDto.getDeathTypeEnumValue())
      .deathAt(prescriptionDto.getDeathAt())
      .deathReason(prescriptionDto.getDeathReason())
      .policeCaseFlag(prescriptionDto.getPoliceCaseFlag())
      .policeCaseNcId(prescriptionDto.getPoliceCaseNcId())
      .policeCaseReason(prescriptionDto.getPoliceCaseReason())
      .dischargeDoctorId(prescriptionDto.getDischargeDoctorId())
      .dischargeDoctorName(prescriptionDto.getDischargeDoctorName())
      .dischargeTypeEnumKey(prescriptionDto.getDischargeTypeEnumKey())
      .dischargeTypeEnumValue(prescriptionDto.getDischargeTypeEnumValue())
      .admissionRequestDepartmentId(prescriptionDto.getAdmissionRequestDepartmentId())
      .admissionRequestDepartmentName(prescriptionDto.getAdmissionRequestDepartmentName())
      .admissionRequestWardId(prescriptionDto.getAdmissionRequestWardId())
      .admissionRequestWardName(prescriptionDto.getAdmissionRequestWardName())
      .lifeStyle(prescriptionDto.getLifeStyle())
      .dischargeNote(prescriptionDto.getDischargeNote())

      .otRequestDepartmentIdFrom(prescriptionDto.getOtRequestDepartmentIdFrom())
      .otRequestDepartmentNameFrom(prescriptionDto.getOtRequestDepartmentNameFrom())
      .otRequestWardIdFrom(prescriptionDto.getOtRequestWardIdFrom())
      .otRequestWardNameFrom(prescriptionDto.getOtRequestWardNameFrom())
      .otRequestDepartmentIdTo(prescriptionDto.getOtRequestDepartmentIdTo())
      .otRequestDepartmentNameTo(prescriptionDto.getOtRequestDepartmentNameTo())
      .otProposeDate(prescriptionDto.getOtProposeDate())
      .otId(prescriptionDto.getOtId())
      .otName(prescriptionDto.getOtName())
      .onBehalfOfDoctorIdForOtRequest(prescriptionDto.getOnBehalfOfDoctorIdForOtRequest())
      .onBehalfOfDoctorNameForOtRequest(prescriptionDto.getOnBehalfOfDoctorNameForOtRequest())

      .mealPlanId(prescriptionDto.getMealPlanId())
      .mealPlanName(prescriptionDto.getMealPlanName())
      .cateringDietId(prescriptionDto.getCateringDietId())
      .cateringDietName(prescriptionDto.getCateringDietName())
      .cateringDietNumber(prescriptionDto.getCateringDietNumber())
      .remarkForDietRequest(prescriptionDto.getRemarkForDietRequest())
      .build();
  }

  public static void mapPrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
  /*  prescription.setContinueIndicator(prescriptionDto.getContinueIndicator());
    prescription.setPrescriptionContinueId(prescriptionDto.getPrescriptionContinueId());*/
    prescription.setReferredDoctorId(prescriptionDto.getReferredDoctorId());
    prescription.setReferredDoctorName(prescriptionDto.getReferredDoctorName());
    prescription.setReferredDepartmentId(prescriptionDto.getReferredDepartmentId());
    prescription.setReferredDepartmentName(prescriptionDto.getReferredDepartmentName());
    prescription.setReferredHospitalId(prescriptionDto.getReferredHospitalId());
    prescription.setReferredHospitalName(prescriptionDto.getReferredHospitalName());
    prescription.setPrescriptionTypeKey(prescriptionDto.getPrescriptionTypeKey());
    prescription.setPrescriptionTypeValue(prescriptionDto.getPrescriptionTypeValue());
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
    prescription.setGeneralExamination(prescriptionDto.getGeneralExamination());
    prescription.setLocalExamination(prescriptionDto.getLocalExamination());
    prescription.setSystemicExamination(prescriptionDto.getSystemicExamination());
    prescription.setClinicalId(prescriptionDto.getClinicalId());
    prescription.setClinicalName(prescriptionDto.getClinicalName());
    prescription.setMedicoLegalId(prescriptionDto.getMedicoLegalId());
    prescription.setMedicoLegalName(prescriptionDto.getMedicoLegalName());
    prescription.setDeathTypeEnumKey(prescriptionDto.getDeathTypeEnumKey());
    prescription.setDeathTypeEnumValue(prescriptionDto.getDeathTypeEnumValue());
    prescription.setDeathAt(prescriptionDto.getDeathAt());
    prescription.setDeathReason(prescriptionDto.getDeathReason());
    prescription.setPoliceCaseFlag(prescriptionDto.getPoliceCaseFlag());
    prescription.setPoliceCaseReason(prescriptionDto.getPoliceCaseReason());
    prescription.setDischargeDoctorId(prescriptionDto.getDischargeDoctorId());
    prescription.setDischargeDoctorName(prescriptionDto.getDischargeDoctorName());
    prescription.setDischargeTypeEnumKey(prescriptionDto.getDischargeTypeEnumKey());
    prescription.setDischargeTypeEnumValue(prescriptionDto.getDischargeTypeEnumValue());
    prescription.setAdmissionRequestDepartmentId(prescriptionDto.getAdmissionRequestDepartmentId());
    prescription.setAdmissionRequestDepartmentName(prescriptionDto.getAdmissionRequestDepartmentName());
    prescription.setAdmissionRequestWardId(prescriptionDto.getAdmissionRequestWardId());
    prescription.setAdmissionRequestWardName(prescriptionDto.getAdmissionRequestWardName());
    prescription.setLifeStyle(prescriptionDto.getLifeStyle());
    prescription.setDischargeNote(prescriptionDto.getDischargeNote());
  }

  public static MedicineDeliveryDto toMedicineDeliveryDtoWithMedicineDeliveryDetailDto(Prescription prescription, PrescriptionDto prescriptionDto) {

    var medicineDeliveryDetailDtoList = prescriptionDto.getPrescriptionTreatmentDtoList()
      .parallelStream().map((e) -> PrescriptionTreatmentTransform.toMedicineDeliveryDetailDto(prescription, e)).collect(Collectors.toList());

    return new MedicineDeliveryDto()
      .setDeliveryDate(LocalDateTime.now())
      .setPrescribedById(prescription.getPrescribedById())
      .setPrescribedByName(prescription.getPrescribedByName())
      .setPrescriptionId(prescription.getId())
      .setPrescriptionNcId(prescription.getPrescriptionNcId())
      .setPrescriptionDate(prescription.getPrescriptionDate())
      .setPatientId(prescription.getPatientId())
      .setPatientNcId(prescription.getPatientRegId())
      .setPatientName(prescription.getPatientName())
      .setPatientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .setPatientTypeEnumValue(prescription.getPatientTypeEnumValue())
      .setMedicineDeliveryDetailDtoList(medicineDeliveryDetailDtoList);

  }

  public static PrescriptionDto mapPrescriptionWithTreatmentDto(Prescription prescription) {
    var prescriptionDto = new PrescriptionDto();
    BeanUtils.copyProperties(prescription, prescriptionDto);
    prescriptionDto.setPrescriptionTreatmentDtoList((toPrescriptionTreatmentDtoList(prescription.getPrescriptionTreatmentList())));
    return prescriptionDto;
  }

/*  public static Prescription mapPrescriptionWithTreatment(PrescriptionDto prescriptionDto) {
    var prescription = new Prescription();
    BeanUtils.copyProperties(prescriptionDto,prescription);
    prescription.setPrescriptionTreatmentList((toPrescriptionTreatmentList(prescriptionDto.getPrescriptionTreatmentDtoList())));
    return prescription;
  }*/

  public static AdmissionRequestDto toAdmissionRequestDto(Prescription prescription, PrescriptionDto prescriptionDto) {
    return new AdmissionRequestDto()
      .setPatientName(prescriptionDto.getPatientName())
      .setPatientId(prescriptionDto.getPatientId())
      .setPatientRegId(prescriptionDto.getPatientRegId())
      .setDob(prescriptionDto.getDob())
      .setGenderId(prescriptionDto.getGenderId())
      .setGenderName(prescriptionDto.getGenderName())
      //  .setMobileNumber(prescriptionDto.getMo())
      .setPrescriptionId(prescription.getId())
      .setPrescriptionNcId(prescription.getPrescriptionNcId())
      .setDepartmentIdFrom(prescriptionDto.getDepartmentId())
      .setDepartmentNameFrom(prescriptionDto.getDepartmentName())
      .setDepartmentIdTo(prescriptionDto.getAdmissionRequestDepartmentId())
      .setDepartmentNameTo(prescriptionDto.getAdmissionRequestDepartmentName())
      .setWardId(prescriptionDto.getAdmissionRequestWardId())
      .setWardName(prescriptionDto.getAdmissionRequestWardName())
      .setPatientTypeEnumKey(prescription.getPatientTypeEnumKey())
      .setPatientTypeEnumValue(prescription.getPatientTypeEnumValue())
      .setPrescriptionTypeKey(prescription.getPrescriptionTypeKey())
      .setPrescriptionTypeValue(prescription.getPrescriptionTypeValue())
      .setPoliceCaseNcId(prescription.getPoliceCaseNcId())
      .setPoliceCaseReason(prescription.getPoliceCaseReason())
      .setRequestedById(prescription.getPrescribedById())
      .setRequestedByName(prescription.getPrescribedByName())
      .setEnabled(true);
  }

  public static TransferRequestDto toTransferRequestDto(Prescription prescription, PrescriptionDto prescriptionDto, List<DepartmentDto> departmentDtoList) {
    var transferRequestDto = new TransferRequestDto()
      .setPatientName(prescriptionDto.getPatientName())
      .setPatientId(prescriptionDto.getPatientId())
      .setPatientRegId(prescriptionDto.getPatientRegId())
      .setPatientAdmissionInfoId(prescriptionDto.getAdmissionId())
      .setAdmissionNcId(prescription.getAdmissionNcId())
      .setDob(prescriptionDto.getDob())
      .setPrescriptionId(prescription.getId())
      .setPrescriptionNcId(prescription.getPrescriptionNcId())
      .setDepartmentIdTo(prescriptionDto.getIpdTransferRequestDepartmentIdTo())
      .setDepartmentNameTo(prescriptionDto.getIpdTransferRequestDepartmentNameTo())
      .setWardIdTo(prescriptionDto.getIpdTransferRequestWardIdTo())
      .setWardNameTo(prescriptionDto.getIpdTransferRequestWardNameTo())
      //requestDateTime
      .setTransferRequestById(prescription.getPrescribedById())
      .setTransferRequestByName(prescription.getPrescribedByName())
      .setTransferRequestAt(prescription.getCreatedDate())
      .setEnabled(true);


    Optional<DepartmentDto> fromDeptOp = departmentDtoList.stream().filter(dept -> dept.getId().equals(prescriptionDto.getDepartmentId())).findFirst();
    Optional<DepartmentDto> toDeptOP = departmentDtoList.stream().filter(dept -> dept.getId().equals(prescriptionDto.getIpdTransferRequestDepartmentIdTo())).findFirst();

    if (fromDeptOp.isPresent() && Objects.nonNull(fromDeptOp.get().getEmergency()) && fromDeptOp.get().getEmergency().equals(true)) {
      if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getIpd()) && toDeptOP.get().getIpd().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.EMERGENCY_TO_IPD);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.EMERGENCY_TO_IPD.getValue());
      } else if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getGynecology()) && toDeptOP.get().getGynecology().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.EMERGENCY_TO_LABOR_ROOM);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.EMERGENCY_TO_LABOR_ROOM.getValue());
      } else {
        throw new UserInformException("Requested from Emergency, but Transfer to Department is not matched");
      }
    } else if (fromDeptOp.isPresent() && Objects.nonNull(fromDeptOp.get().getIpd()) && fromDeptOp.get().getIpd().equals(true)) {
      if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getIpd()) && toDeptOP.get().getIpd().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.IPD_TO_IPD);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.IPD_TO_IPD.getValue());
      } else if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getGynecology()) && toDeptOP.get().getGynecology().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.IPD_TO_LABOR_ROOM);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.IPD_TO_LABOR_ROOM.getValue());
      } else {
        throw new UserInformException("Requested from IPD, but Transfer to Department is not matched");
      }
    } else if (fromDeptOp.isPresent() && Objects.nonNull(fromDeptOp.get().getIcu()) && fromDeptOp.get().getIcu().equals(true)) {
      if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getIpd()) && toDeptOP.get().getIpd().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.ICU_TO_IPD);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.ICU_TO_IPD.getValue());
      } else if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getGynecology()) && toDeptOP.get().getGynecology().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.ICU_TO_LABOR_ROOM);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.ICU_TO_LABOR_ROOM.getValue());
      }else {
        throw new UserInformException("Requested from ICU, but Transfer to Department is not matched");
      }
    } else if (fromDeptOp.isPresent() && Objects.nonNull(fromDeptOp.get().getGynecology()) && fromDeptOp.get().getGynecology().equals(true)) {
      if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getIpd()) && toDeptOP.get().getIpd().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.LABOR_ROOM_TO_IPD);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.LABOR_ROOM_TO_IPD.getValue());
      } else if (toDeptOP.isPresent() && Objects.nonNull(toDeptOP.get().getGynecology()) && toDeptOP.get().getGynecology().equals(true)) {
        transferRequestDto.setTransferRequestTypeKey(TransferRequestType.LABOR_ROOM_TO_LABOR_ROOM);
        transferRequestDto.setTransferRequestTypeValue(TransferRequestType.LABOR_ROOM_TO_LABOR_ROOM.getValue());
      }else {
        throw new UserInformException("Requested from Labor Room, but Transfer to Department is not matched");
      }
    }else {
      throw new UserInformException("Requested from Department is not matched");
    }
    return transferRequestDto;
  }

  public static DischargeRequestDto toDischargeRequestDto(Prescription prescription, PrescriptionDto prescriptionDto) {
    return new DischargeRequestDto()
      .setPatientName(prescriptionDto.getPatientName())
      .setPatientId(prescription.getPatientId())
      .setPatientRegId(prescriptionDto.getPatientRegId())
      .setPatientAdmissionInfoId(prescriptionDto.getAdmissionId())
      .setDob(prescriptionDto.getDob())
      .setGenderId(prescriptionDto.getGenderId())
      .setGenderName(prescriptionDto.getGenderName())
      .setDischargeTypeEnumKey(prescriptionDto.getDischargeTypeEnumKey())
      .setDischargeTypeEnumValue(prescriptionDto.getDischargeTypeEnumValue())
      .setDischargeNote(prescriptionDto.getDischargeNote())
      .setPrescriptionId(prescription.getId())
      .setPrescriptionNcId(prescription.getPrescriptionNcId())
      .setEnabled(true);
  }

  public static DeathDeclarationInfoDto toDeathDeclarationInfoDto(Prescription prescription) {
    DeathDeclarationInfoDto deathDeclarationInfoDto = new DeathDeclarationInfoDto();
    deathDeclarationInfoDto.setPatientId(prescription.getPatientId());
    deathDeclarationInfoDto.setPatientName(prescription.getPatientName());
    deathDeclarationInfoDto.setPatientRegId(prescription.getPatientRegId());
    deathDeclarationInfoDto.setPatientTypeEnumKey(prescription.getPatientTypeEnumKey());
    deathDeclarationInfoDto.setPatientTypeEnumValue(prescription.getPatientTypeEnumValue());
    deathDeclarationInfoDto.setDob(prescription.getDob());
    deathDeclarationInfoDto.setGenderId(prescription.getGenderId());
    deathDeclarationInfoDto.setGenderName(prescription.getGenderName());
//    deathDeclarationInfoDto.setBloodGroupId(prescription.getBloodGroupId());
//    deathDeclarationInfoDto.setBloodGroupName(prescription.getBloodGroupName());
    deathDeclarationInfoDto.setDepartmentId(prescription.getDepartmentId());
    deathDeclarationInfoDto.setDepartmentName(prescription.getDepartmentName());
    deathDeclarationInfoDto.setDeathReason(prescription.getDeathReason());
    deathDeclarationInfoDto.setDeathAt(prescription.getDeathAt());
    deathDeclarationInfoDto.setDeathTypeEnumKey(prescription.getDeathTypeEnumKey());
    deathDeclarationInfoDto.setDeathTypeEnumValue(prescription.getDeathTypeEnumValue());
    return deathDeclarationInfoDto;
  }
}
