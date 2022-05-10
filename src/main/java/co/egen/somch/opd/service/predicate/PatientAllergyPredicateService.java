package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PatientAllergySearchDto;
import co.egen.somch.opd.entity.QPatientAllergy;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PatientAllergyPredicateService {
  private static final QPatientAllergy patientAllergy = QPatientAllergy.patientAllergy;

  public static Predicate getPatientAllergyPredicate(PatientAllergySearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(patientAllergy.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(patientAllergy.doctorId.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(patientAllergy.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergySetupId())) {
      builder.and(patientAllergy.allergySetupId.eq(searchDto.getAllergySetupId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergyName())) {
      builder.and(patientAllergy.allergyName.containsIgnoreCase(searchDto.getAllergyName()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergySeverityId())) {
      builder.and(patientAllergy.allergySeverityId.eq(searchDto.getAllergySeverityId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergySeverityText())) {
      builder.and(patientAllergy.allergySeverityText.containsIgnoreCase(searchDto.getAllergySeverityText()));
    }
    if (!StringUtils.isEmpty(searchDto.getSeverityText())) {
      builder.and(patientAllergy.severityText.containsIgnoreCase(searchDto.getSeverityText()));
    }
    if (!StringUtils.isEmpty(searchDto.getRemarks())) {
      builder.and(patientAllergy.remarks.containsIgnoreCase(searchDto.getRemarks()));
    }
    if (Objects.nonNull(searchDto.getAllergyFromDate()) && Objects.nonNull(searchDto.getAllergyToDate())) {
      builder.and(patientAllergy.allergyDate.between(searchDto.getAllergyFromDate(), searchDto.getAllergyToDate()));
    }

    builder.and(patientAllergy.enabled.eq(true));
    return builder;
  }
}
