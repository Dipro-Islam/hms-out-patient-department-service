package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.DrugDrugInteractionSearchDto;
import co.egen.somch.opd.entity.QDrugDrugInteraction;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang.StringUtils;

public class DrugDrugInteractionPredicate {
  private static final QDrugDrugInteraction drugDrugInteraction = QDrugDrugInteraction.drugDrugInteraction;

  public static Predicate getDrugDrugInteractionPredicate(DrugDrugInteractionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(drugDrugInteraction.id.eq(searchDto.getId()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemDetailDrugId())) {
      builder.and(drugDrugInteraction.itemDetailDrugId.eq(searchDto.getItemDetailDrugId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDrugName())) {
      builder.and(drugDrugInteraction.drugName.containsIgnoreCase(searchDto.getDrugName()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemDetailInteractDrugId())) {
      builder.and(drugDrugInteraction.itemDetailInteractDrugId.eq(searchDto.getItemDetailInteractDrugId()));
    }
    if (!StringUtils.isEmpty(searchDto.getInteractDrugName())) {
      builder.and(drugDrugInteraction.interactDrugName.containsIgnoreCase(searchDto.getInteractDrugName()));
    }
    if (!StringUtils.isEmpty(searchDto.getInteractionAlertMsg())) {
      builder.and(drugDrugInteraction.interactionAlertMsg.containsIgnoreCase(searchDto.getInteractionAlertMsg()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityInd())) {
      builder.and(drugDrugInteraction.severityInd.containsIgnoreCase(searchDto.getSeverityInd()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityText())) {
      builder.and(drugDrugInteraction.severityText.containsIgnoreCase(searchDto.getSeverityText()));
    }

    builder.and(drugDrugInteraction.enabled.eq(true));
    return builder;
  }
}
