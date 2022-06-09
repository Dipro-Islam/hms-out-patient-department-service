package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.dto.FavoriteDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.FavoriteMedicationPredicateService.getFavoriteMedicationPredicate;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.*;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedication;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedicationDto;

@Service
@AllArgsConstructor
public class FavoriteMedicationService {
  private final EntityManager entityManager;
  private final FavoriteMedicationRepository favoriteMedicationRepository;
  private final FavoriteDoseRepository favoriteDoseRepository;
  private final FavoriteMedicationDoseRepository favoriteMedicationDoseRepository;

  @Transactional
  public FavoriteMedicationRequestResponseDto saveFavoriteMedication(FavoriteMedicationRequestResponseDto favoriteMedicationRequestResponseDto) {
    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationRequestResponseDto.getFavoriteMedicationDtoList();
    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationRequestResponseDto.getFavoriteDoseDtoList();
    if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() == 1) {
      return prepareResponseFavoriteMedicationRequestDto(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() > 1 && favoriteDoseDtoList.size() == 1) {
      return prepareFavoriteMedicationRequestDtoWithMultipleMedication(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() > 1) {
      return prepareFavoriteMedicationRequestDtoWithMultipleDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    }
    return FavoriteMedicationRequestResponseDto.builder().build();
  }

  public Page<FavoriteMedicationRequestResponseDto> searchFavoriteMedicationList(FavoriteMedicationSearchDto searchDto) {
    Predicate predicate = getFavoriteMedicationPredicate(searchDto);
    List<FavoriteMedication> favoriteMedicationList = getFavoriteMedications(predicate);
    List<FavoriteMedicationDose> favoriteMedicationDoseList = getFavoriteMedicationDoses(predicate);
    List<String> doseIds = favoriteMedicationDoseList.stream().map(favoriteMedicationDose -> favoriteMedicationDose.getFavoriteDoseId()).collect(Collectors.toList());
    List<FavoriteDose> favoriteDoseList = getFavoriteDoses(doseIds);




//    return new PageImpl<>(resultList);
    return null;
  }

  private List<FavoriteDose> getFavoriteDoses(List<String> doseIds) {
    final QFavoriteDose d = QFavoriteDose.favoriteDose;
    final JPAQuery<FavoriteDose> query = new JPAQuery<>(entityManager);
    return query.from(d)
        .where(d.id.in(doseIds))
        .fetch();
  }

  private List<FavoriteMedication> getFavoriteMedications(Predicate predicate) {
    final QFavoriteMedication md = QFavoriteMedication.favoriteMedication;
    final JPAQuery<FavoriteMedication> query = new JPAQuery<>(entityManager);
    return query.from(md)
        .where(predicate)
        .fetch();
  }

  private List<FavoriteMedicationDose> getFavoriteMedicationDoses(Predicate predicate) {
    final QFavoriteMedicationDose md = QFavoriteMedicationDose.favoriteMedicationDose;
    final QFavoriteMedication m = new QFavoriteMedication("m");
    final QFavoriteDose d = new QFavoriteDose("d");
    final JPAQuery<FavoriteMedicationDose> query = new JPAQuery<>(entityManager);
    return query.from(md)
        .leftJoin(m).fetchJoin()
        .leftJoin(d).fetchJoin()
        .where(predicate)
        .fetch();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestDtoWithMultipleMedication(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    FavoriteDoseDto favoriteDoseDto = favoriteDoseDtoList.get(0);
    favoriteDoseDto.setDoseReferenceId(referenceId);
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    AtomicInteger i = new AtomicInteger(0);
    favoriteMedicationDtoList = favoriteMedicationDtoList.stream().map(favoriteMedicationDto -> {
          favoriteMedicationDto.setMedicationSequence(i.getAndIncrement());
          favoriteMedicationDto.setMedicationReferenceId(referenceId);
          return favoriteMedicationDto;
        }
    ).collect(Collectors.toList());
    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapFavoriteMedication(favoriteMedicationDto)).collect(Collectors.toList()));
    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtos(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());
    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = favoriteMedicationList.stream().map(favoriteMedication -> {
      FavoriteMedicationDto dto = mapFavoriteMedicationDto(favoriteMedication);
      dto.setFavoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList);
      return dto;
    }).collect(Collectors.toList());
    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(savedFavoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestDtoWithMultipleDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDtoList.get(0);
    favoriteMedicationDto.setMedicationSequence(1);
    favoriteMedicationDto.setMedicationReferenceId(referenceId);
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(
        favoriteDoseDtoList.stream().map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtos(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());
    favoriteMedicationDto.setFavoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList);
    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(savedFavoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareResponseFavoriteMedicationRequestDto(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    FavoriteDoseDto favoriteDoseDto = favoriteDoseDtoList.get(0);
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDtoList.get(0);
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    FavoriteMedicationDose favoriteMedicationDose = favoriteMedicationDoseRepository.save(mapFavoriteMedicationDose(favoriteMedication, favoriteDose));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = new ArrayList<>();
    FavoriteMedicationDoseDto favoriteMedicationDoseDto = mapFavoriteMedicationDoseDto(favoriteMedicationDose);
    favoriteMedicationDoseDtoList.add(favoriteMedicationDoseDto);
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());
    favoriteMedicationDto.setFavoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList);
    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }
}
