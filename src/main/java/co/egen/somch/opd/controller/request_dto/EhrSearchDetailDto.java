package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.RequestedPrescriptionDetailEnum;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EhrSearchDetailDto {
  private RequestedPrescriptionDetailEnum requestedDetail;
  private Integer page;
  private Integer size;
}
