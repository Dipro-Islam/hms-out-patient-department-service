package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.springframework.util.CollectionUtils;


public class PrescriptionTreatmentPredicate {

  private static final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;

  public static Predicate getPredicate(PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!CollectionUtils.isEmpty(prescriptionTreatmentSearchDto.getIdList())) {
      builder.and(qPrescriptionTreatment.id.in(prescriptionTreatmentSearchDto.getIdList()));
    }

    builder.and(qPrescriptionTreatment.enabled.eq(true));
    return builder;
  }
}
