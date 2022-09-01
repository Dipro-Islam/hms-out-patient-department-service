package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteDoseDto;
import co.egen.somch.common.dto.opd_service.FavoriteMedicationDto;
import co.egen.somch.common.dto.opd_service.request_response.FavoriteMedicationRequestResponseDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.enums.FavoriteMedicationSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.*;
import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.FavoriteMedicationPredicateService.getFavoriteMedicationPredicate;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.mapFavoriteMedicationDose;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedication;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedicationDto;

@Service
@AllArgsConstructor
public class FavoriteMedicationService {
  private final EntityManager entityManager;
  private final FavoriteMedicationRepository favoriteMedicationRepository;
  private final FavoriteDoseRepository favoriteDoseRepository;
  private final FavoriteMedicationDoseRepository favoriteMedicationDoseRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final EntityValidationService entityValidationService;

  @Transactional
  public FavoriteMedicationRequestResponseDto saveFavoriteMedication(FavoriteMedicationRequestResponseDto favoriteMedicationRequestDto) {
    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationRequestDto.getFavoriteMedicationDtoList();
    for (FavoriteMedicationDto favoriteMedicationDto : favoriteMedicationDtoList) {
      favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    }
    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationRequestDto.getFavoriteDoseDtoList();
    if (favoriteMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
      return prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationRequestDto.getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    }
    return FavoriteMedicationRequestResponseDto.builder().build();
  }

  public Page<FavoriteMedicationRequestResponseDto> searchFavoriteMedicationPage(FavoriteMedicationSearchDto searchDto) {
    Predicate predicate = getFavoriteMedicationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, FavoriteMedicationSortKey.sortKeyMap);

