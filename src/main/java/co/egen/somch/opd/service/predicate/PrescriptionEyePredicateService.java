package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionEyeSearchDto;
import co.egen.somch.opd.entity.QPrescriptionEye;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;


public class PrescriptionEyePredicateService {
  private static final QPrescriptionEye prescriptionEye = QPrescriptionEye.prescriptionEye;

  public static Predicate getPrescriptionEyePredicate(PrescriptionEyeSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionEye.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionEye.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionEye.admissionId.eq(searchDto.getAdmissionId()));
    }


    builder.and(prescriptionEye.enabled.eq(true));
    return builder;
  }
}
