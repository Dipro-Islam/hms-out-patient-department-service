package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionInvestigationDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionInvestigationSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionInvestigation;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
import co.egen.somch.opd.repository.PrescriptionInvestigationRepository;
import co.egen.somch.opd.service.enums.PrescriptionInvestigationSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionInvestigationPredicateService.getPrescriptionInvestigationPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionInvestigationTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionInvestigationService {
  private final PrescriptionInvestigationRepository prescriptionInvestigationRepository;
  private final EntityManager entityManager;

  public void savePrescriptionInvestigation(Prescription prescription, List<PrescriptionInvestigationDto> prescriptionInvestigationDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionInvestigationDtoList)) {
      prescriptionInvestigationRepository.saveAll(mapPrescriptionInvestigationList(prescription, prescriptionInvestigationDtoList));
    }
  }

  public List<PrescriptionInvestigationDto> prescriptionInvestigationDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionInvestigation pinv = QPrescriptionInvestigation.prescriptionInvestigation;
    final JPAQuery<PrescriptionInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = investigationQuery.from(pinv)
        .where(pinv.enabled.eq(true)
            .and(pinv.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return mapPrescriptionInvestigationDtoList(prescriptionInvestigationList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationList(PrescriptionInvestigationSearchDto searchDto) {
    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);

    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationPage(PrescriptionInvestigationSearchDto searchDto) {
    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionInvestigationSortKey.sortKeyMap);

    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionInvestigation.class));
    var prescriptionInvestigationList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescriptionInvestigation))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionInvestigationByPrescriptionId(Prescription prescription, List<PrescriptionInvestigationDto> requestedPrescriptionInvestigationDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionInvestigationDto> fetchedPrescriptionInvestigationDtoList = prescriptionInvestigationDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionInvestigationDto> deletedPrescriptionInvestigationDtoList = fetchedPrescriptionInvestigationDtoList.stream()
              .filter(request -> !requestedPrescriptionInvestigationDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionInvestigation> deletedPrescriptionInvestigationList = deletedPrescriptionInvestigationDtoList.stream().map(
              prescriptionInvestigationDto -> {
                PrescriptionInvestigation prescriptionInvestigation = mapPrescriptionInvestigation(prescription, prescriptionInvestigationDto);
                prescriptionInvestigation.setEnabled(false);
                return prescriptionInvestigation;
              }).collect(Collectors.toList());

      List<PrescriptionInvestigationDto> savedPrescriptionInvestigationDtoList = requestedPrescriptionInvestigationDtoList.stream().filter(
                      request -> !fetchedPrescriptionInvestigationDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionInvestigation> savedPrescriptionInvestigationList = savedPrescriptionInvestigationDtoList.stream()
              .map(prescriptionInvestigationDto -> mapPrescriptionInvestigation(prescription, prescriptionInvestigationDto))
              .collect(Collectors.toList());

      List<PrescriptionInvestigationDto> updatedPrescriptionInvestigationDtoList = requestedPrescriptionInvestigationDtoList.stream().filter(
                      request -> fetchedPrescriptionInvestigationDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionInvestigation> updatedPrescriptionInvestigationList = updatedPrescriptionInvestigationDtoList.stream()
              .map(prescriptionInvestigationDto -> mapPrescriptionInvestigation(prescription, prescriptionInvestigationDto))
              .collect(Collectors.toList());

      List<PrescriptionInvestigation> tempList = Stream.concat(
              deletedPrescriptionInvestigationList.stream(),
              savedPrescriptionInvestigationList.stream()).collect(Collectors.toList());
      List<PrescriptionInvestigation> prescriptionInvestigationList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionInvestigationList.stream()).collect(Collectors.toList());
      prescriptionInvestigationRepository.saveAll(prescriptionInvestigationList);
    }
  }
}
