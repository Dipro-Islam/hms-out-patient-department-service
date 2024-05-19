package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.predicate.AppointmentPredicateReportService;
import co.egen.somch.opd.service.predicate.AppointmentPredicateService;
import co.egen.somch.opd.service.predicate.TicketPredicateService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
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


  public List<Prescription> emergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) {

    Predicate predicate = AppointmentPredicateReportService
        .emergencyDepartmentPatientAppointmentDetailReportPredicate(searchDto);

    final QPrescription qPrescription = QPrescription.prescription;
    final QAppointment qAppointment = QAppointment.appointment;

    return new JPAQuery<Prescription>(entityManager).from(qPrescription)
        .leftJoin(qPrescription.appointment, qAppointment).fetchJoin()
        .orderBy(qPrescription.appointment.appointmentDate.asc())
        .where(predicate)
        .fetch();
  }

//  public List<Appointment> emergencyDepartmentPatientAppointmentDetailReport(AppointmentSearchDto searchDto) {
//
//    Predicate predicate = AppointmentPredicateReportService
//        .emergencyDepartmentPatientAppointmentDetailReportPredicate(searchDto);
//
//    final QAppointment qAppointment = QAppointment.appointment;
//
//    return new JPAQuery<Appointment>(entityManager).from(qAppointment)
//        .orderBy(qAppointment.appointmentDate.asc())
//        .where(predicate)
//        .fetch();
//  }

  public List<Appointment> emergencyDepartmentPatientAppointmentSummaryReport(AppointmentSearchDto searchDto) {

    Predicate predicate = AppointmentPredicateReportService
        .emergencyDepartmentPatientAppointmentSummaryReportPredicate(searchDto);

    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;

    return new JPAQuery<Appointment>(entityManager).from(qAppointment)
      .leftJoin(qAppointment.ticket, qTicket)
      .where(predicate)
      .fetch();
  }

  public List<Appointment> searchList(AppointmentSearchDto searchDto) {

    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;

    return new JPAQuery<Appointment>(entityManager).from(qAppointment)
        .leftJoin(qAppointment.ticket, qTicket)
        .where(AppointmentPredicateService.getAppointmentPredicate(searchDto))
        .fetch();
  }

  public Long getTotalAppointmentCount(AppointmentSearchDto searchDto) {
    final QAppointment qAppointment = QAppointment.appointment;
    final QTicket qTicket = QTicket.ticket;

    return new JPAQueryFactory(entityManager)
      .select(qAppointment.count())
      .from(qAppointment)
      .leftJoin(qAppointment.ticket, qTicket)
      .where(AppointmentPredicateService.getAppointmentPredicate(searchDto))
      .fetchOne();
  }


}
