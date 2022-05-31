package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.entity.AllergySetup;

public class AllergySetupTransform {
  public static AllergySetupDto prepareAllergySetupResponse(AllergySetup allergySetup, AllergySetupDto.AllergySetupDtoBuilder builderDto) {
    return builderDto
        .id(allergySetup.getId())
        .name(allergySetup.getName())
        .categoryAllergy(allergySetup.getCategoryAllergy())
        .createdDate(allergySetup.getCreatedDate())
        .lastModifiedDate(allergySetup.getLastModifiedDate())
        .build();
  }
}
