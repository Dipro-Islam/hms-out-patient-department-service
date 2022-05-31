package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.opd.dto.*;
import co.egen.somch.opd.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.NonNull;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionResponse {
  private String id;

  @NonNull
  private String prescriptionNcId;

  private AppointmentDto appointmentDto;
  private String appointmentId;
  private String appointmentNcId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime prescriptionDate;

  private String prescribedById;
  private String prescribedByName;
  private String patientId;
  private String patientRegId;
  private String patientName;
  private String departmentId;
  private String departmentName;
  private String roomId;
  private String roomName;
  private Integer continueIndicator;
  private PrescriptionDto prescriptionContinueDto;
  private String prescriptionContinueId;
  private Integer referredPrescriptionIndicator;
  private PrescriptionDto referredPrescriptionDto;
  private String referredPrescriptionId;
  private String note;
  private String referredDoctorId;
  private String referredDoctorName;
  private String referredDepartmentId;
  private String referredDepartmentName;
  private String referredHospitalId;
  private String referredHospitalName;

  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String manualPrescriptionDate;
  private String placeOfPrescription;
  private String disposal;
  private Integer disposalDuration;
  private String disposalDurationUnitId; //lookup
  private String disposalDurationUnitName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDate;
  private Integer followupDuration;
  private String followupDurationUnitId;
  private String followupDurationUnitName;

  private String familyHistory;
  private String drugHistory;
  private String personalHistory;
  private String travelHistory;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;

  private List<PrescriptionAdviceDto> prescriptionAdviceList;
  private List<PrescriptionEyeDto> prescriptionEyeList;
  private List<PrescriptionVitalDto> prescriptionVitalList;
  private List<PrescriptionAllergyDto> prescriptionAllergyList;
  private List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintList;
  private List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseList;
  private List<PrescriptionDiagnosisDto> prescriptionDiagnosisList;
  private List<PrescriptionDoseDto> prescriptionDoseList;
  private List<PrescriptionInvestigationDto> prescriptionInvestigationList;
  private List<PrescriptionMedicationDto> prescriptionMedicationList;
  private List<PrescriptionPastHistoryDto> prescriptionPastHistoryList;
  private List<PrescriptionProcedureDto> prescriptionProcedureList;
}


/*public static PrescriptionResponse preparePrescriptionResponse(Prescription prescription, PrescriptionResponse.PrescriptionResponseBuilder builderResponse) {
    return builderResponse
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
            PrescriptionTransform.preparePrescriptionDto(prescription.getPrescriptionContinue(), PrescriptionDto.builder()) : null)
        .prescriptionContinueId(prescription.getPrescriptionContinueId())
        .referredPrescriptionIndicator(prescription.getReferredPrescriptionIndicator())
        .referredPrescriptionDto(Objects.nonNull(prescription.getReferredPrescription()) ?
            PrescriptionTransform.preparePrescriptionDto(prescription.getReferredPrescription(), PrescriptionDto.builder()) : null)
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
  }*/