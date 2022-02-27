package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.TicketSearchDto;
import co.egen.somch.opd.entity.QTicket;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;

import java.util.Objects;

public class TicketPredicateService {
    private static final QTicket ticket = QTicket.ticket;
    public static Predicate getTicketPredicate (TicketSearchDto searchDto) {

        BooleanBuilder builder = new BooleanBuilder();

        if(Objects.nonNull(searchDto.getTicketType())) {
            builder.and(ticket.type.eq(searchDto.getTicketType()));
        }
        if(Objects.nonNull(searchDto.getPatientRegId())) {
            builder.and(ticket.patientRegId.containsIgnoreCase(searchDto.getPatientRegId()));
        }
        return builder;
    }
}
