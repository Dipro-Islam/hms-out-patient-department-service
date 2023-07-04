package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionIpdProcedureDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.PrescriptionIpdProcedureSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionIpdProcedure;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionIpdProcedure;
import co.egen.somch.opd.repository.PrescriptionIpdProcedureRepository;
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

import static co.egen.somch.opd.service.predicate.PrescriptionIpdProcedurePredicateService.getPrescriptionIpdProcedurePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionIpdProcedureTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionIpdProcedureService {
  private final PrescriptionIpdProcedureRepository prescriptionIpdProcedureRepository;
  private final EntityManager entityManager;

  private final CurrentEmployeeProvider currentEmployeeProvider;

  public void savePrescriptionIpdProcedure(Prescription prescription, List<PrescriptionIpdProcedureDto> prescriptionIpdProcedureDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionIpdProcedureDtoList)) {
      var t2 = mapPrescriptionIpdProcedureList(prescription, prescriptionIpdProcedureDtoList).stream().map(e -> {
          e.setEntryById(currentEmployeeProvider.getCurrentEmployee().getId());
          e.setEntryByName(currentEmployeeProvider.getCurrentEmployee().getFullName());
          return e;
        })
        .collect(Collectors.toList());
      prescriptionIpdProcedureRepository.saveAll(t2);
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
