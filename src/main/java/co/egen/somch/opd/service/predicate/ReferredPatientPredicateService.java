package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.ReferredPatientSearchDto;
import co.egen.somch.opd.entity.QReferredPatient;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class ReferredPatientPredicateService {
    private static final QReferredPatient referredPatient = QReferredPatient.referredPatient;

    public static Predicate getReferredPatientPredicate(ReferredPatientSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getId())) {
            builder.and(referredPatient.id.eq(searchDto.getId()));
        }
        if (Objects.nonNull(searchDto.getReferredDateFrom()) && Objects.nonNull(searchDto.getReferredDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getReferredDateTo(), LocalTime.MAX);
            builder.and(referredPatient.createdDate.between(startOfDay, endOfDay));
        }

        if (Objects.nonNull(searchDto.getReferredDateFrom()) && Objects.isNull(searchDto.getReferredDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getReferredDateFrom(), LocalTime.MAX);
            builder.and(referredPatient.createdDate.between(startOfDay, endOfDay));
        }
        if (!StringUtils.isEmpty(searchDto.getReferredById())) {
            builder.and(referredPatient.referredById.eq(searchDto.getReferredById()));
        }
        if (!StringUtils.isEmpty(searchDto.getReferredByName())) {
            builder.and(referredPatient.referredByName.containsIgnoreCase(searchDto.getReferredByName()));
        }
        if (!StringUtils.isEmpty(searchDto.getFromDepartmentId())) {
            builder.and(referredPatient.fromDepartmentId.eq(searchDto.getFromDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getFromDepartmentName())) {
            builder.and(referredPatient.fromDepartmentName.containsIgnoreCase(searchDto.getFromDepartmentName()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientId())) {
            builder.and(referredPatient.prescription.patientId.eq(searchDto.getPatientId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(referredPatient.prescription.patientRegId.eq(searchDto.getPatientRegId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPatientName())) {
            builder.and(referredPatient.patientName.containsIgnoreCase(searchDto.getPatientName()));
        }
        if (!StringUtils.isEmpty(searchDto.getToDepartmentId())) {
            builder.and(referredPatient.toDepartmentId.eq(searchDto.getToDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getToDepartmentName())) {
            builder.and(referredPatient.toDepartmentName.containsIgnoreCase(searchDto.getToDepartmentName()));
        }
        if (!StringUtils.isEmpty(searchDto.getReferredToId())) {
            builder.and(referredPatient.referredToId.eq(searchDto.getReferredToId()));
        }
        if (Objects.nonNull(searchDto.getReferredToName())) {
            builder.and(referredPatient.referredToName.containsIgnoreCase(searchDto.getReferredToName()));
        }
        if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
            builder.and(referredPatient.prescriptionId.eq(searchDto.getPrescriptionId()));
        }
        if (!StringUtils.isEmpty(searchDto.getPrescriptionNcId())) {
            builder.and(referredPatient.prescriptionNcId.eq(searchDto.getPrescriptionNcId()));
        }
        if (!StringUtils.isEmpty(searchDto.getAppointmentId())) {
            builder.and(referredPatient.appointmentId.eq(searchDto.getAppointmentId()));
        }
        if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
            builder.and(referredPatient.appointmentNcId.eq(searchDto.getAppointmentNcId()));
        }
        if (!StringUtils.isEmpty(searchDto.getTicketId())) {
            builder.and(referredPatient.ticketId.eq(searchDto.getTicketId()));
        }
        if (!StringUtils.isEmpty(searchDto.getTicketNcId())) {
            builder.and(referredPatient.ticketNcId.eq(searchDto.getTicketNcId()));
        }
        if (Objects.nonNull(searchDto.getReferredType())) {
            builder.and(referredPatient.referredType.eq(searchDto.getReferredType()));
        }
        if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.nonNull(searchDto.getCreateDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateTo(), LocalTime.MAX);
            builder.and(referredPatient.createdDate.between(startOfDay, endOfDay));
        }
        if (Objects.nonNull(searchDto.getCreateDateFrom()) && Objects.isNull(searchDto.getCreateDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getCreateDateFrom(), LocalTime.MAX);
            builder.and(referredPatient.createdDate.between(startOfDay, endOfDay));
        }
        if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.nonNull(searchDto.getLastModifiedDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateTo(), LocalTime.MAX);
            builder.and(referredPatient.lastModifiedDate.between(startOfDay, endOfDay));
        }
        if (Objects.nonNull(searchDto.getLastModifiedDateFrom()) && Objects.isNull(searchDto.getLastModifiedDateTo())) {
            LocalDateTime startOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MIN);
            LocalDateTime endOfDay = LocalDateTime.of(searchDto.getLastModifiedDateFrom(), LocalTime.MAX);
            builder.and(referredPatient.lastModifiedDate.between(startOfDay, endOfDay));
        }

        builder.and(referredPatient.enabled.eq(true));
        return builder;
    }
}
