package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.Appointment;
import co.egen.somch.opd.entity.QAppointment;
import co.egen.somch.opd.entity.QTicket;
import co.egen.somch.opd.service.predicate.AppointmentPredicateReportService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentQueryService {

  private final EntityManager entityManager;

  public List<Appointment> getTicketAppointmentDetailList(AppointmentSearchDto searchDto) {
    Predicate predicate = AppointmentPredicateReportService.getAppointmentPredicate(searchDto);

    final QAppointment appointment = QAppointment.appointment;
    final QTicket ticket = QTicket.ticket;
    final JPAQuery<Appointment> query = new JPAQuery<>(entityManager);

    return query.from(appointment)
        .leftJoin(appointment.ticket, ticket).fetchJoin()
        .where(predicate)
        .fetch();
  }


}
