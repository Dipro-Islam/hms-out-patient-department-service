package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PatientVitalSearchDto;
import co.egen.somch.opd.dto.PrescriptionPatientVitalDto;
import co.egen.somch.opd.entity.PrescriptionPatientVital;
import co.egen.somch.opd.entity.QPatientVital;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.service.enums.PatientVitalSortKey;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.PatientVitalPredicateService.getPatientVitalPredicate;
import static co.egen.somch.opd.service.transform.PatientVitalTransform.preparePatientVitalDto;

@Service
@Transactional
@AllArgsConstructor
public class PatientVitalService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PrescriptionPatientVitalDto getPatientVitalById(String id) {
    entityValidationService.validatePatientVital(id);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPatientVital> query = new JPAQuery<>(entityManager);

    var patientVital = query.from(pa)
        .leftJoin(pa.prescription, p)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePatientVitalDto(patientVital, PrescriptionPatientVitalDto.builder());
  }

  public Page<PrescriptionPatientVitalDto> searchPatientVital(PatientVitalSearchDto searchDto) {
    Predicate predicate = getPatientVitalPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PatientVitalSortKey.sortKeyMap);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPatientVital> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionPatientVital.class));
    var patientVitalList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionPatientVitalDto> resultList = patientVitalList.stream()
        .map(patientVital -> preparePatientVitalDto(patientVital, PrescriptionPatientVitalDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionPatientVitalDto> searchPatientVitalList(PatientVitalSearchDto searchDto) {
    Predicate predicate = getPatientVitalPredicate(searchDto);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPatientVital> query = new JPAQuery<>(entityManager);

    var patientVitalList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionPatientVitalDto> resultList = patientVitalList.stream()
        .map(patientVital -> preparePatientVitalDto(patientVital, PrescriptionPatientVitalDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
