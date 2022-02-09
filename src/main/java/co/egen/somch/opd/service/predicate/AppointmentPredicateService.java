package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.time.LocalDateTime;
import java.util.Objects;

import static co.egen.somch.common.utill.DateUtility.getDateTime;

public class AppointmentPredicateService {
    private static final String START_TIME = " 00:00:00";
    private static final String END_TIME = " 23:59:59";
    private static final String YYYY_MM_DD_TIME = "yyyy-MM-dd HH:mm:ss";
    private static final QAppointment appointment = QAppointment.appointment;

    public static Predicate getAppointmentPredicate (AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if(Objects.nonNull(searchDto.getAppointmentDate())) {
            LocalDateTime startDate = getDateTime(searchDto.getAppointmentDate().trim() + START_TIME, YYYY_MM_DD_TIME);
            LocalDateTime endDate = getDateTime(searchDto.getAppointmentDate().trim() + END_TIME, YYYY_MM_DD_TIME);
            builder.and(appointment.appointmentDate.between(startDate, endDate));
        }
        if(!StringUtils.isEmpty(searchDto.getRoomId())) {
            builder.and(appointment.roomId.eq(searchDto.getRoomId()));
        }
        if(!StringUtils.isEmpty(searchDto.getTicketId())) {
            builder.and(appointment.ticketId.eq(searchDto.getTicketId()));
        }
        return builder;
    }
}
