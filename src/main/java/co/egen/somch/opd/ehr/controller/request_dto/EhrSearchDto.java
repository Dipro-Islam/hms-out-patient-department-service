package co.egen.somch.opd.ehr.controller.request_dto;

import co.egen.somch.common.enums.opd_service.DiagnosisType;
import co.egen.somch.opd.controller.request_dto.EhrSearchDetailDto;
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

  @Enumerated(EnumType.STRING)
  private List<DiagnosisType> diagnosisTypeList;

  private List<EhrSearchDetailDto> ehrSearchDetailDtoList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate toDate;
}
