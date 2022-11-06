package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionAllergySearchDto;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionAllergyPredicateService {
  private static final QPrescriptionAllergy prescriptionAllergy = QPrescriptionAllergy.prescriptionAllergy;

  public static Predicate getPrescriptionAllergyPredicate(PrescriptionAllergySearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionAllergy.prescriptionId.eq(searchDto.getPrescriptionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getUserInput())) {
      builder.and(prescriptionAllergy.userInput.eq(searchDto.getUserInput()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(prescriptionAllergy.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(prescriptionAllergy.opdLookupDetailName.containsIgnoreCase(searchDto.getOpdLookupDetailName()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionAllergy.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(prescriptionAllergy.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(prescriptionAllergy.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(prescriptionAllergy.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(prescriptionAllergy.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(prescriptionAllergy.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionAllergy.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (Objects.nonNull(searchDto.getAllergyDateFrom()) && Objects.nonNull(searchDto.getAllergyDateTo())) {
      builder.and(prescriptionAllergy.allergyDate.between(searchDto.getAllergyDateFrom(), searchDto.getAllergyDateTo()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(prescriptionAllergy.doctorId.eq(searchDto.getDoctorId()));
    }

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(prescriptionAllergy.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergySeverityId())) {
      builder.and(prescriptionAllergy.allergySeverityId.eq(searchDto.getAllergySeverityId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAllergySeverityName())) {
      builder.and(prescriptionAllergy.allergySeverityName.containsIgnoreCase(searchDto.getAllergySeverityName()));
    }
    if (Objects.nonNull(searchDto.getAllergyType())) {
      builder.and(prescriptionAllergy.allergyType.eq(searchDto.getAllergyType()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(prescriptionAllergy.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(prescriptionAllergy.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(prescriptionAllergy.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(prescriptionAllergy.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(prescriptionAllergy.enabled.eq(true));
    return builder;
  }
}
