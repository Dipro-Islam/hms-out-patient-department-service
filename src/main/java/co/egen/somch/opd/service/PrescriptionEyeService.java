package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionEyeSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.opd.entity.PrescriptionEye;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionEye;
import co.egen.somch.opd.service.enums.PrescriptionEyeSortKey;
import co.egen.somch.opd.repository.PrescriptionEyeRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.transform.PrescriptionEyeTransform;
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
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionEyePredicateService.getPrescriptionEyePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEye;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEyeDto;

@Service
@AllArgsConstructor
public class PrescriptionEyeService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionEyeRepository prescriptionEyeRepository;

  @Transactional
  public PrescriptionEyeDto savePrescriptionEye(PrescriptionEyeDto prescriptionEyeDto) {
    PrescriptionEye prescriptionEye = PrescriptionEyeTransform.mapPrescriptionEye(prescriptionEyeDto);
    prescriptionEye = prescriptionEyeRepository.save(prescriptionEye);
    return mapPrescriptionEyeDto(prescriptionEye);
  }

  @Transactional
  public PrescriptionEyeDto updatePrescriptionEyeById(String id, PrescriptionEyeDto prescriptionEyeDto) {
    PrescriptionEye prescriptionEye = entityValidationService.validatePrescriptionEye(id);
    mapPrescriptionEye(prescriptionEye, prescriptionEyeDto);
    return mapPrescriptionEyeDto(prescriptionEyeRepository.save(prescriptionEye));
  }

  @Transactional
  public void disablePrescriptionEye(String id) {
    PrescriptionEye prescriptionEye = entityValidationService.validatePrescriptionEye(id);
    if (Objects.nonNull(prescriptionEye)) {
      prescriptionEye.setEnabled(false);
      prescriptionEyeRepository.save(prescriptionEye);
    }
  }

  public PrescriptionEyeDto getPrescriptionEyeById(String id) {
    entityValidationService.validatePrescriptionEye(id);

    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);

    var prescriptionEye = query.from(pe)
        .leftJoin(pe.prescription, p)
        .where(pe.enabled.eq(true)
            .and(pe.id.eq(id)))
        .fetchFirst();

    return mapPrescriptionEyeDto(prescriptionEye);
  }

  public Page<PrescriptionEyeDto> searchPrescriptionEyePage(PrescriptionEyeSearchDto searchDto) {
    Predicate predicate = getPrescriptionEyePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionEyeSortKey.sortKeyMap);

    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionEye.class));
    var prescriptionEyeList = querydsl.applySorting(pageable.getSort(), query)
        .from(pe)
        .leftJoin(pe.prescription, p)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionEyeDto> resultList = prescriptionEyeList.stream()
        .map(prescriptionEye -> mapPrescriptionEyeDto(prescriptionEye))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionEyeDto> searchPrescriptionEyeList(PrescriptionEyeSearchDto searchDto) {
    Predicate predicate = getPrescriptionEyePredicate(searchDto);

    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);

    var prescriptionEyeList = query.from(pe)
        .leftJoin(pe.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionEyeDto> resultList = prescriptionEyeList.stream()
        .map(prescriptionEye -> mapPrescriptionEyeDto(prescriptionEye))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
