package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationDoseSearchDto;
import co.egen.somch.opd.entity.QPrescriptionMedicationDose;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

public class PrescriptionMedicationDosePredicateService {
  private static final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;

  public static Predicate getPrescriptionMedicationDosePredicate(PrescriptionMedicationDoseSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionMedicationId())) {
      builder.and(md.prescriptionMedicationId.eq(searchDto.getPrescriptionMedicationId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionDoseId())) {
      builder.and(md.prescriptionDoseId.eq(searchDto.getPrescriptionDoseId()));
    }

    return builder;
  }
}
