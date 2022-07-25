package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.FavoriteDoseDto;
import co.egen.somch.common.dto.opd_service.FavoriteMedicationDto;
import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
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

  @Transactional
  public FavoriteMedicationRequestDto saveFavoriteMedication(FavoriteMedicationRequestDto favoriteMedicationRequestDto) {
    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationRequestDto.getFavoriteMedicationDtoList();
    for (FavoriteMedicationDto favoriteMedicationDto : favoriteMedicationDtoList) {
      favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    }
    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationRequestDto.getFavoriteDoseDtoList();
    if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() == 1) {
      return prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() > 1 && favoriteDoseDtoList.size() == 1) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() > 1) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    }
    return FavoriteMedicationRequestDto.builder().build();
  }

  public Page<FavoriteMedicationRequestDto> searchFavoriteMedicationPage(FavoriteMedicationSearchDto searchDto) {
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
        .fetch();

    var referenceIdList = favoriteMedicationDoseList.stream()
        .map(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());

    List<FavoriteMedicationRequestDto> favoriteMedicationRequestDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<FavoriteMedicationDose> tempList = favoriteMedicationDoseList.stream()
          .filter(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      FavoriteMedicationRequestDto favoriteMedicationRequestDto = new FavoriteMedicationRequestDto();
      if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      } else if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        for (FavoriteMedicationDose favoriteMedicationDose : tempList) {
          favoriteDoseDtoList.add(mapFavoriteDoseDto(favoriteMedicationDose.getFavoriteDose()));
        }
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      } else if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        for (FavoriteMedicationDose favoriteMedicationDose : tempList) {
          favoriteMedicationDtoList.add(mapFavoriteMedicationDto(favoriteMedicationDose.getFavoriteMedication()));
        }
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      }
      favoriteMedicationRequestDtoList.add(favoriteMedicationRequestDto);
    }

    return new PageImpl<>(favoriteMedicationRequestDtoList, pageable, query.fetchCount());
  }


  public Page<FavoriteMedicationRequestDto> searchFavoriteMedicationList(FavoriteMedicationSearchDto searchDto) {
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

    var referenceIdList = favoriteMedicationDoseList.stream()
        .map(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());

    List<FavoriteMedicationRequestDto> favoriteMedicationRequestDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<FavoriteMedicationDose> tempList = favoriteMedicationDoseList.stream()
          .filter(favoriteMedicationDose -> favoriteMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      FavoriteMedicationRequestDto favoriteMedicationRequestDto = new FavoriteMedicationRequestDto();
      if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      } else if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteMedicationDtoList.add(mapFavoriteMedicationDto(tempList.get(0).getFavoriteMedication()));
        for (FavoriteMedicationDose favoriteMedicationDose : tempList) {
          favoriteDoseDtoList.add(mapFavoriteDoseDto(favoriteMedicationDose.getFavoriteDose()));
        }
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      } else if (tempList.get(0).getFavoriteMedication().getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<FavoriteMedicationDto> favoriteMedicationDtoList = new ArrayList<>();
        List<FavoriteDoseDto> favoriteDoseDtoList = new ArrayList<>();
        favoriteDoseDtoList.add(mapFavoriteDoseDto(tempList.get(0).getFavoriteDose()));
        for (FavoriteMedicationDose favoriteMedicationDose : tempList) {
          favoriteMedicationDtoList.add(mapFavoriteMedicationDto(favoriteMedicationDose.getFavoriteMedication()));
        }
        favoriteMedicationRequestDto.setFavoriteMedicationDtoList(favoriteMedicationDtoList);
        favoriteMedicationRequestDto.setFavoriteDoseDtoList(favoriteDoseDtoList);
      }
      favoriteMedicationRequestDtoList.add(favoriteMedicationRequestDto);
    }

    return new PageImpl<>(favoriteMedicationRequestDtoList);
  }

  private List<FavoriteMedicationRequestDto> getFavoriteMedicationRequestDtoList(Predicate predicate, List<FavoriteMedication> favoriteMedicationList) {
    List<String> medicationIds = favoriteMedicationList.stream().map(favoriteMedication -> favoriteMedication.getId()).collect(Collectors.toList());
    List<FavoriteMedicationDose> favoriteMedicationDoseList = getFavoriteMedicationDoseList(predicate, medicationIds);
    List<String> doseIds = favoriteMedicationDoseList.stream().map(favoriteMedicationDose -> favoriteMedicationDose.getFavoriteDoseId()).collect(Collectors.toList());
    List<FavoriteDose> favoriteDoseList = getFavoriteDoseList(doseIds);
    Map<String, List<FavoriteMedicationDto>> medicationMap = prepareFavoriteMedicationMap(favoriteMedicationList);
    Map<String, List<FavoriteDoseDto>> doseMap = prepareFavoriteDoseMap(favoriteDoseList);
    return prepareFavoriteMedicationRequestListDto(medicationMap, doseMap);
  }

  private FavoriteMedicationRequestDto prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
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
        .map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList);

    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(savedFavoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestDto prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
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
        .map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList);

    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(savedFavoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestDto prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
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

    favoriteMedicationDoseRepository.save(mapFavoriteMedicationDose(favoriteMedication, favoriteDose));

    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }

  private List<FavoriteMedicationRequestDto> prepareFavoriteMedicationRequestListDto(Map<String, List<FavoriteMedicationDto>> medicationMap, Map<String, List<FavoriteDoseDto>> doseMap) {
    List<FavoriteMedicationRequestDto> favoriteMedicationRequestDtoList = new ArrayList<>();
    for (Map.Entry<String, List<FavoriteMedicationDto>> entry : medicationMap.entrySet()) {
      FavoriteMedicationRequestDto favoriteMedicationRequestDto = new FavoriteMedicationRequestDto();
      favoriteMedicationRequestDto.setFavoriteMedicationDtoList(medicationMap.get(entry.getKey()));
      favoriteMedicationRequestDto.setFavoriteDoseDtoList(doseMap.get(entry.getKey()));
      favoriteMedicationRequestDtoList.add(favoriteMedicationRequestDto);
    }
    return favoriteMedicationRequestDtoList;
  }

  private Map<String, List<FavoriteDoseDto>> prepareFavoriteDoseMap(List<FavoriteDose> favoriteDoseList) {
    Map<String, List<FavoriteDoseDto>> doseMap = new HashMap<>();
    for (FavoriteDose favoriteDose : favoriteDoseList) {
      List<FavoriteDoseDto> doseDtoList = new ArrayList<>();
      for (FavoriteDose temp : favoriteDoseList) {
        if (favoriteDose.getReferenceId().equals(temp.getReferenceId())) {
          doseDtoList.add(mapFavoriteDoseDto(temp));
        }
      }
      doseMap.put(favoriteDose.getReferenceId(), doseDtoList);
    }
    return doseMap;
  }

  private Map<String, List<FavoriteMedicationDto>> prepareFavoriteMedicationMap(List<FavoriteMedication> favoriteMedicationList) {
    Map<String, List<FavoriteMedicationDto>> medicationMap = new HashMap<>();
    for (FavoriteMedication favoriteMedication : favoriteMedicationList) {
      List<FavoriteMedicationDto> medicationDtoList = new ArrayList<>();
      for (FavoriteMedication temp : favoriteMedicationList) {
        if (favoriteMedication.getReferenceId().equals(temp.getReferenceId())) {
          medicationDtoList.add(mapFavoriteMedicationDto(temp));
        }
      }
      medicationMap.put(favoriteMedication.getReferenceId(), medicationDtoList);
    }
    return medicationMap;
  }

  private List<FavoriteDose> getFavoriteDoseList(List<String> doseIds) {
    final QFavoriteDose d = QFavoriteDose.favoriteDose;
    final JPAQuery<FavoriteDose> query = new JPAQuery<>(entityManager);
    return query.from(d)
        .where(d.id.in(doseIds))
        .orderBy(d.doseSequence.asc())
        .fetch();
  }

  private List<FavoriteMedication> getFavoriteMedicationWithPage(Predicate predicate, Pageable pageable, JPAQuery<FavoriteMedication> query) {
    final QFavoriteMedication md = QFavoriteMedication.favoriteMedication;
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteMedication.class));
    return querydsl.applySorting(pageable.getSort(), query).from(md)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .orderBy(md.medicationSequence.asc())
        .fetch();
  }

  private List<FavoriteMedication> getFavoriteMedicationList(Predicate predicate, Sort sort) {
    final QFavoriteMedication md = QFavoriteMedication.favoriteMedication;
    final JPAQuery<FavoriteMedication> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(FavoriteMedication.class));
    return querydsl.applySorting(sort, query).from(md)
        .where(predicate)
        .orderBy(md.medicationSequence.asc())
        .fetch();
  }

  private List<FavoriteMedicationDose> getFavoriteMedicationDoseList(Predicate predicate, List<String> medicationIds) {
    final QFavoriteMedication m = QFavoriteMedication.favoriteMedication;
    final QFavoriteMedicationDose md = QFavoriteMedicationDose.favoriteMedicationDose;
    final QFavoriteDose d = new QFavoriteDose("d");
    final JPAQuery<FavoriteMedicationDose> query = new JPAQuery<>(entityManager);
    return query.from(md)
        .leftJoin(md.favoriteMedication, m).fetchJoin()
        .leftJoin(md.favoriteDose, d).fetchJoin()
        .where(md.favoriteMedicationId.in(medicationIds))
        .where(predicate)
        .orderBy(m.createdDate.asc())
        .orderBy(d.createdDate.asc())
        .orderBy(m.medicationSequence.asc())
        .orderBy(d.doseSequence.asc())
        .fetch();
  }

