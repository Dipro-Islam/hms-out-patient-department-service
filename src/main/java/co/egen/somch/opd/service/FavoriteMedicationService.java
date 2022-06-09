package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.dto.FavoriteDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.enums.MedicationType;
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
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.FavoriteMedicationPredicateService.getFavoriteMedicationPredicate;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.mapFavoriteMedicationDose;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.mapFavoriteMedicationDoseDtos;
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
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = favoriteMedicationRequestResponseDto.getFavoriteMedicationDoseDtoList();
    MedicationType medicationType = favoriteMedicationDoseDtoList.get(0).getFavoriteMedicationDto().getMedicationType();
    if (favoriteMedicationDoseDtoList.size() == 1 && MedicationType.SINGLE_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
      return prepareResponseFavoriteMedicationRequestDto(favoriteMedicationDoseDtoList.get(0));
    } else if (favoriteMedicationDoseDtoList.size() > 1 && MedicationType.MULTI_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
      return prepareFavoriteMedicationRequestDtoWithMultipleMedication(favoriteMedicationDoseDtoList);
    } else if (favoriteMedicationDoseDtoList.size() > 1 && MedicationType.SINGLE_MEDICATION_MULTI_DOSE.equals(medicationType)) {
      return prepareFavoriteMedicationRequestDtoWithMultipleDose(favoriteMedicationDoseDtoList);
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

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestDtoWithMultipleMedication(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDtoList.get(0).getFavoriteDoseDto();
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());

    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationDoseDtoList.stream().map(favoriteMedicationDoseDto -> favoriteMedicationDoseDto.getFavoriteMedicationDto()).collect(Collectors.toList());
    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapFavoriteMedication(favoriteMedicationDto)).collect(Collectors.toList()));
    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDto(favoriteMedication)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtos(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));

    for (FavoriteMedicationDoseDto favoriteMedicationDoseDto : finalFavoriteMedicationDoseDtoList) {
      for (FavoriteMedicationDto favoriteMedicationDto : savedFavoriteMedicationDtoList) {
        if (favoriteMedicationDoseDto.getFavoriteMedicationId().equals(favoriteMedicationDto.getId())) {
          favoriteMedicationDoseDto.setFavoriteMedicationDto(favoriteMedicationDto);
          favoriteMedicationDoseDto.setFavoriteDoseDto(favoriteDoseDto);
        }
      }
    }

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDoseDtoList(finalFavoriteMedicationDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestDtoWithMultipleDose(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDtoList.get(0).getFavoriteMedicationDto();
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());

    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationDoseDtoList.stream().map(favoriteMedicationDoseDto -> favoriteMedicationDoseDto.getFavoriteDoseDto()).collect(Collectors.toList());
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(favoriteDoseDtoList.stream().map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtos(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));
    favoriteMedicationDto.setFavoriteMedicationDoseDtoList(finalFavoriteMedicationDoseDtoList);

    for (FavoriteMedicationDoseDto favoriteMedicationDoseDto : finalFavoriteMedicationDoseDtoList) {
      for (FavoriteDoseDto favoriteDoseDto : savedFavoriteDoseDtoList) {
        if (favoriteMedicationDoseDto.getFavoriteDoseId().equals(favoriteDoseDto.getId())) {
          favoriteMedicationDoseDto.setFavoriteMedicationDto(favoriteMedicationDto);
          favoriteMedicationDoseDto.setFavoriteDoseDto(favoriteDoseDto);
        }
      }
    }

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDoseDtoList(finalFavoriteMedicationDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestResponseDto prepareResponseFavoriteMedicationRequestDto(FavoriteMedicationDoseDto favoriteMedicationDoseDto) {
    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDto.getFavoriteDoseDto();
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDto.getFavoriteMedicationDto();
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    FavoriteMedicationDose favoriteMedicationDose = favoriteMedicationDoseRepository.save(mapFavoriteMedicationDose(favoriteMedication, favoriteDose));

    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());

    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());

    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = new ArrayList<>();
    favoriteMedicationDoseDto.setId(favoriteMedicationDose.getId());
    favoriteMedicationDoseDto.setFavoriteMedicationId(favoriteMedication.getId());
    favoriteMedicationDoseDto.setFavoriteDoseId(favoriteDose.getId());

    favoriteMedicationDoseDtoList.add(favoriteMedicationDoseDto);
    favoriteMedicationDto.setFavoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList);

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList)
        .build();
  }
}
