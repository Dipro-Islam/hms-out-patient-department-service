package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicineSearchDto;
import co.egen.somch.opd.entity.QPrescriptionMedicine;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionMedicinePredicateService {
  private static final QPrescriptionMedicine prescriptionMedicine = QPrescriptionMedicine.prescriptionMedicine;

  public static Predicate getPrescriptionMedicinePredicate(PrescriptionMedicineSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescriptionMedicine.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(prescriptionMedicine.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescriptionMedicine.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemDetailId())) {
      builder.and(prescriptionMedicine.itemDetailId.eq(searchDto.getItemDetailId()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemName())) {
      builder.and(prescriptionMedicine.itemName.containsIgnoreCase(searchDto.getItemName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPackType())) {
      builder.and(prescriptionMedicine.packType.eq(searchDto.getPackType()));
    }
    if (!StringUtils.isEmpty(searchDto.getDosage())) {
      builder.and(prescriptionMedicine.dosage.eq(searchDto.getDosage()));
    }
    if (!StringUtils.isEmpty(searchDto.getDuration())) {
      builder.and(prescriptionMedicine.duration.eq(searchDto.getDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandId())) {
      builder.and(prescriptionMedicine.brandId.eq(searchDto.getBrandId()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandName())) {
      builder.and(prescriptionMedicine.brandName.containsIgnoreCase(searchDto.getBrandName()));
    }
    if (!StringUtils.isEmpty(searchDto.getInReportSerial())) {
      builder.and(prescriptionMedicine.inReportSerial.eq(searchDto.getInReportSerial()));
    }
    if (!StringUtils.isEmpty(searchDto.getQuantity())) {
      builder.and(prescriptionMedicine.quantity.eq(searchDto.getQuantity()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicineComment())) {
      builder.and(prescriptionMedicine.medicineComment.containsIgnoreCase(searchDto.getMedicineComment()));
    }
    if (!StringUtils.isEmpty(searchDto.getRelationWithMeal())) {
      builder.and(prescriptionMedicine.relationWithMeal.containsIgnoreCase(searchDto.getRelationWithMeal()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoute())) {
      builder.and(prescriptionMedicine.route.containsIgnoreCase(searchDto.getRoute()));
    }
    if (!StringUtils.isEmpty(searchDto.getStrength())) {
      builder.and(prescriptionMedicine.strength.containsIgnoreCase(searchDto.getStrength()));
    }
    if (!StringUtils.isEmpty(searchDto.getContinueIndicator())) {
      builder.and(prescriptionMedicine.continueIndicator.eq(searchDto.getContinueIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationComment())) {
      builder.and(prescriptionMedicine.durationComment.containsIgnoreCase(searchDto.getDurationComment()));
    }
    if (!StringUtils.isEmpty(searchDto.getDurationMeasurementUnit())) {
      builder.and(prescriptionMedicine.durationMeasurementUnit.eq(searchDto.getDurationMeasurementUnit()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicineDeliveryStatus())) {
      builder.and(prescriptionMedicine.medicineDeliveryStatus.eq(searchDto.getMedicineDeliveryStatus()));
    }
    if (!StringUtils.isEmpty(searchDto.getMixMedicineIndicator())) {
      builder.and(prescriptionMedicine.mixMedicineIndicator.eq(searchDto.getMixMedicineIndicator()));
    }
    if (Objects.nonNull(searchDto.getMixMedicineGroup())) {
      builder.and(prescriptionMedicine.mixMedicineGroup.containsIgnoreCase(searchDto.getMixMedicineGroup()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(prescriptionMedicine.doctorId.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorName())) {
      builder.and(prescriptionMedicine.doctorName.containsIgnoreCase(searchDto.getDoctorName()));
    }
    if (!StringUtils.isEmpty(searchDto.getNurseEntryIndicator())) {
      builder.and(prescriptionMedicine.nurseEntryIndicator.eq(searchDto.getNurseEntryIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getNurseId())) {
      builder.and(prescriptionMedicine.nurseId.eq(searchDto.getNurseId()));
    }
    if (!StringUtils.isEmpty(searchDto.getNurseName())) {
      builder.and(prescriptionMedicine.nurseName.containsIgnoreCase(searchDto.getNurseName()));
    }
    if (!StringUtils.isEmpty(searchDto.getSingleMedicineQuantityIndicator())) {
      builder.and(prescriptionMedicine.singleMedicineQuantityIndicator.eq(searchDto.getSingleMedicineQuantityIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getMultiDoseIndicator())) {
      builder.and(prescriptionMedicine.multiDoseIndicator.eq(searchDto.getMultiDoseIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdditionalNote())) {
      builder.and(prescriptionMedicine.additionalNote.eq(searchDto.getAdditionalNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getMixMedGroupNo())) {
      builder.and(prescriptionMedicine.mixMedGroupNo.eq(searchDto.getMixMedGroupNo()));
    }
    if (!StringUtils.isEmpty(searchDto.getMixMedGroupSequence())) {
      builder.and(prescriptionMedicine.mixMedGroupSequence.eq(searchDto.getMixMedGroupSequence()));
    }
    if (!StringUtils.isEmpty(searchDto.getOtNoteType())) {
      builder.and(prescriptionMedicine.otNoteType.eq(searchDto.getOtNoteType()));
    }
    if (!StringUtils.isEmpty(searchDto.getOtRequestId())) {
      builder.and(prescriptionMedicine.otRequestId.eq(searchDto.getOtRequestId()));
    }
    builder.and(prescriptionMedicine.enabled.eq(true));
    return builder;
  }
}
