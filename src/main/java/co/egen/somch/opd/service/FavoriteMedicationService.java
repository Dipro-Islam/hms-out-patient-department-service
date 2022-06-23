package co.egen.somch.opd.service;

import co.egen.somch.common.service.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.common.dto.opd_service.FavoriteDoseDto;
import co.egen.somch.common.dto.opd_service.FavoriteMedicationDoseDto;
import co.egen.somch.common.dto.opd_service.FavoriteMedicationDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.FavoriteMedicationPredicateService.getFavoriteMedicationPredicate;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.mapFavoriteMedicationDose;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.mapFavoriteMedicationDoseDtoList;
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
  public FavoriteMedicationRequestResponseDto saveFavoriteMedication(FavoriteMedicationRequestResponseDto favoriteMedicationRequestResponseDto) {
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = favoriteMedicationRequestResponseDto.getFavoriteMedicationDoseDtoList();
    MedicationType medicationType = favoriteMedicationDoseDtoList.get(0).getFavoriteMedicationDto().getMedicationType();
    if (favoriteMedicationDoseDtoList.size() == 1 && MedicationType.SINGLE_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
      return prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(favoriteMedicationDoseDtoList.get(0));
    } else if (favoriteMedicationDoseDtoList.size() > 1 && MedicationType.MULTI_MEDICATION_SINGLE_DOSE.equals(medicationType)) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(favoriteMedicationDoseDtoList);
    } else if (favoriteMedicationDoseDtoList.size() > 1 && MedicationType.SINGLE_MEDICATION_MULTI_DOSE.equals(medicationType)) {
      return prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(favoriteMedicationDoseDtoList);
    }
    return FavoriteMedicationRequestResponseDto.builder().build();
  }

  public Page<FavoriteMedicationDoseDto> searchFavoriteMedicationList(FavoriteMedicationSearchDto searchDto) {
    Predicate predicate = getFavoriteMedicationPredicate(searchDto);
    List<FavoriteMedicationDose> favoriteMedicationDoseList = getFavoriteMedicationDoses(predicate);
    List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtoList(favoriteMedicationDoseList);
    for (FavoriteMedicationDose favoriteMedicationDose : favoriteMedicationDoseList) {
      for (FavoriteMedicationDoseDto favoriteMedicationDoseDto : favoriteMedicationDoseDtoList) {
        if (favoriteMedicationDoseDto.getId().equals(favoriteMedicationDose.getId())) {
          favoriteMedicationDoseDto.setFavoriteDoseDto(mapFavoriteDoseDto(favoriteMedicationDose.getFavoriteDose()));
          favoriteMedicationDoseDto.setFavoriteMedicationDto(mapFavoriteMedicationDto(favoriteMedicationDose.getFavoriteMedication()));
        }
      }
    }
    return new PageImpl<>(favoriteMedicationDoseDtoList);
  }

  private List<FavoriteMedicationDose> getFavoriteMedicationDoses(Predicate predicate) {
    final QFavoriteMedication m = QFavoriteMedication.favoriteMedication;
    final QFavoriteMedicationDose md = QFavoriteMedicationDose.favoriteMedicationDose;
    final QFavoriteDose d = new QFavoriteDose("d");
    final JPAQuery<FavoriteMedicationDose> query = new JPAQuery<>(entityManager);
    return query.from(md)
        .leftJoin(md.favoriteMedication, m).fetchJoin()
        .leftJoin(md.favoriteDose, d).fetchJoin()
        .where(predicate)
        .orderBy(m.createdDate.asc())
        .orderBy(d.createdDate.asc())
        .orderBy(m.medicationSequence.asc())
        .orderBy(d.doseSequence.asc())
        .fetch();
  }

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleMedication(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDtoList.get(0).getFavoriteDoseDto();
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    favoriteDoseDto.setId(favoriteDose.getId());
    favoriteDoseDto.setCreatedDate(favoriteDose.getCreatedDate());
    favoriteDoseDto.setLastModifiedDate(favoriteDose.getLastModifiedDate());

    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationDoseDtoList.stream()
        .map(favoriteMedicationDoseDto -> {
          favoriteMedicationDoseDto.getFavoriteMedicationDto().setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
          return favoriteMedicationDoseDto.getFavoriteMedicationDto();
        }).collect(Collectors.toList());
    List<FavoriteMedication> favoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationDtoList.stream()
        .map(favoriteMedicationDto -> mapFavoriteMedication(favoriteMedicationDto)).collect(Collectors.toList()));
    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDto(favoriteMedication)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtoList(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));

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

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithMultipleDose(List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList) {
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDtoList.get(0).getFavoriteMedicationDto();
    favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
    FavoriteMedication favoriteMedication = favoriteMedicationRepository.save(mapFavoriteMedication(favoriteMedicationDto));
    favoriteMedicationDto.setId(favoriteMedication.getId());
    favoriteMedicationDto.setCreatedDate(favoriteMedication.getCreatedDate());
    favoriteMedicationDto.setLastModifiedDate(favoriteMedication.getLastModifiedDate());

    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationDoseDtoList.stream().map(favoriteMedicationDoseDto -> favoriteMedicationDoseDto.getFavoriteDoseDto()).collect(Collectors.toList());
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(favoriteDoseDtoList.stream().map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());

    List<FavoriteMedicationDose> favoriteMedicationDoseList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteMedicationDose(favoriteMedication, favoriteDose)).collect(Collectors.toList());
    List<FavoriteMedicationDoseDto> finalFavoriteMedicationDoseDtoList = mapFavoriteMedicationDoseDtoList(favoriteMedicationDoseRepository.saveAll(favoriteMedicationDoseList));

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

  private FavoriteMedicationRequestResponseDto prepareFavoriteMedicationRequestResponseDtoWithSingleMedicationAndDose(FavoriteMedicationDoseDto favoriteMedicationDoseDto) {
    FavoriteDoseDto favoriteDoseDto = favoriteMedicationDoseDto.getFavoriteDoseDto();
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDoseDto.getFavoriteMedicationDto();
    favoriteMedicationDto.setDoctorId(currentEmployeeProvider.getCurrentEmployee().getUserId());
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

    return FavoriteMedicationRequestResponseDto.builder()
        .favoriteMedicationDoseDtoList(favoriteMedicationDoseDtoList)
        .build();
  }
}
