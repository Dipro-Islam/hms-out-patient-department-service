package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.entity.QPrescriptionTherapy;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class PrescriptionTherapyPredicateService {

  private static final QPrescriptionTherapy qPrescriptionTherapy = QPrescriptionTherapy.prescriptionTherapy;

  public static Predicate getPredicate(PrescriptionTherapySearchDto prescriptionTherapySearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!Objects.isNull(prescriptionTherapySearchDto.getId())) {
      builder.and(qPrescriptionTherapy.id.in(prescriptionTherapySearchDto.getId()));
    }
    if (!Objects.isNull(prescriptionTherapySearchDto.getPrescriptionId())) {
      builder.and(qPrescriptionTherapy.prescriptionId.eq(prescriptionTherapySearchDto.getPrescriptionId()));
    }
    builder.and(qPrescriptionTherapy.enabled.eq(true));
    return builder;
  }

}
