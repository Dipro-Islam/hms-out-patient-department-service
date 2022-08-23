package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionVitalSearchDto;
import co.egen.somch.opd.entity.QPrescriptionVital;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionVitalPredicateService {
  private static final QPrescriptionVital prescriptionVital = QPrescriptionVital.prescriptionVital;

  public static Predicate getPrescriptionVitalPredicate(PrescriptionVitalSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionVital.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionVital.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionVital.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(prescriptionVital.prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(prescriptionVital.prescription.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(prescriptionVital.prescription.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(prescriptionVital.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(prescriptionVital.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(prescriptionVital.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(prescriptionVital.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(prescriptionVital.enabled.eq(true));
    return builder;
  }
}
