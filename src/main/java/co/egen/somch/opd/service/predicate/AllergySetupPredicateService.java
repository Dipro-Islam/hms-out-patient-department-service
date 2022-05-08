package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.AllergySetupSearchDto;
import co.egen.somch.opd.entity.QAllergySetup;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang.StringUtils;

public class AllergySetupPredicateService {
  private static final QAllergySetup allergySetup = QAllergySetup.allergySetup;

  public static Predicate getAllergySetupPredicate(AllergySetupSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(allergySetup.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getName())) {
      builder.and(allergySetup.name.containsIgnoreCase(searchDto.getName()));
    }
    if (!StringUtils.isEmpty(searchDto.getCategoryAllergy())) {
      builder.and(allergySetup.categoryAllergy.containsIgnoreCase(searchDto.getCategoryAllergy()));
    }

    builder.and(allergySetup.enabled.eq(true));
    return builder;
  }
}
