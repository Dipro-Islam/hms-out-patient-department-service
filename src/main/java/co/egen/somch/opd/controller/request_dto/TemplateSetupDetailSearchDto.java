package co.egen.somch.opd.controller.request_dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TemplateSetupDetailSearchDto extends SearchDto {
  private String duration;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate followUpDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate followUpDateTo;
  private String headId;
  private String inReportSerial;
  private String prescriptionData;
  private Integer prescriptionDataType;
  private String templateSetupId;
  private String finding;
  private String quantity;
}
