package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.util.Objects;


public class PrescriptionTreatmentPredicate {

  private static final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;

  public static Predicate getPredicate(PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {

    BooleanBuilder builder = new BooleanBuilder();

    if (!CollectionUtils.isEmpty(prescriptionTreatmentSearchDto.getIdList())) {
      builder.and(qPrescriptionTreatment.id.in(prescriptionTreatmentSearchDto.getIdList()));
    }

    if (!StringUtils.isEmpty(prescriptionTreatmentSearchDto.getPatientId())) {
      builder.and(qPrescriptionTreatment.patientId.eq(prescriptionTreatmentSearchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(prescriptionTreatmentSearchDto.getAdmissionId())) {
      builder.and(qPrescriptionTreatment.admissionId.eq(prescriptionTreatmentSearchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(prescriptionTreatmentSearchDto.getPatientRegId())) {
      builder.and(qPrescriptionTreatment.patientRegId.eq(prescriptionTreatmentSearchDto.getPatientRegId()));
    }

    if (Objects.nonNull(prescriptionTreatmentSearchDto.getContinueIndicator())) {
      builder.and(qPrescriptionTreatment.continueIndicator.eq(true));
    }

    builder.and(qPrescriptionTreatment.enabled.eq(true));
    return builder;
  }
}
