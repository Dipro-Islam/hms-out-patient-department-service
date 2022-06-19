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

    public static Predicate getAppointmentPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();
        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(appointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            builder.and(appointment.departmentId.eq(searchDto.getDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getRoomId())) {
            builder.and(appointment.roomId.eq(searchDto.getRoomId()));
        }
        if (Objects.nonNull(searchDto.getDoctorId())) {
            builder.and(appointment.doctorId.eq(searchDto.getDoctorId()));
        }
        builder.and(appointment.enabled.eq(Boolean.TRUE));
        return builder;
    }


    public static Predicate getTicketPredicate(AppointmentSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(ticket.ticketDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        builder.and(ticket.enabled.eq(Boolean.TRUE));
        return builder;
    }

}
