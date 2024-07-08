package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionChronicDiseasePredicateService {
  private static final QPrescriptionChronicDisease chronicDisease = QPrescriptionChronicDisease.prescriptionChronicDisease;
  private static final QPrescription qPrescription = QPrescription.prescription;

  public static Predicate getPrescriptionChronicDiseasePredicate(PrescriptionChronicDiseaseSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getUserInput())) {
      builder.and(chronicDisease.userInput.eq(searchDto.getUserInput()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(chronicDisease.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(chronicDisease.opdLookupDetailName.containsIgnoreCase(searchDto.getOpdLookupDetailName()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(chronicDisease.prescriptionId.eq(searchDto.getPrescriptionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(chronicDisease.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(chronicDisease.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(chronicDisease.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(chronicDisease.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(chronicDisease.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(chronicDisease.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(chronicDisease.admissionId.eq(searchDto.getAdmissionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(chronicDisease.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getChronicDiseaseSeverityId())) {
      builder.and(chronicDisease.chronicDiseaseSeverityId.eq(searchDto.getChronicDiseaseSeverityId()));
    }
    if (!StringUtils.isEmpty(searchDto.getChronicDiseaseSeverityName())) {
      builder.and(chronicDisease.chronicDiseaseSeverityName.containsIgnoreCase(searchDto.getChronicDiseaseSeverityName()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(chronicDisease.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(chronicDisease.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(chronicDisease.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(chronicDisease.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(chronicDisease.enabled.eq(true));
    return builder;
  }

  public static Predicate getDiseaseProfile(PrescriptionChronicDiseaseSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getToDate(), LocalTime.MAX);
      builder.and(chronicDisease.createdDate.between(startOfDay, endOfDay));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(qPrescription.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(chronicDisease.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(chronicDisease.opdLookupDetailName.containsIgnoreCase(searchDto.getOpdLookupDetailName()));
    }
    builder.and(chronicDisease.opdLookupDetailName.isNotNull());
    builder.and(qPrescription.dob.isNotNull());
    builder.and(chronicDisease.enabled.eq(true));
    return builder;
  }



}
