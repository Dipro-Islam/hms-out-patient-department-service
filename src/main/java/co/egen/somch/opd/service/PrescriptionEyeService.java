package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionEyeSearchDto;
import co.egen.somch.opd.dto.PrescriptionEyeDto;
import co.egen.somch.opd.entity.PrescriptionEye;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionEye;
import co.egen.somch.opd.enums.PrescriptionEyeSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.repository.PrescriptionEyeRepository;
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

import static co.egen.somch.opd.service.predicate.PrescriptionEyePredicateService.getPrescriptionEyePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.preparePrescriptionEye;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.preparePrescriptionEyeDto;

@Service
@Transactional
@AllArgsConstructor
public class PrescriptionEyeService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionEyeRepository prescriptionEyeRepository;

  public PrescriptionEyeDto savePrescriptionEye(PrescriptionEyeDto prescriptionEyeDto) {
    PrescriptionEye prescriptionEye = preparePrescriptionEye(PrescriptionEye.builder(), prescriptionEyeDto);
    prescriptionEye = prescriptionEyeRepository.save(prescriptionEye);
    return preparePrescriptionEyeDto(prescriptionEye, PrescriptionEyeDto.builder());
  }

  public PrescriptionEyeDto updatePrescriptionEyeById(String id, PrescriptionEyeDto prescriptionEyeDto) {
    PrescriptionEye prescriptionEye = entityValidationService.validatePrescriptionEye(id);
    var ref = new Object() {
      PrescriptionEye updatedPrescriptionEye;
    };
    if (Objects.nonNull(prescriptionEye)) {
      prescriptionEye.setPrescriptionId(prescriptionEyeDto.getPrescriptionId());
      prescriptionEye.setAdmissionId(prescriptionEyeDto.getAdmissionId());
      prescriptionEye.setAxisLeftDailyValue(prescriptionEyeDto.getAxisLeftDailyValue());
      prescriptionEye.setAxisRightDailyValue(prescriptionEyeDto.getAxisRightDailyValue());
      prescriptionEye.setCylinderLensLeftDailyValue(prescriptionEyeDto.getCylinderLensLeftDailyValue());
      prescriptionEye.setCylinderLensRightDailyValue(prescriptionEyeDto.getCylinderLensRightDailyValue());
      prescriptionEye.setSphericLensLeftDailyValue(prescriptionEyeDto.getSphericLensLeftDailyValue());
      prescriptionEye.setSphericLensRightDailyValue(prescriptionEyeDto.getSphericLensRightDailyValue());
      prescriptionEye.setVisualAcuityLeftDailyValue(prescriptionEyeDto.getVisualAcuityLeftDailyValue());
      prescriptionEye.setVisualAcuityRightDailyValue(prescriptionEyeDto.getVisualAcuityRightDailyValue());
      prescriptionEye.setAxisLeftNormalValue(prescriptionEyeDto.getAxisLeftNormalValue());
      prescriptionEye.setAxisRightNormalValue(prescriptionEyeDto.getAxisRightNormalValue());
      prescriptionEye.setCylinderLensLeftNormalValue(prescriptionEyeDto.getCylinderLensLeftNormalValue());
      prescriptionEye.setCylinderLensRightNormalValue(prescriptionEyeDto.getCylinderLensRightNormalValue());
      prescriptionEye.setSphericLensLeftNormalValue(prescriptionEyeDto.getSphericLensLeftNormalValue());
      prescriptionEye.setSphericLensRightNormalValue(prescriptionEyeDto.getSphericLensRightNormalValue());
      prescriptionEye.setVisualAcuityLeftNormalValue(prescriptionEyeDto.getVisualAcuityLeftNormalValue());
      prescriptionEye.setVisualAcuityRightNormalValue(prescriptionEyeDto.getVisualAcuityRightNormalValue());
      prescriptionEye.setAddLeft(prescriptionEyeDto.getAddLeft());
      prescriptionEye.setAddRight(prescriptionEyeDto.getAddRight());
      prescriptionEye.setIndicator(prescriptionEyeDto.getIndicator());
      prescriptionEye.setRemarksTxt(prescriptionEyeDto.getRemarksTxt());
      prescriptionEye.setGlassType(prescriptionEyeDto.getGlassType());
      prescriptionEye.setUsageType(prescriptionEyeDto.getUsageType());
      prescriptionEye.setEnabled(true);
      ref.updatedPrescriptionEye = prescriptionEyeRepository.save(prescriptionEye);
    }
    return preparePrescriptionEyeDto(ref.updatedPrescriptionEye, PrescriptionEyeDto.builder());
  }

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
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);

    var prescriptionEye = query.from(pe)
        .leftJoin(pe.prescription, p)
        .where(pe.enabled.eq(true)
            .and(pe.id.eq(id)))
        .fetchFirst();

    return preparePrescriptionEyeDto(prescriptionEye, PrescriptionEyeDto.builder());
  }

  public Page<PrescriptionEyeDto> searchPrescriptionEyePage(PrescriptionEyeSearchDto searchDto) {
    Predicate predicate = getPrescriptionEyePredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = QPrescription.prescription;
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
        .map(prescriptionEye -> preparePrescriptionEyeDto(prescriptionEye, PrescriptionEyeDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionEyeDto> searchPrescriptionEyeList(PrescriptionEyeSearchDto searchDto) {
    Predicate predicate = getPrescriptionEyePredicate(searchDto);

    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);

    var prescriptionEyeList = query.from(pe)
        .leftJoin(pe.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionEyeDto> resultList = prescriptionEyeList.stream()
        .map(prescriptionEye -> preparePrescriptionEyeDto(prescriptionEye, PrescriptionEyeDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(PrescriptionEyeSearchDto searchDto) {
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
    return PrescriptionEyeSortKey.sortKeyMap.get(key);
  }
}
