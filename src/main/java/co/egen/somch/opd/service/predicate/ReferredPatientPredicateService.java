package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.ReferredAppointmentInfoSearchDto;
import co.egen.somch.opd.entity.QReferredAppointmentInfo;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class ReferredPatientPredicateService {
  private static final QReferredAppointmentInfo qReferredAppointmentInfo = QReferredAppointmentInfo.referredAppointmentInfo;

  public static Predicate getReferredPatientPredicate(ReferredAppointmentInfoSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getId())) {
      builder.and(qReferredAppointmentInfo.id.eq(searchDto.getId()));
    }
    if (Objects.nonNull(searchDto.getIsAppointed())) {
      builder.and(qReferredAppointmentInfo.isAppointed.eq(searchDto.getIsAppointed()));
    }
    if (Objects.nonNull(searchDto.getReferredDateFrom()) && Objects.nonNull(searchDto.getReferredDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getReferredDateTo(), LocalTime.MAX);
      builder.and(qReferredAppointmentInfo.referredDate.between(startOfDay, endOfDay));
    }

    if (Objects.nonNull(searchDto.getReferredDateFrom()) && Objects.isNull(searchDto.getReferredDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MAX);
      builder.and(qReferredAppointmentInfo.referredDate.between(startOfDay, endOfDay));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredById())) {
      builder.and(qReferredAppointmentInfo.referredById.eq(searchDto.getReferredById()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredByName())) {
      builder.and(qReferredAppointmentInfo.referredByName.containsIgnoreCase(searchDto.getReferredByName()));
    }
    if (!StringUtils.isEmpty(searchDto.getFromDepartmentId())) {
      builder.and(qReferredAppointmentInfo.fromDepartmentId.eq(searchDto.getFromDepartmentId()));
    }
    if (Objects.nonNull(searchDto.getFromDepartmentName())) {
      builder.and(qReferredAppointmentInfo.fromDepartmentName.containsIgnoreCase(searchDto.getFromDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(qReferredAppointmentInfo.patientId.eq(searchDto.getPatientId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(qReferredAppointmentInfo.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientName())) {
      builder.and(qReferredAppointmentInfo.patientName.containsIgnoreCase(searchDto.getPatientName()));
    }
    if (Objects.nonNull(searchDto.getToDepartmentName())) {
      builder.and(qReferredAppointmentInfo.toDepartmentName.containsIgnoreCase(searchDto.getToDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getReferredToId())) {
      builder.and(qReferredAppointmentInfo.referredToId.eq(searchDto.getReferredToId()));
    }
    if (Objects.nonNull(searchDto.getReferredToName())) {
      builder.and(qReferredAppointmentInfo.referredToName.containsIgnoreCase(searchDto.getReferredToName()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(qReferredAppointmentInfo.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
      builder.and(qReferredAppointmentInfo.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
      builder.and(qReferredAppointmentInfo.appointmentId.eq(searchDto.getAppointmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(qReferredAppointmentInfo.appointmentNcId.eq(searchDto.getAppointmentNcId()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketId())) {
      builder.and(qReferredAppointmentInfo.ticketId.eq(searchDto.getTicketId()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketNcId())) {
      builder.and(qReferredAppointmentInfo.ticketNcId.eq(searchDto.getTicketNcId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getReferredTypeList())) {
      builder.and(qReferredAppointmentInfo.referredType.in(searchDto.getReferredTypeList()));
    }
    if (!StringUtils.isEmpty(searchDto.getToDepartmentId())) {
      builder.and(qReferredAppointmentInfo.toDepartmentId.eq(searchDto.getToDepartmentId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getToDepartmentIdList())) {
      builder.and(qReferredAppointmentInfo.toDepartmentId.in(searchDto.getToDepartmentIdList()));
    }
    if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.nonNull(searchDto.getCreateDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateTo(), LocalTime.MAX);
      builder.and(qReferredAppointmentInfo.createdDate.between(startOfDay, endOfDay));
    }
    if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.isNull(searchDto.getCreateDateTo())) {
      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MAX);
      builder.and(qReferredAppointmentInfo.createdDate.between(startOfDay, endOfDay));
    }

    builder.and(qReferredAppointmentInfo.enabled.eq(true));

    BooleanBuilder orBuilder = new BooleanBuilder();
    if(!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(qReferredAppointmentInfo.prescriptionNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(qReferredAppointmentInfo.ticketNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(qReferredAppointmentInfo.patientRegId.containsIgnoreCase(searchTerm));
    }
    return builder.and(orBuilder);
  }
}
