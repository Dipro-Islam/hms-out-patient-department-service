package co.egen.somch.opd.controller.request_dto;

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
public class EhrSearchDto {
  private String patientRegId;
  private List<String> patientRegIdList;
  @Enumerated(EnumType.STRING)
  private List<DiagnosisType> diagnosisTypeList;
  private List<EhrSearchDetailDto> ehrSearchDetailDtoList;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate createdDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate createdDateTo;
}
