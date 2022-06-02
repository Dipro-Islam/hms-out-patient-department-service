package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class AppointmentPredicateReportService {

    private static final QAppointment appointment = QAppointment.appointment;
    private static final QTicket ticket = QTicket.ticket;

    public static Predicate getAppointmentDetailPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(appointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        builder.and(appointment.enabled.eq(Boolean.TRUE));

        return builder;
    }

}
