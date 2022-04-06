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
        //addAppointmentStartAndEndDate(searchDto, builder);
        addRoomIds(searchDto, builder);
        addTicketId(searchDto, builder);
        //addAppointmentStatus(searchDto, builder);
        addPatientRegId(searchDto, builder);
        addDepartmentName(searchDto, builder);
        addRoomName(searchDto, builder);
        return builder;
    }

    public static Predicate getPatientAppointmentSearchPredicate(AppointmentSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        //addAppointmentStartAndEndDate(searchDto, builder);
        addDepartmentName(searchDto, builder);
        addPatientRegId(searchDto, builder);
        addRoomName(searchDto, builder);

        BooleanBuilder orBuilder = new BooleanBuilder();
        if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
            String searchTerm = searchDto.getSearchTerm();
            orBuilder.or(qAppointment.departmentName.containsIgnoreCase(searchTerm));
            orBuilder.or(qAppointment.ticket.patientRegId.containsIgnoreCase(searchTerm));
            orBuilder.or(qAppointment.roomName.containsIgnoreCase(searchTerm));
        }

        builder.and(qAppointment.enabled.eq(Boolean.TRUE));

        return builder.and(orBuilder);
    }

/*    private static void addAppointmentStartAndEndDate(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if (Objects.nonNull(searchDto.getAppointmentStartDate()) && Objects.nonNull(searchDto.getAppointmentEndDate())) {
            LocalDateTime startDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentStartDate()), LocalTime.of(0, 0, 0));
            LocalDateTime endDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentEndDate()), LocalTime.of(23, 59, 59));
            builder.and(qAppointment.appointmentDate.between(startDate, endDate));
        }
    }*/

    private static void addRoomName(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if (!StringUtils.isEmpty(searchDto.getRoomName())) {
            builder.and(qAppointment.roomName.containsIgnoreCase(searchDto.getRoomName()));
        }
    }

    private static void addDepartmentName(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
            builder.and(qAppointment.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
        }
    }

    private static void addPatientRegId(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if(!StringUtils.isEmpty(searchDto.getPatientRegId())) {
            builder.and(qAppointment.ticket.patientRegId.eq(searchDto.getPatientRegId()));
        }
    }

/*    private static void addAppointmentStatus(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if(Objects.nonNull(searchDto.getAppointmentStatus())) {
            builder.and(qAppointment.appointmentStatus.eq(searchDto.getAppointmentStatus()));
        }
    }*/

    private static void addTicketId(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if(!StringUtils.isEmpty(searchDto.getTicketId())) {
            builder.and(qAppointment.ticket.id.eq(searchDto.getTicketId()));
        }
    }

    private static void addRoomIds(AppointmentSearchDto searchDto, BooleanBuilder builder) {
        if(Objects.nonNull(searchDto.getRoomIds())) {
            builder.and(qAppointment.roomId.in(searchDto.getRoomIds()));
        }
    }
}
