package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

public class TicketPredicateService {
  private static final QTicket ticket = QTicket.ticket;

  public static Predicate getTicketPredicate(TicketSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (Objects.nonNull(searchDto.getTicketTypeEnumKey())) {
      builder.and(ticket.ticketTypeEnumKey.eq(searchDto.getTicketTypeEnumKey()));
    }
    if (Objects.nonNull(searchDto.getPatientRegId())) {
      builder.and(ticket.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
    }
    if (Objects.nonNull(searchDto.getTicketId())) {
      builder.and(ticket.id.containsIgnoreCase(searchDto.getTicketId()));
    }

    if (Objects.nonNull(searchDto.getFromDate())
      && Objects.nonNull(searchDto.getToDate())) {

      LocalDateTime startOfDay = LocalDateTime.of(searchDto.getFromDate(), LocalTime.MIN);
      LocalDateTime endOfDay = LocalDateTime.of(searchDto.getToDate(), LocalTime.MAX);

      builder.and(ticket.createdDate.between(startOfDay, endOfDay));
    }

    return builder;
  }
}
