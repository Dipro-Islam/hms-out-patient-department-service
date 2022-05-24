package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.opd.dto.AppointmentDto;
import co.egen.somch.opd.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionResponse {
  private String id;
  private String prescriptionNcId;
  private AppointmentDto appointmentDto;
  private String appointmentId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDateTime prescriptionDate;
  private String doctorId;
  private String doctorName;
  private String patientId;
  private String patientName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;
  private String gender;
  private String departmentId;
  private String departmentName;
  private Integer ipdIndicator;
  private String roomName;
  private String roomId;
  private String admissionId;
  private String bedId;
  private String bedName;
  private String wardName;
  private String wardId;
  private Integer continueIndicator;
  private PrescriptionResponse prescriptionContinueDto;
  private String prescriptionContinueId;
  private Integer referredPrescriptionIndicator;
  private PrescriptionResponse referredPrescriptionDto;
  private String referredPrescriptionId;
  private String note;
  private String disposal;
  private String referredDoctorId;
  private String referredDoctorName;
  private String referredDepartmentId;
  private String referredDepartmentName;
  private String diagnosis;
  private String chiefComplaints;
  private String medication;
  @Enumerated(EnumType.STRING)
  private PrescriptionStatus prescriptionStatus;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String manualPrescriptionDate;
  private String placeOfPrescription;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDate;
  private Integer followupDays;
  private String followupMeasurementUnit;
  private Integer disposalDuration;
  private String disposalMeasurementUnit;
  private Integer smsSendIndicator;
  private String referredHospitalName;
  private String referredHospitalId;
  private String careOf;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
