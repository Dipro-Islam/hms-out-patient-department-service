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

    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(prescription.appointmentId.eq(searchDto.getAppointmentNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescription.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionDateFrom()) && Objects.nonNull(searchDto.getPrescriptionDateTo())) {
      builder.and(prescription.prescriptionDate.between(searchDto.getPrescriptionDateFrom(), searchDto.getPrescriptionDateTo()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(prescription.doctorId.eq(searchDto.getDoctorId()));
    }
    if (Objects.nonNull(searchDto.getDoctorName())) {
      builder.and(prescription.doctorName.containsIgnoreCase(searchDto.getDoctorName()));
    }
    if (Objects.nonNull(searchDto.getPatientId())) {
      builder.and(prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (Objects.nonNull(searchDto.getPatientName())) {
      builder.and(prescription.patientName.containsIgnoreCase(searchDto.getPatientName()));
    }
    if (Objects.nonNull(searchDto.getDobFrom()) && Objects.nonNull(searchDto.getDobTo())) {
      builder.and(prescription.prescriptionDate.between(searchDto.getDobFrom(), searchDto.getDobTo()));
    }
    if (Objects.nonNull(searchDto.getGender())) {
      builder.and(prescription.gender.eq(searchDto.getGender()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(prescription.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(prescription.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (Objects.nonNull(searchDto.getIpdIndicator())) {
      builder.and(prescription.ipdIndicator.eq(searchDto.getIpdIndicator()));
    }
    if (Objects.nonNull(searchDto.getRoomId())) {
      builder.and(prescription.roomId.eq(searchDto.getRoomId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomName())) {
      builder.and(prescription.roomName.containsIgnoreCase(searchDto.getRoomName()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(prescription.admissionId.eq(searchDto.getAppointmentNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getBedId())) {
      builder.and(prescription.bedId.eq(searchDto.getBedId()));
    }
    if (!StringUtils.isEmpty(searchDto.getBedName())) {
      builder.and(prescription.bedName.containsIgnoreCase(searchDto.getBedName()));
    }
    if (!StringUtils.isEmpty(searchDto.getWardId())) {
      builder.and(prescription.wardId.eq(searchDto.getWardId()));
    }
    if (!StringUtils.isEmpty(searchDto.getWardName())) {
      builder.and(prescription.wardName.containsIgnoreCase(searchDto.getWardName()));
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
    if (!StringUtils.isEmpty(searchDto.getDisposal())) {
      builder.and(prescription.disposal.containsIgnoreCase(searchDto.getDisposal()));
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
    if (!StringUtils.isEmpty(searchDto.getDiagnosis())) {
      builder.and(prescription.diagnosis.containsIgnoreCase(searchDto.getDiagnosis()));
    }
    if (!StringUtils.isEmpty(searchDto.getChiefComplaints())) {
      builder.and(prescription.chiefComplaints.containsIgnoreCase(searchDto.getChiefComplaints()));
    }
    if (!StringUtils.isEmpty(searchDto.getMedication())) {
      builder.and(prescription.medication.containsIgnoreCase(searchDto.getMedication()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionStatus())) {
      builder.and(prescription.prescriptionStatus.eq(searchDto.getPrescriptionStatus()));
    }
    if (Objects.nonNull(searchDto.getManualPrescriptionDateFrom()) && Objects.nonNull(searchDto.getManualPrescriptionDateTo())) {
      builder.and(prescription.manualPrescriptionDate.between(searchDto.getManualPrescriptionDateFrom(), searchDto.getManualPrescriptionDateTo()));
    }
    if (!StringUtils.isEmpty(searchDto.getPlaceOfPrescription())) {
      builder.and(prescription.placeOfPrescription.containsIgnoreCase(searchDto.getPlaceOfPrescription()));
    }
    if (Objects.nonNull(searchDto.getFollowupDateFrom()) && Objects.nonNull(searchDto.getFollowupDateTo())) {
      builder.and(prescription.followupDate.between(searchDto.getFollowupDateFrom(), searchDto.getFollowupDateTo()));
    }
    if (Objects.nonNull(searchDto.getFollowupDays())) {
      builder.and(prescription.followupDays.eq(searchDto.getFollowupDays()));
    }
    if (!StringUtils.isEmpty(searchDto.getFollowupMeasurementUnit())) {
      builder.and(prescription.followupMeasurementUnit.eq(searchDto.getFollowupMeasurementUnit()));
    }
    if (Objects.nonNull(searchDto.getDisposalDuration())) {
      builder.and(prescription.disposalDuration.eq(searchDto.getDisposalDuration()));
    }
    if (!StringUtils.isEmpty(searchDto.getDisposalMeasurementUnit())) {
      builder.and(prescription.disposalMeasurementUnit.eq(searchDto.getDisposalMeasurementUnit()));
    }
    if (Objects.nonNull(searchDto.getSmsSendIndicator())) {
      builder.and(prescription.smsSendIndicator.eq(searchDto.getSmsSendIndicator()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredHospitalName())) {
      builder.and(prescription.referredHospitalName.containsIgnoreCase(searchDto.getReferredHospitalName()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredHospitalId())) {
      builder.and(prescription.referredHospitalId.eq(searchDto.getReferredHospitalId()));
    }
    if (!StringUtils.isEmpty(searchDto.getCareOf())) {
      builder.and(prescription.careOf.containsIgnoreCase(searchDto.getCareOf()));
    }

    builder.and(prescription.enabled.eq(true));
    return builder;
  }
}
