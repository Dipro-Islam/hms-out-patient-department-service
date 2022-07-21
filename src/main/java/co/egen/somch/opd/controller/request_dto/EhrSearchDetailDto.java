package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EhrSearchDetailDto {
  private String requestedDetail;
  private Integer page;
  private Integer size;
}
