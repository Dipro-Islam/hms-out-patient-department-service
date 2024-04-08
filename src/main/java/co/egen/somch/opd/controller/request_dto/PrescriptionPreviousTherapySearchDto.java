package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;
import lombok.experimental.Accessors;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionPreviousTherapySearchDto extends SearchDto {


  private String id;

  private String prescriptionId;

  private String prescriptionNcId;

  private String userInput;
  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;
  private String therapyFinding;

}
