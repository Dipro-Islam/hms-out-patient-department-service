package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.NonNull;

import javax.persistence.Column;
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
public class PrescriptionDto {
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
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;
  private String genderName;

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

  private String referredDoctorId;
  private String referredDoctorName;
  private String referredDepartmentId;
  private String referredDepartmentName;
  private String referredHospitalId;
  private String referredHospitalName;


  private String disposalId;
  private String disposalName;
  private Integer disposalDuration;
  private String disposalDurationUnitId; //lookup
  private String disposalDurationUnitName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate followupDate;
  private Integer followupDuration;
  private String followupDurationUnitId;
  private String followupDurationUnitName;

  private String familyHistory;
  private String drugHistory;
  private String personalHistory;
  private String travelHistory;

  private String note;


  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime manualPrescriptionDate;
  private String placeOfPrescription;


  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;

  private List<PrescriptionAdviceDto> prescriptionAdviceDtoList;
  private List<PrescriptionEyeDto> prescriptionEyeDtoList;//na
  private List<PrescriptionVitalDto> prescriptionVitalDtoList;
  private List<PrescriptionAllergyDto> prescriptionAllergyDtoList;
  private List<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList;
  private List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList;
  private List<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList;
  private List<PrescriptionDoseDto> prescriptionDoseDtoList;//na
  private List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList;
  private List<PrescriptionMedicationDto> prescriptionMedicationDtoList;//na
  private List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList;
  private List<PrescriptionProcedureDto> prescriptionProcedureDtoList;

  private List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList;


}
