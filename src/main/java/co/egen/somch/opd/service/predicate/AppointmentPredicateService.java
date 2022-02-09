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

import static co.egen.somch.common.utill.DateUtility.getDateTime;

public class AppointmentPredicateService {

    private static final String START_TIME = " 00:00:00";
    private static final String END_TIME = " 23:59:59";
    private static final String YYYY_MM_DD_TIME = "yyyy-MM-dd HH:mm:ss";
    private static final QAppointment appointment = QAppointment.appointment;


    private final static QAppointment qAppointment = QAppointment.appointment;

    public static Predicate getPatientAppointmentSearchPredicate(AppointmentSearchDto searchDto) {


        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getAppointmentStartDate()) &&
                Objects.nonNull(searchDto.getAppointmentEndDate())) {
            LocalDateTime startDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentStartDate()), LocalTime.of(0, 0, 1));
            LocalDateTime endDate = LocalDateTime
                    .of(LocalDate.parse(searchDto.getAppointmentEndDate()), LocalTime.of(23, 59, 59));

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

    public static Predicate getAppointmentPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        LocalDateTime startDate = getDateTime(searchDto.getAppointmentStartDate().trim() + START_TIME, YYYY_MM_DD_TIME);
        LocalDateTime endDate = getDateTime(searchDto.getAppointmentEndDate().trim() + END_TIME, YYYY_MM_DD_TIME);

        if (Objects.nonNull(searchDto.getAppointmentStartDate())) {
            builder.and(appointment.appointmentDate.between(startDate, endDate));
        }
//        if (!StringUtils.isEmpty(searchDto.getRoomNo())) {
//            builder.and(appointment.roomId.eq(searchDto.getRoomId()));
//        }
        return builder;

    }

}
