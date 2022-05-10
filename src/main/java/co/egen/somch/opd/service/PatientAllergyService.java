package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PatientAllergySearchDto;
import co.egen.somch.opd.dto.PatientAllergyDto;
import co.egen.somch.opd.entity.PatientAllergy;
import co.egen.somch.opd.entity.QAllergySetup;
import co.egen.somch.opd.entity.QPatientAllergy;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.enums.PatientAllergySortKey;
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

import static co.egen.somch.opd.service.predicate.PatientAllergyPredicateService.getPatientAllergyPredicate;
import static co.egen.somch.opd.service.transform.PatientAllergyTransform.preparePatientAllergyDto;

@Service
@Transactional
@AllArgsConstructor
public class PatientAllergyService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PatientAllergyDto getPatientAllergyById(String id) {
    entityValidationService.validatePatientAllergy(id);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PatientAllergy> query = new JPAQuery<>(entityManager);

    var patientAllergy = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePatientAllergyDto(patientAllergy, new PatientAllergyDto());
  }

  public Page<PatientAllergyDto> searchPatientAllergy(PatientAllergySearchDto searchDto) {
    Predicate predicate = getPatientAllergyPredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PatientAllergy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientAllergy.class));
    var patientAllergyList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PatientAllergyDto> resultList = patientAllergyList.stream()
        .map(patientAllergy -> preparePatientAllergyDto(patientAllergy, new PatientAllergyDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PatientAllergyDto> searchPatientAllergyList(PatientAllergySearchDto searchDto) {
    Predicate predicate = getPatientAllergyPredicate(searchDto);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PatientAllergy> query = new JPAQuery<>(entityManager);

    var patientAllergyList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(predicate)
        .fetch();

    List<PatientAllergyDto> resultList = patientAllergyList.stream()
        .map(patientAllergy -> preparePatientAllergyDto(patientAllergy, new PatientAllergyDto()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(PatientAllergySearchDto searchDto) {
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
    return PatientAllergySortKey.sortKeyMap.get(key);
  }
}
