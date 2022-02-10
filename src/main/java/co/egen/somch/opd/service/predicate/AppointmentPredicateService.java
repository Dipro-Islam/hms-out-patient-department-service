package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class AppointmentPredicateService {
    private static final QAppointment qAppointment = QAppointment.appointment;

    public static Predicate getAppointmentPredicate (AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if(Objects.nonNull(searchDto.getAppointmentDate())) {
            LocalDateTime startDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentDate()), LocalTime.of(0, 0, 1));
            LocalDateTime endDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentDate()), LocalTime.of(23, 59, 59));
            builder.and(qAppointment.appointmentDate.between(startDate, endDate));
        }
        if(!StringUtils.isEmpty(searchDto.getRoomId())) {
            builder.and(qAppointment.roomId.eq(searchDto.getRoomId()));
        }
        return builder;
    }

    public static Predicate getPatientAppointmentSearchPredicate(AppointmentSearchDto searchDto) {


        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getAppointmentDate())) {
            LocalDateTime startDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentDate()), LocalTime.of(0, 0, 1));
            LocalDateTime endDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentDate()), LocalTime.of(23, 59, 59));

            builder.and(qAppointment.appointmentDate.between(startDate, endDate));
        }
        if (!StringUtils.isEmpty(searchDto.getDepartment())) {
            builder.and(qAppointment.ticket.departmentName.containsIgnoreCase(searchDto.getDepartment()));
        }
        if (!StringUtils.isEmpty(searchDto.getRegistrationNo())) {
            builder.and(qAppointment.ticket.patientRegId.containsIgnoreCase(searchDto.getRegistrationNo()));
        }
        if (!StringUtils.isEmpty(searchDto.getRoomNo())) {
            builder.and(qAppointment.roomName.containsIgnoreCase(searchDto.getRoomNo()));
        }

        BooleanBuilder orBuilder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            String searchTerm = searchDto.getSearchTerm();
            orBuilder.or(qAppointment.ticket.departmentName.containsIgnoreCase(searchTerm));
            orBuilder.or(qAppointment.ticket.patientRegId.containsIgnoreCase(searchTerm));
            orBuilder.or(qAppointment.roomName.containsIgnoreCase(searchTerm));
        }

        builder.and(qAppointment.enabled.eq(Boolean.TRUE));

        return builder.and(orBuilder);
    }
}
