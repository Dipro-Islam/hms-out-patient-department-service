package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.DrugDiseaseInteractionSearchDto;
import co.egen.somch.opd.entity.QDrugDiseaseInteraction;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang.StringUtils;

public class DrugDiseaseInteractionPredicate {
  private static final QDrugDiseaseInteraction drugDiseaseInteraction = QDrugDiseaseInteraction.drugDiseaseInteraction;

  public static Predicate getDrugDiseaseInteractionPredicate(DrugDiseaseInteractionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(drugDiseaseInteraction.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDrugItemId())) {
      builder.and(drugDiseaseInteraction.drugItemId.eq(searchDto.getDrugItemId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDrugName())) {
      builder.and(drugDiseaseInteraction.drugName.containsIgnoreCase(searchDto.getDrugName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDiseaseId())) {
      builder.and(drugDiseaseInteraction.diseaseId.eq(searchDto.getDiseaseId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDiseaseName())) {
      builder.and(drugDiseaseInteraction.diseaseName.containsIgnoreCase(searchDto.getDiseaseName()));
    }
    if (!StringUtils.isEmpty(searchDto.getInteractionAlertMessage())) {
      builder.and(drugDiseaseInteraction.interactionAlertMessage.containsIgnoreCase(searchDto.getInteractionAlertMessage()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityIndicator())) {
      builder.and(drugDiseaseInteraction.severityIndicator.containsIgnoreCase(searchDto.getSeverityIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityText())) {
      builder.and(drugDiseaseInteraction.severityText.containsIgnoreCase(searchDto.getSeverityText()));
    }

    builder.and(drugDiseaseInteraction.enabled.eq(true));
    return builder;
  }
}
