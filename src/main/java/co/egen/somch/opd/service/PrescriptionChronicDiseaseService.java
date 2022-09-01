package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionChronicDiseaseDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.repository.PrescriptionChronicDiseaseRepository;
import co.egen.somch.opd.service.enums.PrescriptionChronicDiseaseSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionChronicDiseasePredicateService.getPrescriptionChronicDiseasePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionChronicDiseaseService {
  private final PrescriptionChronicDiseaseRepository prescriptionChronicDiseaseRepository;
  private final EntityManager entityManager;

  public void savePrescriptionChronicDisease(Prescription prescription, List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList){
    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseDtoList)) {
      prescriptionChronicDiseaseRepository.saveAll(mapPrescriptionChronicDiseaseList(prescription, prescriptionChronicDiseaseDtoList));
    }
  }

  public List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionChronicDisease pchr = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> chronicQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = chronicQuery.from(pchr)
        .where(pchr.enabled.eq(true)
            .and(pchr.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      return mapPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionChronicDiseaseDto> searchPrescriptionChronicDiseaseList(PrescriptionChronicDiseaseSearchDto searchDto) {
    Predicate predicate = getPrescriptionChronicDiseasePredicate(searchDto);

    final QPrescriptionChronicDisease pad = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChronicDisease> query = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionChronicDiseaseDto> resultList = prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionChronicDiseaseDto> searchPrescriptionChronicDiseasePage(PrescriptionChronicDiseaseSearchDto searchDto) {
    Predicate predicate = getPrescriptionChronicDiseasePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionChronicDiseaseSortKey.sortKeyMap);

    final QPrescriptionChronicDisease pad = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChronicDisease> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionChronicDisease.class));
    var prescriptionChronicDiseaseList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionChronicDiseaseDto> resultList = prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionChronicDisease))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionChronicDiseaseByPrescriptionId(Prescription prescription, List<PrescriptionChronicDiseaseDto> requestedPrescriptionChronicDiseaseDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionChronicDiseaseDto> fetchedPrescriptionChronicDiseaseDtoList = prescriptionChronicDiseaseDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionChronicDiseaseDto> deletedPrescriptionChronicDiseaseDtoList = fetchedPrescriptionChronicDiseaseDtoList.stream()
              .filter(request -> !requestedPrescriptionChronicDiseaseDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionChronicDisease> deletedPrescriptionChronicDiseaseList = deletedPrescriptionChronicDiseaseDtoList.stream().map(
              prescriptionChronicDiseaseDto -> {
                PrescriptionChronicDisease prescriptionChronicDisease = mapPrescriptionChronicDisease(prescription, prescriptionChronicDiseaseDto);
                prescriptionChronicDisease.setEnabled(false);
                return prescriptionChronicDisease;
              }).collect(Collectors.toList());

      List<PrescriptionChronicDiseaseDto> savedPrescriptionChronicDiseaseDtoList = requestedPrescriptionChronicDiseaseDtoList.stream().filter(
                      request -> !fetchedPrescriptionChronicDiseaseDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionChronicDisease> savedPrescriptionChronicDiseaseList = savedPrescriptionChronicDiseaseDtoList.stream()
              .map(prescriptionChronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, prescriptionChronicDiseaseDto))
              .collect(Collectors.toList());

      List<PrescriptionChronicDiseaseDto> updatedPrescriptionChronicDiseaseDtoList = requestedPrescriptionChronicDiseaseDtoList.stream().filter(
                      request -> fetchedPrescriptionChronicDiseaseDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionChronicDisease> updatedPrescriptionChronicDiseaseList = updatedPrescriptionChronicDiseaseDtoList.stream()
              .map(prescriptionChronicDiseaseDto -> mapPrescriptionChronicDisease(prescription, prescriptionChronicDiseaseDto))
              .collect(Collectors.toList());

      List<PrescriptionChronicDisease> tempList = Stream.concat(
              deletedPrescriptionChronicDiseaseList.stream(),
              savedPrescriptionChronicDiseaseList.stream()).collect(Collectors.toList());
      List<PrescriptionChronicDisease> prescriptionChronicDiseaseList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionChronicDiseaseList.stream()).collect(Collectors.toList());
      prescriptionChronicDiseaseRepository.saveAll(prescriptionChronicDiseaseList);
    }
  }
}
