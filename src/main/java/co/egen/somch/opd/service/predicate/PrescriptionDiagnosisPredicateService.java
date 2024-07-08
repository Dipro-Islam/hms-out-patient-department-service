package co.egen.somch.opd.service.predicate;

import co.egen.somch.common.enums.opd_service.DiagnosisType;
import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionDiagnosisPredicateService {
  private static final QPrescriptionDiagnosis diagnosis = QPrescriptionDiagnosis.prescriptionDiagnosis;
  private static final QPrescription qPrescription = QPrescription.prescription;

  public static Predicate getPrescriptionDiagnosisPredicate(PrescriptionDiagnosisSearchDto searchDto) {

    BooleanBuilder builder = new BooleanBuilder();


    if (!StringUtils.isEmpty(searchDto.getUserInput())) {
      builder.and(diagnosis.userInput.eq(searchDto.getUserInput()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(diagnosis.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(diagnosis.opdLookupDetailName.eq(searchDto.getOpdLookupDetailName()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(diagnosis.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(diagnosis.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(diagnosis.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(diagnosis.admissionId.eq(searchDto.getAdmissionId()));
    }

    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(diagnosis.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(diagnosis.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (Objects.nonNull(searchDto.getDiagnosisType())) {
      builder.and(diagnosis.diagnosisType.eq(searchDto.getDiagnosisType()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getDiagnosisTypeList())) {
      builder.and(diagnosis.diagnosisType.in(searchDto.getDiagnosisTypeList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(diagnosis.prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(diagnosis.prescription.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(diagnosis.prescription.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(diagnosis.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(diagnosis.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(diagnosis.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(diagnosis.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(diagnosis.enabled.eq(true));
    return builder;
  }

  public static Predicate getDiseaseProfile(PrescriptionDiagnosisSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getToDate(), LocalTime.MAX);
      builder.and(diagnosis.createdDate.between(startOfDay, endOfDay));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(qPrescription.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailId())) {
      builder.and(diagnosis.opdLookupDetailId.eq(searchDto.getOpdLookupDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailName())) {
      builder.and(diagnosis.opdLookupDetailName.containsIgnoreCase(searchDto.getOpdLookupDetailName()));
    }
    builder.and(diagnosis.opdLookupDetailName.isNotNull());
    builder.and(qPrescription.dob.isNotNull());
    builder.and(diagnosis.enabled.eq(true));
    return builder;
  }

}
