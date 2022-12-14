package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDetailDto;
import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import co.egen.somch.common.utill.DateUtility;
import co.egen.somch.opd.dto.report.PrescriptionReportDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.Prescription;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.AgeUtil.AGE_SHORT_FORMATTER;
import static co.egen.somch.common.utill.AgeUtil.getAge;
import static co.egen.somch.common.utill.DateUtility.getDate;
import static co.egen.somch.common.utill.DateUtility.today;
import static co.egen.somch.opd.service.transform.AppointmentTransform.prepareAppointmentDto;
//import static co.egen.somch.opd.service.transform.PrescriptionDentalClinicalFindingTransform.mapPrescriptionDentalClinicalFindingDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionDentalTreatmentPlanTransform.mapPrescriptionDentalTreatmentPlanDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEyeDto;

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

            .prescriptionStatus(prescription.getPrescriptionStatus())
            .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
            .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
            .manualPrescriptionDate(prescription.getManualPrescriptionDate())
            .placeOfPrescription(prescription.getPlaceOfPrescription())

            .clinicalId(prescription.getClinicalId())
            .clinicalName(prescription.getClinicalName())
            .medicoLegalId(prescription.getMedicoLegalId())
            .medicoLegalName(prescription.getMedicoLegalName())
            .deathId(prescription.getDeathId())
            .deathName(prescription.getDeathName())
            .policeCaseFlag(prescription.getPoliceCaseFlag())
            .policeCaseNcId(prescription.getPoliceCaseNcId())
            .policeCaseReason(prescription.getPoliceCaseReason())

            .createdDate(prescription.getCreatedDate())
            .lastModifiedDate(prescription.getLastModifiedDate())
            .build();
  }

  public static PrescriptionDto mapPrescriptionWithEyeDto(Prescription prescription) {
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

            .prescriptionStatus(prescription.getPrescriptionStatus())
            .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
            .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
            .manualPrescriptionDate(prescription.getManualPrescriptionDate())
            .placeOfPrescription(prescription.getPlaceOfPrescription())

            .clinicalId(prescription.getClinicalId())
            .clinicalName(prescription.getClinicalName())
            .medicoLegalId(prescription.getMedicoLegalId())
            .medicoLegalName(prescription.getMedicoLegalName())
            .deathId(prescription.getDeathId())
            .deathName(prescription.getDeathName())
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
            .patientName(prescription.getPatientName())
            .dob(prescription.getDob())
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

            .prescriptionStatus(prescription.getPrescriptionStatus())
            .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
            .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
            .manualPrescriptionDate(prescription.getManualPrescriptionDate())
            .placeOfPrescription(prescription.getPlaceOfPrescription())

            .clinicalId(prescription.getClinicalId())
            .clinicalName(prescription.getClinicalName())
            .medicoLegalId(prescription.getMedicoLegalId())
            .medicoLegalName(prescription.getMedicoLegalName())
            .deathId(prescription.getDeathId())
            .deathName(prescription.getDeathName())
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
            .patientName(prescription.getPatientName())
            .dob(prescription.getDob())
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

            .prescriptionStatus(prescription.getPrescriptionStatus())
            .prescriptionTypeKey(prescription.getPrescriptionTypeKey())
            .prescriptionTypeValue(prescription.getPrescriptionTypeValue())
            .manualPrescriptionDate(prescription.getManualPrescriptionDate())
            .placeOfPrescription(prescription.getPlaceOfPrescription())

            .clinicalId(prescription.getClinicalId())
            .clinicalName(prescription.getClinicalName())
            .medicoLegalId(prescription.getMedicoLegalId())
            .medicoLegalName(prescription.getMedicoLegalName())
            .deathId(prescription.getDeathId())
            .deathName(prescription.getDeathName())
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
            .appointment(new Appointment(prescriptionDto.getAppointmentId()))
            .appointmentNcId(prescriptionDto.getAppointmentNcId())
            .prescriptionDate(prescriptionDto.getPrescriptionDate())
            .prescribedById(prescriptionDto.getPrescribedById())
            .prescribedByName(prescriptionDto.getPrescribedByName())
            .patientId(prescriptionDto.getPatientId())
            .patientRegId(prescriptionDto.getPatientRegId())
            .patientName(prescriptionDto.getPatientName())
            .dob(prescriptionDto.getDob())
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

            .prescriptionStatus(prescriptionDto.getPrescriptionStatus())
            .prescriptionTypeKey(prescriptionDto.getPrescriptionTypeKey())
            .prescriptionTypeValue(prescriptionDto.getPrescriptionTypeValue())
            .manualPrescriptionDate(prescriptionDto.getManualPrescriptionDate())
            .placeOfPrescription(prescriptionDto.getPlaceOfPrescription())

            .clinicalId(prescriptionDto.getClinicalId())
            .clinicalName(prescriptionDto.getClinicalName())
            .medicoLegalId(prescriptionDto.getMedicoLegalId())
            .medicoLegalName(prescriptionDto.getMedicoLegalName())
            .deathId(prescriptionDto.getDeathId())
            .deathName(prescriptionDto.getDeathName())
            .policeCaseFlag(prescriptionDto.getPoliceCaseFlag())
            .policeCaseNcId(prescriptionDto.getPoliceCaseNcId())
            .policeCaseReason(prescriptionDto.getPoliceCaseReason())
            .build();
  }

  public static void mapPrescription(Prescription prescription, PrescriptionDto prescriptionDto) {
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
    prescription.setClinicalId(prescriptionDto.getClinicalId());
    prescription.setClinicalName(prescriptionDto.getClinicalName());
    prescription.setMedicoLegalId(prescriptionDto.getMedicoLegalId());
    prescription.setMedicoLegalName(prescriptionDto.getMedicoLegalName());
    prescription.setDeathId(prescriptionDto.getDeathId());
    prescription.setDeathName(prescriptionDto.getDeathName());
    prescription.setPoliceCaseFlag(prescriptionDto.getPoliceCaseFlag());
    prescription.setPoliceCaseReason(prescriptionDto.getPoliceCaseReason());
  }



  public static MedicineDeliveryDto toMedicineDeliveryDtoWithMedicineDeliveryDetailDto(Prescription prescription,PrescriptionDto prescriptionDto){

    var medicineDeliveryDetailDtoList= prescriptionDto.getPrescriptionTreatmentDtoList()
      .parallelStream().map((e) -> PrescriptionTreatmentTransform.toMedicineDeliveryDetailDto(prescription,e)).collect(Collectors.toList());

    return new MedicineDeliveryDto()
      .setDeliveryDate(LocalDateTime.now())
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

  public static PrescriptionReportDto toPrescriptionReportDto(Prescription prescription) {
    var reportDto = new PrescriptionReportDto();
    BeanUtils.copyProperties(prescription, reportDto);
    reportDto.setPrescriptionDate(prescription.getPrescriptionDate().toLocalDate());
    reportDto.setPrescriptionFormattedDate(DateUtility
        .getStringFromDateTime(prescription.getPrescriptionDate(), "dd/MM/yyyy"));
    reportDto.setAge(getAge(getDate(prescription.getDob().toString()), today(), AGE_SHORT_FORMATTER));
    reportDto.setDeathName(!StringUtils.isEmpty(prescription.getDeathName()) ? "Death": "");
    return reportDto;
  }

  public static List<PrescriptionReportDto> toPrescriptionReportDtoList(List<Prescription> prescriptionList) {
    return prescriptionList.stream()
        .map(itm-> toPrescriptionReportDto(itm))
        .collect(Collectors.toList());
  }

}
