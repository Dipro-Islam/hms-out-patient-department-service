package co.egen.somch.opd.controller.request_dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EhrSearchDto {
  private String patientRegId;
  private List<String> patientRegIdList;
  private List<EhrSearchDetailDto> ehrSearchDetailDtoList;
}
