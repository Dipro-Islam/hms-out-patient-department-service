package co.egen.somch.opd.proxy.registration_service.dto;

import co.egen.somch.registration.enums.PatientRelationTypeEnum;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@ToString
public class PatientRegInfoCoDto {

  private String coName;

  @Enumerated(EnumType.STRING)
  private PatientRelationTypeEnum coRelationshipEnumKey;
  private String coRelationshipEnumValue;

  private String coPhoneNumber;
}
