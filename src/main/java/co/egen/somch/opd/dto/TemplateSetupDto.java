package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TemplateSetupDto {
  private String id;
  private String templateLink;
  private String name;
  private String templateType;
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
