package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PatientDrugDiseasesInteractionSearchDto;
import co.egen.somch.opd.entity.QPatientDrugDiseasesInteraction;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PatientDrugDiseasesInteractionPredicateService {
  private static final QPatientDrugDiseasesInteraction patientDrugDiseasesInteraction = QPatientDrugDiseasesInteraction.patientDrugDiseasesInteraction;

  public static Predicate getPatientDrugDiseasesInteractionPredicate(PatientDrugDiseasesInteractionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(patientDrugDiseasesInteraction.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getIdentifiedDoctor())) {
      builder.and(patientDrugDiseasesInteraction.identifiedDoctor.containsIgnoreCase(searchDto.getIdentifiedDoctor()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(patientDrugDiseasesInteraction.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDrugDiseaseInteractionId())) {
      builder.and(patientDrugDiseasesInteraction.drugDiseaseInteractionId.eq(searchDto.getDrugDiseaseInteractionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemDetailId())) {
      builder.and(patientDrugDiseasesInteraction.itemDetailId.eq(searchDto.getItemDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDrugName())) {
      builder.and(patientDrugDiseasesInteraction.drugName.containsIgnoreCase(searchDto.getDrugName()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(patientDrugDiseasesInteraction.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDiseasesName())) {
      builder.and(patientDrugDiseasesInteraction.diseasesName.containsIgnoreCase(searchDto.getDiseasesName()));
    }
    if (!StringUtils.isEmpty(searchDto.getInteractionAlertMessage())) {
      builder.and(patientDrugDiseasesInteraction.interactionAlertMessage.containsIgnoreCase(searchDto.getInteractionAlertMessage()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityIndicator())) {
      builder.and(patientDrugDiseasesInteraction.severityIndicator.containsIgnoreCase(searchDto.getSeverityIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityText())) {
      builder.and(patientDrugDiseasesInteraction.severityText.containsIgnoreCase(searchDto.getSeverityText()));
    }
    if (Objects.nonNull(searchDto.getDateOfDrugDiseaseFrom()) && Objects.nonNull(searchDto.getDateOfDrugDiseaseTo())) {
      builder.and(patientDrugDiseasesInteraction.dateOfDrugDisease.between(searchDto.getDateOfDrugDiseaseFrom(), searchDto.getDateOfDrugDiseaseTo()));
    }

    builder.and(patientDrugDiseasesInteraction.enabled.eq(true));
    return builder;
  }
}
