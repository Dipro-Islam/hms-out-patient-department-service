package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.PrescriptionProcedure;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionProcedureSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionProcedurePredicateService.getPrescriptionProcedurePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureDto;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureDtoList;

@Service
@AllArgsConstructor
public class PrescriptionProcedureService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionProcedureDto> prescriptionProcedureDtoListByPrescriptionId(String prescriptionId, PrescriptionDto prescriptionDto) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = procedureQuery.from(ppro)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionProcedureList)) {
      return mapPrescriptionProcedureDtoList(prescriptionProcedureList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionProcedureDto> searchPrescriptionProcedureList(PrescriptionProcedureSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionProcedurePredicate(searchDto);

    final QPrescriptionProcedure pad = QPrescriptionProcedure.prescriptionProcedure;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionProcedure> query = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionProcedureDto> resultList = prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionProcedureDto> searchPrescriptionProcedurePage(PrescriptionProcedureSearchDto searchDto) {
    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    Predicate predicate = getPrescriptionProcedurePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionProcedureSortKey.sortKeyMap);

    final QPrescriptionProcedure pad = QPrescriptionProcedure.prescriptionProcedure;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionProcedure> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionProcedure.class));
    var prescriptionProcedureList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionProcedureDto> resultList = prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}
