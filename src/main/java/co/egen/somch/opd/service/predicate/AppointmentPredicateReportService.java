package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.collections.CollectionUtils;

import java.util.Objects;

public class AppointmentPredicateReportService {

    private static final QAppointment qAppointment = QAppointment.appointment;
    private static final QPrescription qPrescription = QPrescription.prescription;
    private static final QTicket qTicket = QTicket.ticket;

    public static Predicate getAppointmentPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();
        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(qAppointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            builder.and(qAppointment.departmentId.eq(searchDto.getDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getRoomId())) {
            builder.and(qAppointment.roomId.eq(searchDto.getRoomId()));
        }
        if (Objects.nonNull(searchDto.getDoctorId())) {
            builder.and(qAppointment.doctorId.eq(searchDto.getDoctorId()));
        }
        builder.and(qAppointment.enabled.eq(Boolean.TRUE));
        return builder;
    }


    public static Predicate getTicketPredicate(AppointmentSearchDto searchDto) {
        BooleanBuilder builder = new BooleanBuilder();
        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(qTicket.ticketDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        builder.and(qTicket.enabled.eq(Boolean.TRUE));
        return builder;
    }

    public static Predicate emergencyDepartmentPatientAppointmentDetailReportPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(qAppointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            builder.and(qAppointment.departmentId.eq(searchDto.getDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getRoomId())) {
            builder.and(qAppointment.roomId.eq(searchDto.getRoomId()));
        }
        if (Objects.nonNull(searchDto.getDoctorId())) {
            builder.and(qPrescription.createdBy.eq(searchDto.getDoctorId()));
        }
        builder.and(qAppointment.enabled.eq(Boolean.TRUE));
        return builder;
    }

    public static Predicate emergencyDepartmentPatientAppointmentSummaryReportPredicate(AppointmentSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
            builder.and(qAppointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
        }
        if (Objects.nonNull(searchDto.getDepartmentId())) {
            builder.and(qAppointment.departmentId.eq(searchDto.getDepartmentId()));
        }
        if (Objects.nonNull(searchDto.getRoomId())) {
            builder.and(qAppointment.roomId.eq(searchDto.getRoomId()));
        }
        if (Objects.nonNull(searchDto.getDoctorId())) {
            builder.and(qAppointment.prescribedById.eq(searchDto.getDoctorId()));
        }
        if(CollectionUtils.isNotEmpty(searchDto.getTicketTypeList())) {
            builder.and(qTicket.ticketType.in(searchDto.getTicketTypeList()));
        }
        builder.and(qAppointment.enabled.eq(Boolean.TRUE));
        return builder;
    }

}
