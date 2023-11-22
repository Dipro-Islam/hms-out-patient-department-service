package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.PrescriptionType;
import lombok.*;
import co.egen.somch.common.dto.SearchDto;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionTemplateSearchDto extends SearchDto {
  private String id;
  private String templateLink;
  private String name;
  private String matchedName;

  @Enumerated(EnumType.STRING)
  private PrescriptionType prescriptionTypeKey;
  private String prescriptionTypeValue;

  private String templateTypeValue;
  private String prescribedById;
  private String prescribedByName;
  private String departmentId;
  private String departmentName;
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
