package co.egen.somch.opd.service.predicate;

import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class PrescriptionPredicateService {

  private static final QPrescription prescription = QPrescription.prescription;
  private static final QAppointment appointment = QAppointment.appointment;
  private static final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;

  public static Predicate getPrescriptionPredicate(PrescriptionSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(prescription.id.eq(searchDto.getId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getIdList())) {
      builder.and(prescription.id.in(searchDto.getIdList()));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.nonNull(searchDto.getToDate())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getToDate(), LocalTime.MAX);
      builder.and(prescription.prescriptionDate.between(startOfDay, endOfDay));
    }
    if (Objects.nonNull(searchDto.getFromDate()) && Objects.isNull(searchDto.getToDate())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MAX);
      builder.and(prescription.prescriptionDate.between(startOfDay, endOfDay));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(prescription.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(prescription.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionNcIdList())) {
      builder.and(prescription.prescriptionNcId.in(searchDto.getPrescriptionNcIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcIdSearchTerm())) {
      builder.and(prescription.prescriptionNcId.likeIgnoreCase("%" + searchDto.getPrescriptionNcIdSearchTerm().toLowerCase() + "%"));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
      builder.and(prescription.appointmentId.eq(searchDto.getAppointmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(prescription.appointmentNcId.containsIgnoreCase(searchDto.getAppointmentNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getAppointmentNcIdList())) {
      builder.and(prescription.appointmentNcId.in(searchDto.getAppointmentNcIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketId())) {
      builder.and(appointment.ticketId.eq(searchDto.getTicketId()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketNcId())) {
      builder.and(appointment.ticketNcId.containsIgnoreCase(searchDto.getTicketNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getTicketNcIdList())) {
      builder.and(appointment.ticketNcId.in(searchDto.getTicketNcIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedById())) {
      builder.and(prescription.prescribedById.eq(searchDto.getPrescribedById()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescribedByName())) {
      builder.and(prescription.prescribedByName.containsIgnoreCase(searchDto.getPrescribedByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(prescription.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(prescription.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(prescription.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientName())) {
      builder.and(prescription.patientName.containsIgnoreCase(searchDto.getPatientName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(prescription.departmentId.eq(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(prescription.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getDepartmentIdList())) {
      builder.and(prescription.departmentId.in(searchDto.getDepartmentIdList()));
    }
    if (Objects.nonNull(searchDto.getRoomId())) {
      builder.and(prescription.roomId.eq(searchDto.getRoomId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomName())) {
      builder.and(prescription.roomName.containsIgnoreCase(searchDto.getRoomName()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getRoomIdList())) {
      builder.and(prescription.roomId.in(searchDto.getRoomIdList()));
    }
    if (StringUtils.isNotEmpty(searchDto.getMedicoLegalId())) {
      builder.and(prescription.medicoLegalId.eq(searchDto.getMedicoLegalId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getMedicoLegalIdList())) {
      builder.and(prescription.medicoLegalId.in(searchDto.getMedicoLegalIdList()));
    }
    if (StringUtils.isNotEmpty(searchDto.getClinicalId())) {
      builder.and(prescription.clinicalId.eq(searchDto.getClinicalId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getClinicalIdList())) {
      builder.and(prescription.clinicalId.in(searchDto.getClinicalIdList()));
    }
    if (Objects.nonNull(searchDto.getPrescriptionTypeKey())) {
      builder.and(prescription.prescriptionTypeKey.eq(searchDto.getPrescriptionTypeKey()));
    }
    if (Objects.nonNull(searchDto.getPoliceCaseFlag())) {
      builder.and(prescription.policeCaseFlag.eq(searchDto.getPoliceCaseFlag()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionTypeValue())) {
      builder.and(prescription.prescriptionTypeValue.likeIgnoreCase("%" + searchDto.getPrescriptionTypeValue().toLowerCase() + "%"));
    }

    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionTypeKeyList())) {
      builder.and(prescription.prescriptionTypeKey.in(searchDto.getPrescriptionTypeKeyList()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPrescriptionTypeValueList())) {
      builder.and(prescription.prescriptionTypeValue.in(searchDto.getPrescriptionTypeValueList()));
    }

    if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.nonNull(searchDto.getCreateDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateTo(), LocalTime.MAX);
      builder.and(prescription.createdDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.isNull(searchDto.getCreateDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MAX);
      builder.and(prescription.createdDate.between(startOfDay, endOfDay));
    }
    if(StringUtils.isNotEmpty(searchDto.getCreatedBy())) {
      builder.and(prescription.createdBy.eq(searchDto.getCreatedBy()));
    }

    builder.and(prescription.enabled.eq(true));
    return builder;
  }

  public static Predicate getPrescriptionWithTreatmentPredicate(PrescriptionWithTreatmentSearchDto prescriptionWithTreatmentSearchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(prescriptionWithTreatmentSearchDto.getId())) {
      builder.and(prescription.id.eq(prescriptionWithTreatmentSearchDto.getId()));
    }
    if (!StringUtils.isEmpty(prescriptionWithTreatmentSearchDto.getPatientId())) {
      builder.and(prescription.patientId.eq(prescriptionWithTreatmentSearchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(prescriptionWithTreatmentSearchDto.getPatientRegId())) {
      builder.and(prescription.patientRegId.containsIgnoreCase(prescriptionWithTreatmentSearchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(prescriptionWithTreatmentSearchDto.getPatientRegIdList())) {
      builder.and(prescription.patientRegId.in(prescriptionWithTreatmentSearchDto.getPatientRegIdList()));
    }
    if (!CollectionUtils.isEmpty(prescriptionWithTreatmentSearchDto.getPatientRegIdList())) {
      builder.and(prescription.patientRegId.in(prescriptionWithTreatmentSearchDto.getPatientRegIdList()));
    }
    if (Objects.nonNull(prescriptionWithTreatmentSearchDto.getHasTreatmentFlag())) {
      builder.and(qPrescriptionTreatment.id.isNotEmpty());
    }
    builder.and(prescription.enabled.eq(true));
    return builder;
  }

}
