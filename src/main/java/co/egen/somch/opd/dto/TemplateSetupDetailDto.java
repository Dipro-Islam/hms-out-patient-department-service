package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.TemplateSetup;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TemplateSetupDetailDto {
  private String id;
  private String duration;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate followUpDate;
  private String headId;
  private String inReportSerial;
  private String prescriptionData;
  private Integer prescriptionDataType;
  private TemplateSetupDto templateSetupDto;
  private String templateSetupId;
  private String finding;
  private String quantity;
}
