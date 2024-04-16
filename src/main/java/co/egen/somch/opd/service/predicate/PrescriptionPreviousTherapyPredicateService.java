package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionPreviousTherapySearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.entity.QPrescriptionPreviousTherapy;
import co.egen.somch.opd.entity.QPrescriptionTherapy;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class PrescriptionPreviousTherapyPredicateService {

  private static final QPrescriptionPreviousTherapy qPrescriptionPreviousTherapy = QPrescriptionPreviousTherapy.prescriptionPreviousTherapy;

  public static Predicate getPredicate(PrescriptionPreviousTherapySearchDto prescriptionPreviousTherapySearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!Objects.isNull(prescriptionPreviousTherapySearchDto.getId())) {
      builder.and(qPrescriptionPreviousTherapy.id.in(prescriptionPreviousTherapySearchDto.getId()));
    }
    if (!Objects.isNull(prescriptionPreviousTherapySearchDto.getPrescriptionId())) {
      builder.and(qPrescriptionPreviousTherapy.prescriptionId.eq(prescriptionPreviousTherapySearchDto.getPrescriptionId()));
    }
    builder.and(qPrescriptionPreviousTherapy.enabled.eq(true));
    return builder;
  }

}
