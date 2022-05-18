package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PatientDrugDiseasesInteractionSearchDto;
import co.egen.somch.opd.dto.PatientDrugDiseasesInteractionDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.enums.PatientDrugDiseasesInteractionSortKey;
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
import static co.egen.somch.opd.service.predicate.PatientDrugDiseasesInteractionPredicateService.getPatientDrugDiseasesInteractionPredicate;
import static co.egen.somch.opd.service.transform.PatientDrugDiseasesInteractionTransform.preparePatientDrugDiseasesInteractionDto;

@Service
@Transactional
@AllArgsConstructor
public class PatientDrugDiseasesInteractionService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PatientDrugDiseasesInteractionDto getPatientDrugDiseasesById(String id) {
    entityValidationService.validatePatientDrugDiseases(id);

    final QPatientDrugDiseasesInteraction pa = QPatientDrugDiseasesInteraction.patientDrugDiseasesInteraction;
    final QPrescription p = new QPrescription("p");
    final QDrugDiseaseInteraction dd = new QDrugDiseaseInteraction("dd");
    final QItemDetail itd = new QItemDetail("itd");
    final QOpdLookupDetail ld = new QOpdLookupDetail("ld");
    final JPAQuery<PatientDrugDiseasesInteraction> query = new JPAQuery<>(entityManager);

    var patientDrugDiseasesInteraction = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.drugDiseaseInteraction, dd)
        .leftJoin(pa.itemDetail, itd)
        .leftJoin(pa.opdLookupDetail, ld)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePatientDrugDiseasesInteractionDto(patientDrugDiseasesInteraction, PatientDrugDiseasesInteractionDto.builder());
  }

  public Page<PatientDrugDiseasesInteractionDto> searchPatientDrugDiseases(PatientDrugDiseasesInteractionSearchDto searchDto) {
    Predicate predicate = getPatientDrugDiseasesInteractionPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PatientDrugDiseasesInteractionSortKey.sortKeyMap);

    final QPatientDrugDiseasesInteraction pa = QPatientDrugDiseasesInteraction.patientDrugDiseasesInteraction;
    final QPrescription p = new QPrescription("p");
    final QDrugDiseaseInteraction dd = new QDrugDiseaseInteraction("dd");
    final QItemDetail itd = new QItemDetail("itd");
    final QOpdLookupDetail ld = new QOpdLookupDetail("ld");
    final JPAQuery<PatientDrugDiseasesInteraction> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PatientDrugDiseasesInteraction.class));
    var patientDrugDiseasesInteractionList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.drugDiseaseInteraction, dd)
        .leftJoin(pa.itemDetail, itd)
        .leftJoin(pa.opdLookupDetail, ld)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PatientDrugDiseasesInteractionDto> resultList = patientDrugDiseasesInteractionList.stream()
        .map(patientDrugDiseasesInteraction -> preparePatientDrugDiseasesInteractionDto(patientDrugDiseasesInteraction, PatientDrugDiseasesInteractionDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PatientDrugDiseasesInteractionDto> searchPatientDrugDiseasesList(PatientDrugDiseasesInteractionSearchDto searchDto) {
    Predicate predicate = getPatientDrugDiseasesInteractionPredicate(searchDto);

    final QPatientDrugDiseasesInteraction pa = QPatientDrugDiseasesInteraction.patientDrugDiseasesInteraction;
    final QPrescription p = new QPrescription("p");
    final QDrugDiseaseInteraction dd = new QDrugDiseaseInteraction("dd");
    final QItemDetail itd = new QItemDetail("itd");
    final QOpdLookupDetail ld = new QOpdLookupDetail("ld");
    final JPAQuery<PatientDrugDiseasesInteraction> query = new JPAQuery<>(entityManager);

    var patientDrugDiseasesInteractionList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.drugDiseaseInteraction, dd)
        .leftJoin(pa.itemDetail, itd)
        .leftJoin(pa.opdLookupDetail, ld)
        .where(predicate)
        .fetch();

    List<PatientDrugDiseasesInteractionDto> resultList = patientDrugDiseasesInteractionList.stream()
        .map(patientDrugDiseasesInteraction -> preparePatientDrugDiseasesInteractionDto(patientDrugDiseasesInteraction, PatientDrugDiseasesInteractionDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
