package co.egen.somch.opd.controller.request_dto;

import lombok.*;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionTemplateSearchDto extends SearchDto {
  private String prescriptionTemplateNcId;
  private String templateLink;
  private String name;
  private String templateType;
  private String doctorId;
  private String departmentId;
  private String doctorRoomLogId;
  private Boolean ipdIndicator;
  private String dentalTreatment;
  private Boolean dischargeIndicator;
  private Boolean otNoteIndicator;
  private String dischargeNote;
  private String preOtNote;
  private String postOtNote;
  private Boolean globalIndicator;
}