    final QFavoriteMedication m = QFavoriteMedication.favoriteMedication;
    final QFavoriteMedicationDose md = QFavoriteMedicationDose.favoriteMedicationDose;
    final QFavoriteDose d = new QFavoriteDose("d");
    final JPAQuery<FavoriteMedicationDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteMedicationDose.class));
    List<FavoriteMedicationDose> favoriteMedicationDoseList = querydsl.applySorting(pageable.getSort(), query).from(md)
        .leftJoin(md.favoriteMedication, m).fetchJoin()
        .leftJoin(md.favoriteDose, d).fetchJoin()
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<FavoriteMedicationRequestResponseDto> favoriteMedicationRequestResponseDtoList = getFavoriteMedicationRequestResponseDtoList(favoriteMedicationDoseList);
    return new PageImpl<>(favoriteMedicationRequestResponseDtoList, pageable, query.fetchCount());
  }

  public Page<FavoriteMedicationRequestResponseDto> searchFavoriteMedicationList(FavoriteMedicationSearchDto searchDto) {
    Predicate predicate = getFavoriteMedicationPredicate(searchDto);
    Sort sort = getSort(searchDto, FavoriteMedicationSortKey.sortKeyMap);
    final QFavoriteMedication m = QFavoriteMedication.favoriteMedication;
    final QFavoriteMedicationDose md = QFavoriteMedicationDose.favoriteMedicationDose;
    final QFavoriteDose d = new QFavoriteDose("d");
    final JPAQuery<FavoriteMedicationDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteMedicationDose.class));
    List<FavoriteMedicationDose> favoriteMedicationDoseList = querydsl.applySorting(sort, query).from(md)
        .leftJoin(md.favoriteMedication, m).fetchJoin()
        .leftJoin(md.favoriteDose, d).fetchJoin()
        .where(predicate)
        .fetch();

    List<FavoriteMedicationRequestResponseDto> favoriteMedicationRequestResponseDtoList = getFavoriteMedicationRequestResponseDtoList(favoriteMedicationDoseList);
    return new PageImpl<>(favoriteMedicationRequestResponseDtoList);
  }

  @Transactional
  public void deleteFavoriteMedication(String medicationId) {
    FavoriteMedication favoriteMedication = entityValidationService.validateFavoriteMedication(medicationId);
    FavoriteMedicationDose favoriteMedicationDose = favoriteMedicationDoseRepository.getFavoriteMedicationDoseByFavoriteMedicationId(medicationId);
    if (Objects.nonNull(favoriteMedication)) {
      favoriteMedicationRepository.delete(favoriteMedication);
    }
    if (Objects.nonNull(favoriteMedicationDose)) {
      favoriteMedicationDoseRepository.delete(favoriteMedicationDose);
    }
  }

  @Transactional
  public void deleteFavoriteDose(String doseId) {
    FavoriteDose favoriteDose = entityValidationService.validateFavoriteDose(doseId);
    FavoriteMedicationDose favoriteMedicationDose = favoriteMedicationDoseRepository.getFavoriteMedicationDoseByFavoriteDoseId(doseId);
    if (Objects.nonNull(favoriteDose)) {
      favoriteDoseRepository.delete(favoriteDose);
    }
    if (Objects.nonNull(favoriteMedicationDose)) {
      favoriteMedicationDoseRepository.delete(favoriteMedicationDose);
    }
  }

  @Transactional
  public void deleteFavoriteMedicationAndDose(String referenceId) {
    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.getFavoriteMedicationByReferenceId(referenceId);
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.getFavoriteDoseByReferenceId(referenceId);
    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationDoseRepository.getFavoriteMedicationDoseByReferenceId(referenceId);
    if (!CollectionUtils.isEmpty(favoriteMedicationList)) {
      for (FavoriteMedication favoriteMedication : favoriteMedicationList) {
        favoriteMedicationRepository.delete(favoriteMedication);
      }
    }
    if (!CollectionUtils.isEmpty(favoriteDoseList)) {
      for (FavoriteDose favoriteDose : favoriteDoseList) {
        favoriteDoseRepository.delete(favoriteDose);
      }
    }
    if (!CollectionUtils.isEmpty(favoriteMedicationDoseList)) {
      for (FavoriteMedicationDose favoriteMedicationDose : favoriteMedicationDoseList) {
        favoriteMedicationDoseRepository.delete(favoriteMedicationDose);
      }
    }
  }

  private void sortMedicationDoseByDoseSequence(List<FavoriteMedicationDose> favoriteMedicationDoseList) {
    Comparator<FavoriteMedicationDose> compareByDoseSequence = (FavoriteMedicationDose o1, FavoriteMedicationDose o2) -> o1.getFavoriteDose().getDoseSequence()
        .compareTo(o2.getFavoriteDose().getDoseSequence());
    Collections.sort(favoriteMedicationDoseList, compareByDoseSequence);
  }

  private void sortMedicationDoseByMedicationSequence(List<FavoriteMedicationDose> favoriteMedicationDoseList) {
    Comparator<FavoriteMedicationDose> compareByMedicationSequence = (FavoriteMedicationDose o1, FavoriteMedicationDose o2) -> o1.getFavoriteMedication().getMedicationSequence()
        .compareTo(o2.getFavoriteMedication().getMedicationSequence());
    Collections.sort(favoriteMedicationDoseList, compareByMedicationSequence);
  }

  private List<String> extractReferenceIdList(List<FavoriteMedicationDose> favoriteMedicationDoseList) {
    return favoriteMedicationDoseList.stream()
        .map(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());
  }

  private List<FavoriteMedicationRequestResponseDto> getFavoriteMedicationRequestResponseDtoList(List<FavoriteMedicationDose> favoriteMedicationDoseList) {
    sortMedicationDoseByMedicationSequence(favoriteMedicationDoseList);
    sortMedicationDoseByDoseSequence(favoriteMedicationDoseList);
    var referenceIdList = extractReferenceIdList(favoriteMedicationDoseList);

    List<FavoriteMedicationRequestResponseDto> favoriteMedicationRequestDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<FavoriteMedicationDose> tempList = favoriteMedicationDoseList.stream()
          .filter(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      FavoriteMedicationRequestResponseDto favoriteMedicationRequestDto = new FavoriteMedicationRequestResponseDto();
      if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
        favoriteMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        favoriteMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        favoriteDoseDtoList.addAll(tempList.stream()
            .map(favoriteMedicationDose -> mapFavoriteDoseDto(favoriteMedicationDose.getFavoriteDose()))
            .collect(Collectors.toList()));
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
        favoriteMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        favoriteMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        favoriteMedicationDtoList.addAll(tempList.stream()
            .map(favoriteMedicationDose -> mapFavoriteMedicationDto(favoriteMedicationDose.getFavoriteMedication()))
            .collect(Collectors.toList()));
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
        favoriteMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        favoriteMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      }
      favoriteMedicationRequestDtoList.add(favoriteMedicationRequestDto);
    }
    return favoriteMedicationRequestDtoList;
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    FavoriteDoseDto favoriteDoseDto = favoriteDoseDtoList.get(0);
    favoriteDoseDto.setReferenceId(referenceId);
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());

    for (FavoriteMedicationDto favoriteMedicationDto : favoriteMedicationDtoList) {
      favoriteMedicationDto.setReferenceId(referenceId);
    }

    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapFavoriteMedication(favoriteMedicationDto)).collect(Collectors.toList()));
    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = favoriteMedicationList.stream()
        .map(favoriteMedication -> mapFavoriteMedicationDto(favoriteMedication)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationList.stream()
        .map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose, MULTI_MEDICATION_SINGLE_DOSE)).collect(Collectors.toList());
    favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList);

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(savedFavoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDtoList.get(0);
    favoriteMedicationDto.setReferenceId(referenceId);
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());

    for (FavoriteDoseDto favoriteDoseDto : favoriteDoseDtoList) {
      favoriteDoseDto.setReferenceId(referenceId);
    }
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(favoriteDoseDtoList.stream().map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream()
        .map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteDoseList.stream()
        .map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose, SINGLE_MEDICATION_MULTI_DOSE)).collect(Collectors.toList());
    favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList);

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(savedFavoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    FavoriteDoseDto favoriteDoseDto = favoriteDoseDtoList.get(0);
    favoriteDoseDto.setReferenceId(referenceId);
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());

    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDtoList.get(0);
    favoriteMedicationDto.setReferenceId(referenceId);
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());

    favoriteMedicationDoseRepository.save(mapFavoriteMedicationDose(favoriteMedication, favoriteDose, SINGLE_MEDICATION_SINGLE_DOSE));

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }
}
