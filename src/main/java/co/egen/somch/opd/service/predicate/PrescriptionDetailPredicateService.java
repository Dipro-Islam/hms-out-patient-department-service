package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionDetailSearchDto;
import co.egen.somch.opd.entity.QPrescriptionDetail;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionDetailPredicateService {
  private static final QPrescriptionDetail prescriptionDetail = QPrescriptionDetail.prescriptionDetail;

  public static Predicate getPrescriptionDetailPredicate(PrescriptionDetailSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionDetail.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionDetail.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getHeadId())) {
      builder.and(prescriptionDetail.headId.eq(searchDto.getHeadId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionData())) {
      builder.and(prescriptionDetail.prescriptionData.containsIgnoreCase(searchDto.getPrescriptionData()));
    }
    if (!StringUtils.isEmpty(searchDto.getFinding())) {
      builder.and(prescriptionDetail.finding.containsIgnoreCase(searchDto.getFinding()));
    }
    if (!StringUtils.isEmpty(searchDto.getQuantity())) {
      builder.and(prescriptionDetail.quantity.eq(searchDto.getQuantity()));
    }
    if (Objects.nonNull(searchDto.getBillingIndicator())) {
      builder.and(prescriptionDetail.billingIndicator.eq(searchDto.getBillingIndicator()));
    }
    if (Objects.nonNull(searchDto.getDentalTreatmentStep())) {
      builder.and(prescriptionDetail.dentalTreatmentStep.eq(searchDto.getDentalTreatmentStep()));
    }
    if (!StringUtils.isEmpty(searchDto.getReportDeliveryStatus())) {
      builder.and(prescriptionDetail.reportDeliveryStatus.eq(searchDto.getReportDeliveryStatus()));
    }
    if (!StringUtils.isEmpty(searchDto.getDentalTreatmentPlan())) {
      builder.and(prescriptionDetail.dentalTreatmentPlan.eq(searchDto.getDentalTreatmentPlan()));
    }
    if (Objects.nonNull(searchDto.getOtNoteType())) {
      builder.and(prescriptionDetail.otNoteType.eq(searchDto.getOtNoteType()));
    }
    if (!StringUtils.isEmpty(searchDto.getOtRequestId())) {
      builder.and(prescriptionDetail.otRequestId.eq(searchDto.getOtRequestId()));
    }
    if (Objects.nonNull(searchDto.getUpdatePrescriptionData())) {
      builder.and(prescriptionDetail.updatePrescriptionData.eq(searchDto.getUpdatePrescriptionData()));
    }

    builder.and(prescriptionDetail.enabled.eq(true));
    return builder;
  }
}
