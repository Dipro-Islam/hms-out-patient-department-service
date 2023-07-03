package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionIpdProcedureDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionIpdProcedureSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionIpdProcedureRepository;
import co.egen.somch.opd.repository.PrescriptionProcedureRepository;
import co.egen.somch.opd.service.enums.PrescriptionProcedureSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionIpdProcedurePredicateService.getPrescriptionIpdProcedurePredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionProcedurePredicateService.getPrescriptionProcedurePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionIpdProcedureTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionIpdProcedureService {
  private final PrescriptionIpdProcedureRepository prescriptionIpdProcedureRepository;
  private final EntityManager entityManager;

  public void savePrescriptionIpdProcedure(Prescription prescription, List<PrescriptionIpdProcedureDto> prescriptionIpdProcedureDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionIpdProcedureDtoList)) {
      prescriptionIpdProcedureRepository.saveAll(mapPrescriptionIpdProcedureList(prescription, prescriptionIpdProcedureDtoList));
    }
  }

  public List<PrescriptionIpdProcedureDto> prescriptionIpdProcedureDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionIpdProcedure pipro = QPrescriptionIpdProcedure.prescriptionIpdProcedure;
    final JPAQuery<PrescriptionIpdProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionIpdProcedureList = procedureQuery.from(pipro)
        .where(pipro.enabled.eq(true)
            .and(pipro.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionIpdProcedureList)) {
      return mapPrescriptionIpdProcedureDtoList(prescriptionIpdProcedureList);
    }
    return Collections.EMPTY_LIST;
  }
  // ###use_pagination
  public Page<PrescriptionIpdProcedureDto> searchPrescriptionIpdProcedureList(PrescriptionIpdProcedureSearchDto searchDto) {
    Predicate predicate = getPrescriptionIpdProcedurePredicate(searchDto);

    final QPrescriptionIpdProcedure pad = QPrescriptionIpdProcedure.prescriptionIpdProcedure;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionIpdProcedure> query = new JPAQuery<>(entityManager);
    var prescriptionIpdProcedureList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionIpdProcedureDto> resultList = prescriptionIpdProcedureList.stream()
        .map(prescriptionIpdProcedure -> mapPrescriptionIpdProcedureDto(prescriptionIpdProcedure))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionIpdProcedureDto> searchPrescriptionIpdProcedurePage(PrescriptionIpdProcedureSearchDto searchDto) {
    Predicate predicate = getPrescriptionIpdProcedurePredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());

    final QPrescriptionIpdProcedure pad = QPrescriptionIpdProcedure.prescriptionIpdProcedure;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionIpdProcedure> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionIpdProcedure.class));
    var prescriptionIpdProcedureList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
            .limit(pageable.getPageSize())
            .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionIpdProcedureDto> resultList = prescriptionIpdProcedureList.stream()
        .map(prescriptionIpdProcedure -> mapPrescriptionIpdProcedureDto(prescriptionIpdProcedure))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionIpdProcedureByPrescriptionId(Prescription prescription, List<PrescriptionIpdProcedureDto> requestedPrescriptionIpdProcedureDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(requestedPrescriptionIpdProcedureDtoList)) {
      List<PrescriptionIpdProcedure> requestedPrescriptionIpdProcedureList = requestedPrescriptionIpdProcedureDtoList.stream()
              .map(prescriptionIpdProcedureDto -> mapPrescriptionIpdProcedure(prescription, prescriptionIpdProcedureDto))
              .collect(Collectors.toList());
      prescriptionIpdProcedureRepository.saveAll(requestedPrescriptionIpdProcedureList);
    }
  }
}