//  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
//    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDtoList.get(0).getFavoriteDoseDto();
//    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
//    favoriteDoseDto.setId(favoriteDose.getId());
//    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
//    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());
//
//    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationDoseDtoList.stream()
//        .map(favoriteMedicationDoseDto -> {
//          favoriteMedicationDoseDto.getFavoriteMedicationDto().setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
//          return favoriteMedicationDoseDto.getFavoriteMedicationDto();
//        }).collect(Collectors.toList());
//    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationDtoList.stream()
//        .map(favoriteMedicationDto -> mapFavoriteMedication(favoriteMedicationDto)).collect(Collectors.toList()));
//    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDto(favoriteMedication)).collect(Collectors.toList());
//
//    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
//    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtoList(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));
//
//    for (FavoriteMedicationDoseDto favoriteMedicationDoseDto : finalFavoriteMedicationDoseDtoList) {
//      for (FavoriteMedicationDto favoriteMedicationDto : savedFavoriteMedicationDtoList) {
//        if (favoriteMedicationDoseDto.getFavoriteMedicationId().equals(favoriteMedicationDto.getId())) {
//          favoriteMedicationDoseDto.setFavoriteMedicationDto(favoriteMedicationDto);
//          favoriteMedicationDoseDto.setFavoriteDoseDto(favoriteDoseDto);
//        }
//      }
//    }
//
//    return FavoriteMedicationRequestResponseDto.builder()
//        .favoriteMedicationDoseDtoList(finalFavoriteMedicationDoseDtoList)
//        .build();
//  }
//
//  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
//    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDtoList.get(0).getFavoriteMedicationDto();
//    favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
//    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
//    favoriteMedicationDto.setId(favoriteMedication.getId());
//    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
//    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());
//
//    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationDoseDtoList.stream().map(favoriteMedicationDoseDto -> favoriteMedicationDoseDto.getFavoriteDoseDto()).collect(Collectors.toList());
//    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(favoriteDoseDtoList.stream().map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
//    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());
//
//    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
//    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtoList(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));
//
//    for (FavoriteMedicationDoseDto favoriteMedicationDoseDto : finalFavoriteMedicationDoseDtoList) {
//      for (FavoriteDoseDto favoriteDoseDto : savedFavoriteDoseDtoList) {
//        if (favoriteMedicationDoseDto.getFavoriteDoseId().equals(favoriteDoseDto.getId())) {
//          favoriteMedicationDoseDto.setFavoriteMedicationDto(favoriteMedicationDto);
//          favoriteMedicationDoseDto.setFavoriteDoseDto(favoriteDoseDto);
//        }
//      }
//    }
//
//    return FavoriteMedicationRequestResponseDto.builder()
//        .favoriteMedicationDoseDtoList(finalFavoriteMedicationDoseDtoList)
//        .build();
//  }
//
//  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(FavoriteMedicationDoseDto favoriteMedicationDoseDto) {
//    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDto.getFavoriteDoseDto();
//    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
//    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDto.getFavoriteMedicationDto();
//    favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
//    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
//    FavoriteMedicationDose favoriteMedicationDose = favoriteMedicationDoseRepository.save(mapFavoriteMedicationDose(favoriteMedication, favoriteDose));
//
//    favoriteDoseDto.setId(favoriteDose.getId());
//    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
//    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());
//
//    favoriteMedicationDto.setId(favoriteMedication.getId());
//    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
//    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());
//
//    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = new ArrayList<>();
//    favoriteMedicationDoseDto.setId(favoriteMedicationDose.getId());
//    favoriteMedicationDoseDto.setFavoriteMedicationId(favoriteMedication.getId());
//    favoriteMedicationDoseDto.setFavoriteDoseId(favoriteDose.getId());
//
//    favoriteMedicationDoseDtoList.add(favoriteMedicationDoseDto);
//
//    return FavoriteMedicationRequestResponseDto.builder()
//        .favoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList)
//        .build();
//  }
}
