package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PatientVitalSearchDto;
import co.egen.somch.opd.dto.PatientVitalDto;
import co.egen.somch.opd.entity.PatientVital;
import co.egen.somch.opd.entity.QPatientVital;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.enums.PatientVitalSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PatientVitalPredicateService.getPatientVitalPredicate;
import static co.egen.somch.opd.service.transform.PatientVitalTransform.preparePatientVitalDto;

@Service
@Transactional
@AllArgsConstructor
public class PatientVitalService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PatientVitalDto getPatientVitalById(String id) {
    entityValidationService.validatePatientVital(id);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PatientVital> query = new JPAQuery<>(entityManager);

    var patientVital = query.from(pa)
        .leftJoin(pa.prescription, p)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePatientVitalDto(patientVital, new PatientVitalDto());
  }

  public Page<PatientVitalDto> searchPatientVital(PatientVitalSearchDto searchDto) {
    Predicate predicate = getPatientVitalPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PatientVital> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientVital.class));
    var patientVitalList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PatientVitalDto> resultList = patientVitalList.stream()
        .map(patientVital -> preparePatientVitalDto(patientVital, new PatientVitalDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PatientVitalDto> searchPatientVitalList(PatientVitalSearchDto searchDto) {
    Predicate predicate = getPatientVitalPredicate(searchDto);

    final QPatientVital pa = QPatientVital.patientVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PatientVital> query = new JPAQuery<>(entityManager);

    var patientVitalList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .where(predicate)
        .fetch();

    List<PatientVitalDto> resultList = patientVitalList.stream()
        .map(patientVital -> preparePatientVitalDto(patientVital, new PatientVitalDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(PatientVitalSearchDto searchDto) {
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  private String convertToSortKey(String key) {
    return PatientVitalSortKey.sortKeyMap.get(key);
  }
}
