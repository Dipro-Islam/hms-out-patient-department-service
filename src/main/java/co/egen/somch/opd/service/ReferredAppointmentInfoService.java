package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.ReferredAppointmentInfoDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.opd.controller.request_dto.ReferredAppointmentInfoSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.repository.ReferredAppointmentInfoRepository;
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
import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.ReferredPatientPredicateService.getReferredPatientPredicate;
import static co.egen.somch.opd.service.transform.ReferredPatientTransform.mapReferredAppointmentInfoDto;
import static co.egen.somch.opd.service.transform.ReferredPatientTransform.mapReferredPatient;

@Service
@AllArgsConstructor
public class ReferredAppointmentInfoService {

    private final EntityManager entityManager;
    private final ReferredAppointmentInfoRepository referredAppointmentInfoRepository;
    private final RegistrationSupport registrationSupport;

    @Transactional
    public ReferredAppointmentInfoDto saveReferredAppointmentInfo(ReferredAppointmentInfoDto referredPatientDto) {
        final QReferredAppointmentInfo rp = QReferredAppointmentInfo.referredAppointmentInfo;
        final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
        var savedReferredPatient = query.from(rp)
                .where(rp.prescriptionId.eq(referredPatientDto.getPrescriptionId())
                        .and(rp.referredType.eq(referredPatientDto.getReferredType())))
                .fetchFirst();
        ReferredAppointmentInfo referredAppointmentInfo = mapReferredPatient(referredPatientDto);
        if (Objects.isNull(savedReferredPatient)) {
            referredAppointmentInfo.setIsAppointed(false);
            return mapReferredAppointmentInfoDto(referredAppointmentInfoRepository.save(referredAppointmentInfo));
        } else if (!savedReferredPatient.getIsAppointed()) {
            referredAppointmentInfo.setId(savedReferredPatient.getId());
            return mapReferredAppointmentInfoDto(referredAppointmentInfoRepository.save(referredAppointmentInfo));
        }
        return mapReferredAppointmentInfoDto(savedReferredPatient);
    }

    @Transactional
    public ReferredAppointmentInfoDto updateAppointmentStatus(ReferredAppointmentInfoDto referredPatientDto) {
        final QReferredAppointmentInfo rp = QReferredAppointmentInfo.referredAppointmentInfo;
        final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
        var referredPatient = query.from(rp)
                .where(rp.id.eq(referredPatientDto.getId()))
                .fetchFirst();
        referredPatient.setIsAppointed(referredPatientDto.getIsAppointed());
        return mapReferredAppointmentInfoDto(referredPatient);
    }

    public Page<ReferredAppointmentInfoDto> searchReferredAppointmentInfo(ReferredAppointmentInfoSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Pageable pageable = getPageable(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredAppointmentInfo rp = QReferredAppointmentInfo.referredAppointmentInfo;
        final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredAppointmentInfo.class));
        var referredPatientList = querydsl.applySorting(pageable.getSort(), query).from(rp)
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        return new PageImpl<>(getReferredPatientDtoList(referredPatientList), pageable, query.fetchCount());
    }

    public Page<ReferredAppointmentInfoDto> searchReferredPatientWithDetailPage(ReferredAppointmentInfoSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Pageable pageable = getPageable(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredAppointmentInfo rp = QReferredAppointmentInfo.referredAppointmentInfo;
        final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredAppointmentInfo.class));
        var referredPatientList = querydsl.applySorting(pageable.getSort(), query).from(rp)
                .where(predicate)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .fetch();

        return new PageImpl<>(getReferredPatientDtoWithDetailList(referredPatientList), pageable, query.fetchCount());
    }

    public Page<ReferredAppointmentInfoDto> searchReferredPatientWithDetailList(ReferredAppointmentInfoSearchDto searchDto) {
        Predicate predicate = getReferredPatientPredicate(searchDto);
        Sort sort = getSort(searchDto, ReferredPatientSortKey.sortKeyMap);

        final QReferredAppointmentInfo rp = QReferredAppointmentInfo.referredAppointmentInfo;
        final JPAQuery<ReferredAppointmentInfo> query = new JPAQuery<>(entityManager);
        Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(ReferredAppointmentInfo.class));
        var referredPatientList = querydsl.applySorting(sort, query).from(rp)
                .where(predicate)
                .fetch();

        return new PageImpl<>(getReferredPatientDtoWithDetailList(referredPatientList));
    }

    private List<ReferredAppointmentInfoDto> getReferredPatientDtoWithDetailList(List<ReferredAppointmentInfo> referredAppointmentInfoList) {
        final QPrescription p = QPrescription.prescription;
        final QAppointment a = QAppointment.appointment;
        final QTicket t = QTicket.ticket;
        List<String> prescriptionIdList = referredAppointmentInfoList.stream()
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

        List<String> appointmentIdList = referredAppointmentInfoList.stream()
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

        List<String> ticketIdList = referredAppointmentInfoList.stream()
                .filter(referredPatient -> referredPatient.getTicketId() != null)
                .map(referredPatient -> referredPatient.getTicketId())
                .distinct()
                .collect(Collectors.toList());

        final JPAQuery<Ticket> tQuery = new JPAQuery<>(entityManager);
        var ticketList = tQuery.from(t)
                .where(t.id.in(ticketIdList))
                .fetch();
        Map<String, Ticket> ticketMap = ticketList.stream().collect(Collectors.toMap(ticket -> ticket.getId(), ticket -> ticket));

        referredAppointmentInfoList.stream()
                .map(referredPatient -> {
                    referredPatient.setPrescription(Objects.nonNull(referredPatient.getPrescriptionId()) ? prescriptionMap.get(referredPatient.getPrescriptionId()) : null);
                    referredPatient.setAppointment(Objects.nonNull(referredPatient.getAppointmentId()) ? appointmentMap.get(referredPatient.getAppointmentId()) : null);
                    referredPatient.setTicket(Objects.nonNull(referredPatient.getTicketId()) ? ticketMap.get(referredPatient.getTicketId()) : null);
                    return referredPatient;
                }).collect(Collectors.toList());

        return getReferredPatientDtoList(referredAppointmentInfoList);
    }

    private List<ReferredAppointmentInfoDto> getReferredPatientDtoList(List<ReferredAppointmentInfo> referredAppointmentInfoList) {
        List<ReferredAppointmentInfoDto> resultList = referredAppointmentInfoList.stream()
                .map(referredPatient -> mapReferredAppointmentInfoDto(referredPatient))
                .collect(Collectors.toList());
        return resultList;
    }

  public List<String> getAllDepartmentForLoginEmployee(List<ResourceWiseAccessEnum> resourceWiseAccessEnumList) {
    return registrationSupport.getAllEmployeeDepartmentByEmployeeId(resourceWiseAccessEnumList).stream()
      .map(de -> de.getDepartmentId())
      .distinct()
      .collect(Collectors.toList());
  }
}
