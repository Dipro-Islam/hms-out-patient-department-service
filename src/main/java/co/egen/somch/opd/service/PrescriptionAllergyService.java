package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionPastHistoryDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionAllergySearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionAllergyDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionAllergyRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.PrescriptionAllergySortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionAllergyPredicateService.getPrescriptionAllergyPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistory;

@Service
@AllArgsConstructor
public class PrescriptionAllergyService {
  private final PrescriptionAllergyRepository prescriptionAllergyRepository;
  private final EntityManager entityManager;

  public void savePrescriptionAllergy(Prescription prescription, List<PrescriptionAllergyDto> prescriptionAllergyDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionAllergyDtoList)) {
      prescriptionAllergyRepository.saveAll(mapPrescriptionAllergyList(prescription, prescriptionAllergyDtoList));
    }
  }

  public List<PrescriptionAllergyDto> prescriptionAllergyDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionAllergy pal = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> allergyQuery = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = allergyQuery.from(pal)
        .where(pal.enabled.eq(true)
            .and(pal.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAllergyList)) {
      return mapPrescriptionAllergyDtoList(prescriptionAllergyList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionAllergyDto> searchPrescriptionAllergyList(PrescriptionAllergySearchDto searchDto) {
    Predicate predicate = getPrescriptionAllergyPredicate(searchDto);

    final QPrescriptionAllergy pad = QPrescriptionAllergy.prescriptionAllergy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAllergyDto> resultList = prescriptionAllergyList.stream()
        .map(prescriptionAllergy -> mapPrescriptionAllergyDto(prescriptionAllergy))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionAllergyDto> searchPrescriptionAllergyPage(PrescriptionAllergySearchDto searchDto) {
    Predicate predicate = getPrescriptionAllergyPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionAllergySortKey.sortKeyMap);

    final QPrescriptionAllergy pad = QPrescriptionAllergy.prescriptionAllergy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionAllergy.class));
    var prescriptionAllergyList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAllergyDto> resultList = prescriptionAllergyList.stream()
        .map(prescriptionAllergy -> mapPrescriptionAllergyDto(prescriptionAllergy))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionAllergyByPrescriptionId(Prescription prescription, List<PrescriptionAllergyDto> requestedPrescriptionAllergyDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionAllergyDto> fetchedPrescriptionAllergyDtoList = prescriptionAllergyDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionAllergyDto> deletedPrescriptionAllergyDtoList = fetchedPrescriptionAllergyDtoList.stream()
              .filter(request -> !requestedPrescriptionAllergyDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAllergy> deletedPrescriptionAllergyList = deletedPrescriptionAllergyDtoList.stream().map(
              prescriptionAllergyDto -> {
                PrescriptionAllergy prescriptionAllergy = mapPrescriptionAllergy(prescription, prescriptionAllergyDto);
                prescriptionAllergy.setEnabled(false);
                return prescriptionAllergy;
              }).collect(Collectors.toList());

      List<PrescriptionAllergyDto> savedPrescriptionAllergyDtoList = requestedPrescriptionAllergyDtoList.stream().filter(
                      request -> !fetchedPrescriptionAllergyDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAllergy> savedPrescriptionAllergyList = savedPrescriptionAllergyDtoList.stream()
              .map(prescriptionAllergyDto -> mapPrescriptionAllergy(prescription, prescriptionAllergyDto))
              .collect(Collectors.toList());

      List<PrescriptionAllergyDto> updatedPrescriptionAllergyDtoList = requestedPrescriptionAllergyDtoList.stream().filter(
                      request -> fetchedPrescriptionAllergyDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAllergy> updatedPrescriptionAllergyList = updatedPrescriptionAllergyDtoList.stream()
              .map(prescriptionAllergyDto -> mapPrescriptionAllergy(prescription, prescriptionAllergyDto))
              .collect(Collectors.toList());

      List<PrescriptionAllergy> tempList = Stream.concat(
              deletedPrescriptionAllergyList.stream(),
              savedPrescriptionAllergyList.stream()).collect(Collectors.toList());
      List<PrescriptionAllergy> prescriptionAllergyList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionAllergyList.stream()).collect(Collectors.toList());
      prescriptionAllergyRepository.saveAll(prescriptionAllergyList);
    }
  }
}
