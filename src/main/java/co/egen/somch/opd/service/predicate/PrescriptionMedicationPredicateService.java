package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.opd.entity.QPrescriptionMedication;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionMedicationPredicateService {
  private static final QPrescriptionMedication medication = QPrescriptionMedication.prescriptionMedication;

  public static Predicate getPrescriptionMedicationPredicate(PrescriptionMedicationSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(medication.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionIdList())) {
      builder.and(medication.prescriptionId.in(searchDto.getPrescriptionIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(medication.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionNcIdList())) {
      builder.and(medication.prescriptionNcId.in(searchDto.getPrescriptionNcIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(medication.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(medication.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(medication.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemId())) {
      builder.and(medication.itemId.eq(searchDto.getItemId()));
    }
    if (!StringUtils.isEmpty(searchDto.getItemName())) {
      builder.and(medication.itemName.containsIgnoreCase(searchDto.getItemName()));
    }
    if (!StringUtils.isEmpty(searchDto.getOpdLookupDetailNcId())) {
      builder.and(medication.opdLookupDetailNcId.eq(searchDto.getOpdLookupDetailNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicinePackTypeId())) {
      builder.and(medication.medicinePackTypeId.eq(searchDto.getMedicinePackTypeId()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedicinePackTypeName())) {
      builder.and(medication.medicinePackTypeName.containsIgnoreCase(searchDto.getMedicinePackTypeName()));
    }
    if (!StringUtils.isEmpty(searchDto.getGenericId())) {
      builder.and(medication.genericId.eq(searchDto.getGenericId()));
    }
    if (!StringUtils.isEmpty(searchDto.getGenericName())) {
      builder.and(medication.genericName.containsIgnoreCase(searchDto.getGenericName()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandId())) {
      builder.and(medication.brandId.eq(searchDto.getBrandId()));
    }
    if (!StringUtils.isEmpty(searchDto.getBrandName())) {
      builder.and(medication.brandName.containsIgnoreCase(searchDto.getBrandName()));
    }
    if (!StringUtils.isEmpty(searchDto.getRouteId())) {
      builder.and(medication.routeId.eq(searchDto.getRouteId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRouteName())) {
      builder.and(medication.routeName.containsIgnoreCase(searchDto.getRouteName()));
    }
/*    if (Objects.nonNull(searchDto.getContinueIndicator())) {
      builder.and(medication.continueIndicator.eq(searchDto.getContinueIndicator()));
    }*/
    if (!StringUtils.isEmpty(searchDto.getDetailNote())) {
      builder.and(medication.detailNote.containsIgnoreCase(searchDto.getDetailNote()));
    }
/*    if (Objects.nonNull(searchDto.getMixDoseIndicator())) {
      builder.and(medication.mixDoseIndicator.eq(searchDto.getMixDoseIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getMixDoseReferenceId())) {
      builder.and(medication.mixDoseReferenceId.containsIgnoreCase(searchDto.getMixDoseReferenceId()));
    }*/
    /*if (!StringUtils.isEmpty(searchDto.getMixMedicationSequence())) {
      builder.and(medication.mixMedicationSequence.containsIgnoreCase(searchDto.getMixMedicationSequence()));
    }*/


    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateTo(), LocalTime.MAX);
      builder.and(medication.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.isNull(searchDto.getCreatedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreatedDateFrom(), LocalTime.MAX);
      builder.and(medication.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
      builder.and(medication.lastModifiedDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
      builder.and(medication.lastModifiedDate.between(startOfDay, endOfDay));
    }

    builder.and(medication.enabled.eq(true));
    return builder;
  }
}
