package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestDto;
import co.egen.somch.opd.dto.FavoriteDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDto;
import co.egen.somch.opd.entity.FavoriteDose;
import co.egen.somch.opd.entity.FavoriteMedication;
import co.egen.somch.opd.entity.FavoriteMedicationDose;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationDoseTransform.*;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedication;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedicationDto;

@Service
@AllArgsConstructor
public class FavoriteMedicationService {
  private final FavoriteMedicationRepository favoriteMedicationRepository;
  private final FavoriteDoseRepository favoriteDoseRepository;
  private final FavoriteMedicationDoseRepository favoriteMedicationDoseRepository;

  @Transactional
  public FavoriteMedicationRequestDto saveFavoriteMedication(FavoriteMedicationRequestDto favoriteMedicationRequestDto) {
    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationRequestDto.getFavoriteMedicationDtoList();
    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationRequestDto.getFavoriteDoseDtoList();
    if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() == 1) {
      return prepareResponseFavoriteMedicationRequestDto(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() > 1 && favoriteDoseDtoList.size() == 1) {
      return prepareFavoriteMedicationRequestDtoWithMultipleMedication(favoriteMedicationDtoList, favoriteDoseDtoList);
    } else if (favoriteMedicationDtoList.size() == 1 && favoriteDoseDtoList.size() > 1) {
      return prepareFavoriteMedicationRequestDtoWithMultipleDose(favoriteMedicationDtoList, favoriteDoseDtoList);
    }
    return FavoriteMedicationRequestDto.builder().build();
  }

  private FavoriteMedicationRequestDto prepareFavoriteMedicationRequestDtoWithMultipleMedication(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    FavoriteDoseDto favoriteDoseDto = favoriteDoseDtoList.get(0);
    FavoriteDose favoriteDose = favoriteDoseRepository.save(mapFavoriteDose(favoriteDoseDto));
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
    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(savedFavoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestDto prepareFavoriteMedicationRequestDtoWithMultipleDose(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
    FavoriteMedicationDto favoriteMedicationDto = favoriteMedicationDtoList.get(0);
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
    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(savedFavoriteDoseDtoList)
        .build();
  }

  private FavoriteMedicationRequestDto prepareResponseFavoriteMedicationRequestDto(List<FavoriteMedicationDto> favoriteMedicationDtoList, List<FavoriteDoseDto> favoriteDoseDtoList) {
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
    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(favoriteMedicationDtoList)
        .favoriteDoseDtoList(favoriteDoseDtoList)
        .build();
  }
}
