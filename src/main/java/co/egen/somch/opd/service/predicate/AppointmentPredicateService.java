package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class AppointmentPredicateService {

  private static final QAppointment appointment = QAppointment.appointment;
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getAppointmentPredicate(AppointmentSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getOnlyToday()) && searchDto.getOnlyToday().equals(true)) {
      LocalDateTime threeHourBeforeStartOfDay = LocalDateTime.of(LocalDate.now().minusDays(1), LocalTime.MAX)
        .minusSeconds(3 * 60 * 60);
      builder.and(appointment.createdDate.between(threeHourBeforeStartOfDay, LocalDateTime.now()));
    }
    if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
      builder.and(appointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
    }
    if (!StringUtils.isEmpty(searchDto.getAppointmentNcId())) {
      builder.and(appointment.appointmentNcId.containsIgnoreCase(searchDto.getAppointmentNcId()));
    }
    if (Objects.nonNull(searchDto.getSerialNo())) {
      builder.and(appointment.serialNo.eq(searchDto.getSerialNo()));
    }
    if (!StringUtils.isEmpty(searchDto.getTicketId())) {
      builder.and(appointment.ticketId.containsIgnoreCase(searchDto.getTicketId()));
    }
    if (null != searchDto.getTicketIdList() && !searchDto.getTicketIdList().isEmpty()) {
      builder.and(appointment.ticketId.in(searchDto.getTicketIdList()));
    }
    if (null != searchDto.getAppointmentIdList() && !searchDto.getAppointmentIdList().isEmpty()) {
      builder.and(appointment.id.in(searchDto.getAppointmentIdList()));
    }

    if (!StringUtils.isEmpty(searchDto.getTicketNcId())) {
      builder.and(appointment.ticketNcId.containsIgnoreCase(searchDto.getTicketNcId()));
    }
    if (null != searchDto.getTicketNcIdList() && !searchDto.getTicketNcIdList().isEmpty()) {
      builder.and(appointment.ticketNcId.in(searchDto.getTicketNcIdList()));
    }
    if (org.apache.commons.collections4.CollectionUtils.isNotEmpty(searchDto.getTicketTypeList())) {
      builder.and(ticket.ticketType.in(searchDto.getTicketTypeList()));
    }
    if (Objects.nonNull(searchDto.getAppointmentStatus())) {
      builder.and(appointment.appointmentStatus.eq(searchDto.getAppointmentStatus()));
    }
    if (Objects.nonNull(searchDto.getAppointmentStatusList())) {
      builder.and(appointment.appointmentStatus.in(searchDto.getAppointmentStatusList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPhoneNumber())) {
      builder.and(ticket.phoneNumber.containsIgnoreCase(searchDto.getPhoneNumber()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientId())) {
      builder.and(appointment.patientId.containsIgnoreCase(searchDto.getPatientId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientIdList())) {
      builder.and(appointment.patientId.in(searchDto.getPatientIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getPatientRegId())) {
      builder.and(appointment.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (!CollectionUtils.isEmpty(searchDto.getPatientRegIdList())) {
      builder.and(appointment.patientRegId.in(searchDto.getPatientRegIdList()));
    }
    if (null != searchDto.getDepartmentIdList() && !searchDto.getDepartmentIdList().isEmpty()) {
      builder.and(appointment.departmentId.in(searchDto.getDepartmentIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentId())) {
      builder.and(appointment.departmentId.containsIgnoreCase(searchDto.getDepartmentId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDepartmentName())) {
      builder.and(appointment.departmentName.containsIgnoreCase(searchDto.getDepartmentName()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorId())) {
      builder.and(appointment.prescribedById.eq(searchDto.getDoctorId()));
    }
    if (!StringUtils.isEmpty(searchDto.getDoctorName())) {
      builder.and(appointment.doctorName.containsIgnoreCase(searchDto.getDoctorName()));
    }
    if (null != searchDto.getRoomIdList() && !searchDto.getRoomIdList().isEmpty()) {
      builder.and(appointment.roomId.in(searchDto.getRoomIdList()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomId())) {
      builder.and(appointment.roomId.containsIgnoreCase(searchDto.getRoomId()));
    }
    if (!StringUtils.isEmpty(searchDto.getRoomName())) {
      builder.and(appointment.roomName.containsIgnoreCase(searchDto.getRoomName()));
    }

    if (Objects.nonNull(searchDto.getStartDate()) && Objects.nonNull(searchDto.getEndDate())) {
      builder.and(appointment.appointmentDate.between(searchDto.getStartDate(), searchDto.getEndDate()));
    } else {

      if (StringUtils.isEmpty(searchDto.getAppointmentNcId())
        && Objects.isNull(searchDto.getSerialNo())
        && StringUtils.isEmpty(searchDto.getTicketNcId())
        && StringUtils.isEmpty(searchDto.getPhoneNumber())
        && StringUtils.isEmpty(searchDto.getPatientRegId())
      ) {
        builder.and(appointment.appointmentDate.eq(LocalDate.now()));
      }
    }


    builder.and(appointment.enabled.eq(true));

    BooleanBuilder orBuilder = new BooleanBuilder();
    if (!StringUtils.isEmpty(searchDto.getSearchTerm())) {
      String searchTerm = searchDto.getSearchTerm();
      orBuilder.or(appointment.appointmentNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.ticketId.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.ticketNcId.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.ticket.patientName.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.departmentName.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.serialNo.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.roomName.containsIgnoreCase(searchTerm));
      orBuilder.or(appointment.appointmentStatus.stringValue().containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.patientRegId.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.phoneNumber.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.genderName.containsIgnoreCase(searchTerm));
      orBuilder.or(ticket.patientName.containsIgnoreCase(searchTerm));

    }
    return builder.and(orBuilder);
  }

/*    public static Predicate getPatientAppointmentSearchPredicate(AppointmentSearchDto searchDto) {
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
    }*/

}
