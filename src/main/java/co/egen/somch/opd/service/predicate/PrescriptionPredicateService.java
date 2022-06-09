package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.entity.QPrescription;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PrescriptionPredicateService {
  private static final QPrescription prescription = QPrescription.prescription;

  public static Predicate getPrescriptionPredicate(PrescriptionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescription.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
      builder.and(prescription.appointmentId.eq(searchDto.getAppointmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(prescription.appointmentNcId.eq(searchDto.getAppointmentNcId()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionDateFrom()) && Objects.nonNull(searchDto.getPrescriptionDateTo())) {
      builder.and(prescription.prescriptionDate.between(searchDto.getPrescriptionDateFrom(), searchDto.getPrescriptionDateTo()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(prescription.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (Objects.nonNull(searchDto.getPrescribedByName())) {
      builder.and(prescription.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    if (Objects.nonNull(searchDto.getPatientId())) {
      builder.and(prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (Objects.nonNull(searchDto.getPatientRegId())) {
      builder.and(prescription.patientRegId.eq(searchDto.getPatientRegId()));
    }
    if (Objects.nonNull(searchDto.getPatientName())) {
      builder.and(prescription.patientName.containsIgnoreCase(searchDto.getPatientName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(prescription.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(prescription.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getRoomId())) {
      builder.and(prescription.roomId.eq(searchDto.getRoomId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomName())) {
      builder.and(prescription.roomName.containsIgnoreCase(searchDto.getRoomName()));
    }
    if (Objects.nonNull(searchDto.getContinueIndicator())) {
      builder.and(prescription.continueIndicator.eq(searchDto.getContinueIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionContinueId())) {
      builder.and(prescription.prescriptionContinueId.eq(searchDto.getPrescriptionContinueId()));
    }
    if (Objects.nonNull(searchDto.getReferredPrescriptionIndicator())) {
      builder.and(prescription.referredPrescriptionIndicator.eq(searchDto.getReferredPrescriptionIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredPrescriptionId())) {
      builder.and(prescription.referredPrescriptionId.eq(searchDto.getReferredPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getNote())) {
      builder.and(prescription.note.containsIgnoreCase(searchDto.getNote()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredDoctorId())) {
      builder.and(prescription.referredDoctorId.eq(searchDto.getReferredDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredDoctorName())) {
      builder.and(prescription.referredDoctorName.containsIgnoreCase(searchDto.getReferredDoctorName()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredDepartmentId())) {
      builder.and(prescription.referredDepartmentId.eq(searchDto.getReferredDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredDepartmentName())) {
      builder.and(prescription.referredDepartmentName.containsIgnoreCase(searchDto.getReferredDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredHospitalId())) {
      builder.and(prescription.referredHospitalId.eq(searchDto.getReferredHospitalId()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredHospitalName())) {
      builder.and(prescription.referredHospitalName.containsIgnoreCase(searchDto.getReferredHospitalName()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionStatus())) {
      builder.and(prescription.prescriptionStatus.eq(searchDto.getPrescriptionStatus()));
    }
   /* if (Objects.nonNull(searchDto.getManualPrescriptionDateFrom()) && Objects.nonNull(searchDto.getManualPrescriptionDateTo())) {
      builder.and(prescription.manualPrescriptionDate.between(searchDto.getManualPrescriptionDateFrom(), searchDto.getManualPrescriptionDateTo()));
    }*/
    if (!StringUtils.isEmpty(searchDto.getPlaceOfPrescription())) {
      builder.and(prescription.placeOfPrescription.containsIgnoreCase(searchDto.getPlaceOfPrescription()));
    }
  /*  if (!StringUtils.isEmpty(searchDto.getDisposal())) {
      builder.and(prescription.disposal.containsIgnoreCase(searchDto.getDisposal()));
    }*/
    if (Objects.nonNull(searchDto.getDisposalDuration())) {
      builder.and(prescription.disposalDuration.eq(searchDto.getDisposalDuration()));
    }
    /*if (Objects.nonNull(searchDto.getDisposalDurationUnitId())) {
      builder.and(prescription.disposalDurationUnitId.eq(searchDto.getDisposalDurationUnitId()));
    }
    if (Objects.nonNull(searchDto.getDisposalDurationUnitName())) {
      builder.and(prescription.disposalDurationUnitName.eq(searchDto.getDisposalDurationUnitName()));
    }*/
    if (Objects.nonNull(searchDto.getFollowupDateFrom()) && Objects.nonNull(searchDto.getFollowupDateTo())) {
      builder.and(prescription.followupDate.between(searchDto.getFollowupDateFrom(), searchDto.getFollowupDateTo()));
    }
    if (Objects.nonNull(searchDto.getFollowupDuration())) {
      builder.and(prescription.followupDuration.eq(searchDto.getFollowupDuration()));
    }
    if (Objects.nonNull(searchDto.getFollowupDurationUnitId())) {
      builder.and(prescription.followupDurationUnitId.eq(searchDto.getFollowupDurationUnitId()));
    }
    if (Objects.nonNull(searchDto.getFollowupDurationUnitName())) {
      builder.and(prescription.followupDurationUnitName.eq(searchDto.getFollowupDurationUnitName()));
    }
    if (Objects.nonNull(searchDto.getFamilyHistory())) {
      builder.and(prescription.familyHistory.containsIgnoreCase(searchDto.getFamilyHistory()));
    }
    if (Objects.nonNull(searchDto.getDrugHistory())) {
      builder.and(prescription.drugHistory.containsIgnoreCase(searchDto.getDrugHistory()));
    }
    if (Objects.nonNull(searchDto.getPersonalHistory())) {
      builder.and(prescription.personalHistory.containsIgnoreCase(searchDto.getPersonalHistory()));
    }
    if (Objects.nonNull(searchDto.getTravelHistory())) {
      builder.and(prescription.travelHistory.containsIgnoreCase(searchDto.getTravelHistory()));
    }

    if (Objects.nonNull(searchDto.getCreatedDateFrom()) && Objects.nonNull(searchDto.getCreatedDateTo())) {
      builder.and(prescription.createdDate.between(searchDto.getCreatedDateFrom(), searchDto.getCreatedDateTo()));
    }
    if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
      builder.and(prescription.lastModifiedDate.between(searchDto.getLastModifiedDateFrom(), searchDto.getLastModifiedDateTo()));
    }

    builder.and(prescription.enabled.eq(true));
    return builder;
  }
}
