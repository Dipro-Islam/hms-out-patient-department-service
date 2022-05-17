package co.egen.somch.opd.controller.request_dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientDrugDiseasesInteractionSearchDto implements Searchable {
  private String patientId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dateOfDrugDiseaseFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dateOfDrugDiseaseTo;
  private String identifiedDoctor;
  private String prescriptionId;
  private String drugDiseaseInteractionId;
  private String itemDetailId;
  private String drugName;
  private String opdLookupDetailId;
  private String diseasesName;
  private String severityText;
  private String interactionAlertMessage;
  private String severityIndicator;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
