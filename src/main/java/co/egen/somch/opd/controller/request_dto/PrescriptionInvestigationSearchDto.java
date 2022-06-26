package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.opd.enums.InvestigationType;
import co.egen.somch.opd.enums.ReportDepartment;
import co.egen.somch.common.enums.opd_service.InvestigationType;
import co.egen.somch.common.enums.opd_service.ReportDepartment;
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

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionInvestigationSearchDto extends SearchDto {
  private String prescriptionId;
  private String prescriptionNcId;
  private String prescribedById;
  private String prescribedByName;
  private String patientId;
  private String patientRegId;
  private String admissionId;
  private String investigationId; //lookup
  private String investigationName; //lookup
  private String investigationFindingId; //lookup
  private String investigationFindingName; //lookup
  private String investigationFindingNote;
  @NonNull
  @Enumerated(EnumType.STRING)
  private InvestigationType investigationType;
  @Enumerated(EnumType.STRING)
  private ReportDepartment reportDepartment;
  private String reportDeliveryStatus;//lookup
  private String reportId;//rediology or pathology report id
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
