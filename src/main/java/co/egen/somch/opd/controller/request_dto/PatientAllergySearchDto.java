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
public class PatientAllergySearchDto implements Searchable {
  private String patientId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyFromDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyToDate;
  private String doctorId;
  private String prescriptionId;
  private String allergySetupId;
  private String allergyName;
  private String allergySeverityId;
  private String allergySeverityText;
  private String severityText;
  private String remarks;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
