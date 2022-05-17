package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.PrescriptionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionSearchDto implements Searchable {
  private String appointmentId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate prescriptionDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate prescriptionDateTo;
  private String doctorId;
  private String doctorName;
  private String patientId;
  private String patientName;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dobFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dobTo;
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
  private String prescriptionContinueId;
  private Integer referredPrescriptionIndicator;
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
  private String manualPrescriptionDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String manualPrescriptionDateTo;
  private String placeOfPrescription;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private String followupDateTo;
  private Integer followupDays;
  private String followupMeasurementUnit;
  private Integer disposalDuration;
  private String disposalMeasurementUnit;
  private Integer smsSendIndicator;
  private String referredHospitalName;
  private String referredHospitalId;
  private String careOf;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
