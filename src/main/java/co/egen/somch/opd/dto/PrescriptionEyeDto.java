package co.egen.somch.opd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionEyeDto {
  private String id;
  private String prescriptionNcId;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String admissionId;
  private String axisLeftDailyValue;
  private String axisRightDailyValue;
  private String cylinderLensLeftDailyValue;
  private String cylinderLensRightDailyValue;
  private String sphericLensLeftDailyValue;
  private String sphericLensRightDailyValue;
  private String visualAcuityLeftDailyValue;
  private String visualAcuityRightDailyValue;
  private String axisLeftNormalValue;
  private String axisRightNormalValue;
  private String cylinderLensLeftNormalValue;
  private String cylinderLensRightNormalValue;
  private String sphericLensLeftNormalValue;
  private String sphericLensRightNormalValue;
  private String visualAcuityLeftNormalValue;
  private String visualAcuityRightNormalValue;
  private String addLeft;
  private String addRight;
  private Integer indicator;
  private String remarksTxt;
  private String glassType;
  private String usageType;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
