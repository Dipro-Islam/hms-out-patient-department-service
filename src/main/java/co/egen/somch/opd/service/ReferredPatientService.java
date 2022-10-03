package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.ReferredPatientDto;
import co.egen.somch.opd.controller.request_dto.ReferredPatientSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.ReferredPatientRepository;
import co.egen.somch.opd.service.enums.ReferredPatientSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.ReferredPatientPredicateService.getReferredPatientPredicate;
import static co.egen.somch.opd.service.transform.ReferredPatientTransform.mapReferredPatient;
import static co.egen.somch.opd.service.transform.ReferredPatientTransform.mapReferredPatientDto;

@Service
@AllArgsConstructor
public class ReferredPatientService {

    private final EntityManager entityManager;
    private final ReferredPatientRepository referredPatientRepository;

    public ReferredPatientDto saveReferredPatient(ReferredPatientDto referredPatientDto) {
        ReferredPatient referredPatient = mapReferredPatient(referredPatientDto);
        return mapReferredPatientDto(referredPatientRepository.save(referredPatient));
    }

    public Page<ReferredPatientDto> searchReferredPatientPage(ReferredPatientSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Pageable pageable = getPageable(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredPatient rp = QReferredPatient.referredPatient;
        final JPAQuery<ReferredPatient> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredPatient.class));
        var referredPatientList = querydsl.applySorting(pageable.getSort(), query).from(rp)
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        List<ReferredPatientDto> resultList = referredPatientList.stream()
                .map(referredPatient -> mapReferredPatientDto(referredPatient))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.fetchCount());
    }

    public Page<ReferredPatientDto> searchReferredPatientList(ReferredPatientSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Sort sort = getSort(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredPatient rp = QReferredPatient.referredPatient;
        final JPAQuery<ReferredPatient> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredPatient.class));
        var referredPatientList = querydsl.applySorting(sort, query).from(rp)
                .where(predicate)
                .fetch();

        List<ReferredPatientDto> resultList = referredPatientList.stream()
                .map(referredPatient -> mapReferredPatientDto(referredPatient))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList);
    }

    public Page<ReferredPatientDto> searchReferredPatientWithDetailPage(ReferredPatientSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Pageable pageable = getPageable(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredPatient rp = QReferredPatient.referredPatient;
        final QPrescription p = QPrescription.prescription;
        final QAppointment a = QAppointment.appointment;
        final QTicket t = QTicket.ticket;
        final JPAQuery<ReferredPatient> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredPatient.class));
        var referredPatientList = querydsl.applySorting(pageable.getSort(), query).from(rp)
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        List<String> prescriptionIdList = referredPatientList.stream()
          .filter(referredPatient -> referredPatient.getPrescriptionId() != null)
          .map(referredPatient -> referredPatient.getPrescriptionId())
          .distinct()
          .collect(Collectors.toList());

        final JPAQuery<Prescription> pQuery = new JPAQuery<>(entityManager);
        var prescriptionList = pQuery.from(p)
                .where(p.id.in(prescriptionIdList))
                .fetch();

        Map<String, Prescription> prescriptionMap = prescriptionList.stream()
          .collect(Collectors.toMap(prescription -> prescription.getId(), prescription -> prescription));

        List<String> appointmentIdList = referredPatientList.stream()
          .filter(referredPatient -> referredPatient.getAppointmentId() != null)
          .map(referredPatient -> referredPatient.getAppointmentId())
          .distinct()
          .collect(Collectors.toList());

        final JPAQuery<Appointment> aQuery = new JPAQuery<>(entityManager);
        var appointmentList = aQuery.from(a)
                .where(a.id.in(appointmentIdList))
                .fetch();
        Map<String, Appointment> appointmentMap = appointmentList.stream()
          .collect(Collectors.toMap(appointment -> appointment.getId(), appointment -> appointment));

        List<String> ticketIdList = referredPatientList.stream()
          .filter(referredPatient -> referredPatient.getTicketId() != null)
          .map(referredPatient -> referredPatient.getTicketId())
          .distinct()
          .collect(Collectors.toList());

        final JPAQuery<Ticket> tQuery = new JPAQuery<>(entityManager);
        var ticketList = tQuery.from(t)
                .where(t.id.in(ticketIdList))
                .fetch();
        Map<String, Ticket> ticketMap = ticketList.stream().collect(Collectors.toMap(ticket -> ticket.getId(), ticket -> ticket));

        referredPatientList.stream()
                .map(referredPatient -> {
                    referredPatient.setPrescription(prescriptionMap.get(referredPatient.getPrescriptionId()));
                    referredPatient.setAppointment(appointmentMap.get(referredPatient.getAppointmentId()));
                    referredPatient.setTicket(ticketMap.get(referredPatient.getTicketId()));
                    return referredPatient;
                }).collect(Collectors.toList());

        List<ReferredPatientDto> resultList = referredPatientList.stream()
                .map(referredPatient -> mapReferredPatientDto(referredPatient))
                .collect(Collectors.toList());

        return new PageImpl<>(resultList, pageable, query.fetchCount());
    }

    public Page<ReferredPatientDto> searchReferredPatientWithDetailList(ReferredPatientSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Sort sort = getSort(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredPatient rp = QReferredPatient.referredPatient;
        final QPrescription p = QPrescription.prescription;
        final QAppointment a = QAppointment.appointment;
        final QTicket t = QTicket.ticket;
        final JPAQuery<ReferredPatient> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredPatient.class));
        var referredPatientList = querydsl.applySorting(sort, query).from(rp)
                .where(predicate)
                .fetch();

      List<String> prescriptionIdList = referredPatientList.stream()
        .filter(referredPatient -> referredPatient.getPrescriptionId() != null)
        .map(referredPatient -> referredPatient.getPrescriptionId())
        .distinct()
        .collect(Collectors.toList());

      final JPAQuery<Prescription> pQuery = new JPAQuery<>(entityManager);
      var prescriptionList = pQuery.from(p)
        .where(p.id.in(prescriptionIdList))
        .fetch();

      Map<String, Prescription> prescriptionMap = prescriptionList.stream()
        .collect(Collectors.toMap(prescription -> prescription.getId(), prescription -> prescription));

      List<String> appointmentIdList = referredPatientList.stream()
        .filter(referredPatient -> referredPatient.getAppointmentId() != null)
        .map(referredPatient -> referredPatient.getAppointmentId())
        .distinct()
        .collect(Collectors.toList());

      final JPAQuery<Appointment> aQuery = new JPAQuery<>(entityManager);
      var appointmentList = aQuery.from(a)
        .where(a.id.in(appointmentIdList))
        .fetch();
      Map<String, Appointment> appointmentMap = appointmentList.stream()
        .collect(Collectors.toMap(appointment -> appointment.getId(), appointment -> appointment));

      List<String> ticketIdList = referredPatientList.stream()
        .filter(referredPatient -> referredPatient.getTicketId() != null)
        .map(referredPatient -> referredPatient.getTicketId())
        .distinct()
        .collect(Collectors.toList());

      final JPAQuery<Ticket> tQuery = new JPAQuery<>(entityManager);
      var ticketList = tQuery.from(t)
        .where(t.id.in(ticketIdList))
        .fetch();
      Map<String, Ticket> ticketMap = ticketList.stream().collect(Collectors.toMap(ticket -> ticket.getId(), ticket -> ticket));

      referredPatientList.stream()
        .map(referredPatient -> {
          referredPatient.setPrescription(prescriptionMap.get(referredPatient.getPrescriptionId()));
          referredPatient.setAppointment(appointmentMap.get(referredPatient.getAppointmentId()));
          referredPatient.setTicket(ticketMap.get(referredPatient.getTicketId()));
          return referredPatient;
        }).collect(Collectors.toList());

      List<ReferredPatientDto> resultList = referredPatientList.stream()
        .map(referredPatient -> mapReferredPatientDto(referredPatient))
        .collect(Collectors.toList());

        return new PageImpl<>(resultList);
    }
}
