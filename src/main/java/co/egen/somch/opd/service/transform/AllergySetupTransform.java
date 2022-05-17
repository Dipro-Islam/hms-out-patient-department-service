package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.entity.AllergySetup;

public class AllergySetupTransform {
  public static AllergySetupDto prepareAllergySetupResponse(AllergySetup allergySetup, AllergySetupDto allergySetupDto) { //todo builder
    return allergySetupDto
        .setId(allergySetup.getId())
        .setName(allergySetup.getName())
        .setCategoryAllergy(allergySetup.getCategoryAllergy());
  }
}
