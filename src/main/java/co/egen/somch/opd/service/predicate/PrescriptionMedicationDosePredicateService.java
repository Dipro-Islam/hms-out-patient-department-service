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
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(md.prescriptionMedication.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(md.prescriptionMedication.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(md.prescriptionMedication.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(md.prescriptionMedication.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(md.prescriptionMedication.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    return builder;
  }
}
