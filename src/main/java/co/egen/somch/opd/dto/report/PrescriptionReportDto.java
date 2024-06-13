package co.egen.somch.opd.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PrescriptionReportDto {

  private LocalDate prescriptionDate;
  private String prescriptionFormattedDate;
  private String emergencyPatientType;
  private String medicoLegalId; //lookup
  private String medicoLegalName; //lookup
  private String clinicalId; //lookup
  private String clinicalName; //lookup
  private String medicoLegalOrClinicalName;
  private String patientRegId;
  private String patientName;
  private String age;
  private String prescribedById;
  private String prescribedByName;
  private String prescriptionNcId;
  private Boolean isPoliceCase;
  private String policeCaseStatus;
  private String deathName;

}
