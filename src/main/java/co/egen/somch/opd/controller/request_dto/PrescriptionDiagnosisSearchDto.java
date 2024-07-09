package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.DiagnosisType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionDiagnosisSearchDto extends SearchDto {

  private LocalDate fromDate;
  private LocalDate toDate;
  private String departmentId;
  private String departmentName;

  private String userInput;

  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;

  private String prescriptionId;
  private String prescriptionNcId;
  private String admissionId;


  private String patientId;
  private String patientRegId;
  private List<String> patientRegIdList;
  @Enumerated(EnumType.STRING)
  private DiagnosisType diagnosisType;
  @Enumerated(EnumType.STRING)
  private List<DiagnosisType> diagnosisTypeList;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate createdDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate createdDateTo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate lastModifiedDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate lastModifiedDateTo;
}
