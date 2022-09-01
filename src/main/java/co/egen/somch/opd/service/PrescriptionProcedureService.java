package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionProcedure;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
import co.egen.somch.opd.repository.PrescriptionProcedureRepository;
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
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionProcedurePredicateService.getPrescriptionProcedurePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionProcedureService {
  private final PrescriptionProcedureRepository prescriptionProcedureRepository;
  private final EntityManager entityManager;

  public void savePrescriptionProcedure(Prescription prescription, List<PrescriptionProcedureDto> prescriptionProcedureDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionProcedureDtoList)) {
      prescriptionProcedureRepository.saveAll(mapPrescriptionProcedureList(prescription, prescriptionProcedureDtoList));
    }
  }

  public List<PrescriptionProcedureDto> prescriptionProcedureDtoListByPrescriptionId(String prescriptionId) {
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

  public void updatePrescriptionProcedureByPrescriptionId(Prescription prescription, List<PrescriptionProcedureDto> requestedPrescriptionProcedureDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionProcedureDto> fetchedPrescriptionProcedureDtoList = prescriptionProcedureDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionProcedureDto> deletedPrescriptionProcedureDtoList = fetchedPrescriptionProcedureDtoList.stream()
              .filter(request -> !requestedPrescriptionProcedureDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionProcedure> deletedPrescriptionProcedureList = deletedPrescriptionProcedureDtoList.stream().map(
              prescriptionProcedureDto -> {
                PrescriptionProcedure prescriptionProcedure = mapPrescriptionProcedure(prescription, prescriptionProcedureDto);
                prescriptionProcedure.setEnabled(false);
                return prescriptionProcedure;
              }).collect(Collectors.toList());

      List<PrescriptionProcedureDto> savedPrescriptionProcedureDtoList = requestedPrescriptionProcedureDtoList.stream().filter(
                      request -> !fetchedPrescriptionProcedureDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionProcedure> savedPrescriptionProcedureList = savedPrescriptionProcedureDtoList.stream()
              .map(prescriptionProcedureDto -> mapPrescriptionProcedure(prescription, prescriptionProcedureDto))
              .collect(Collectors.toList());

      List<PrescriptionProcedureDto> updatedPrescriptionProcedureDtoList = requestedPrescriptionProcedureDtoList.stream().filter(
                      request -> fetchedPrescriptionProcedureDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionProcedure> updatedPrescriptionProcedureList = updatedPrescriptionProcedureDtoList.stream()
              .map(prescriptionProcedureDto -> mapPrescriptionProcedure(prescription, prescriptionProcedureDto))
              .collect(Collectors.toList());

      List<PrescriptionProcedure> tempList = Stream.concat(
              deletedPrescriptionProcedureList.stream(),
              savedPrescriptionProcedureList.stream()).collect(Collectors.toList());
      List<PrescriptionProcedure> prescriptionProcedureList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionProcedureList.stream()).collect(Collectors.toList());
      prescriptionProcedureRepository.saveAll(prescriptionProcedureList);
    }
  }
}
