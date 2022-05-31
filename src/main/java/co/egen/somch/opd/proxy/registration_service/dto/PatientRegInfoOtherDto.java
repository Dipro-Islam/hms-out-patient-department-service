package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class PatientRegInfoOtherDto {

  private String nationalityId;
  private String nationalityName;
  private String religionId;
  private String religionName;
  private String occupationId;
  private String occupationName;
  private String identityMark;


}
