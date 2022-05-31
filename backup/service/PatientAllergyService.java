package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PatientAllergySearchDto;
import co.egen.somch.opd.dto.PrescriptionAllergyDto;
import co.egen.somch.opd.entity.PrescriptionAllergy;
import co.egen.somch.opd.entity.QAllergySetup;
import co.egen.somch.opd.entity.QPatientAllergy;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.service.enums.PatientAllergySortKey;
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
import static co.egen.somch.opd.service.predicate.PatientAllergyPredicateService.getPatientAllergyPredicate;
import static co.egen.somch.opd.service.transform.PatientAllergyTransform.preparePatientAllergyDto;

@Service
@Transactional
@AllArgsConstructor
public class PatientAllergyService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public PrescriptionAllergyDto getPatientAllergyById(String id) {
    entityValidationService.validatePatientAllergy(id);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);

    var patientAllergy = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(pa.enabled.eq(true)
            .and(pa.id.eq(id)))
        .fetchFirst();

    return preparePatientAllergyDto(patientAllergy, PrescriptionAllergyDto.builder());
  }

  public Page<PrescriptionAllergyDto> searchPatientAllergy(PatientAllergySearchDto searchDto) {
    Predicate predicate = getPatientAllergyPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PatientAllergySortKey.sortKeyMap);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionAllergy.class));
    var patientAllergyList = querydsl.applySorting(pageable.getSort(), query)
        .from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionAllergyDto> resultList = patientAllergyList.stream()
        .map(patientAllergy -> preparePatientAllergyDto(patientAllergy, PrescriptionAllergyDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionAllergyDto> searchPatientAllergyList(PatientAllergySearchDto searchDto) {
    Predicate predicate = getPatientAllergyPredicate(searchDto);

    final QPatientAllergy pa = QPatientAllergy.patientAllergy;
    final QPrescription p = new QPrescription("p");
    final QAllergySetup as = new QAllergySetup("as");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);

    var patientAllergyList = query.from(pa)
        .leftJoin(pa.prescription, p)
        .leftJoin(pa.allergySetup, as)
        .where(predicate)
        .fetch();

    List<PrescriptionAllergyDto> resultList = patientAllergyList.stream()
        .map(patientAllergy -> preparePatientAllergyDto(patientAllergy, PrescriptionAllergyDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
