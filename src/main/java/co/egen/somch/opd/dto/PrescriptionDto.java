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

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
  private String followupDurationUnitId;
  private String followupDurationUnitName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
