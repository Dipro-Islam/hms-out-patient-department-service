package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestDto;
import co.egen.somch.opd.dto.FavoriteDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDto;
import co.egen.somch.opd.entity.FavoriteDose;
import co.egen.somch.opd.entity.FavoriteMedication;
import co.egen.somch.opd.entity.FavoriteMedicationDose;
import co.egen.somch.opd.repository.FavoriteDoseRepository;
import co.egen.somch.opd.repository.FavoriteMedicationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDose;
import static co.egen.somch.opd.service.transform.FavoriteDoseTransform.mapFavoriteDoseDto;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedication;
import static co.egen.somch.opd.service.transform.FavoriteMedicationTransform.mapFavoriteMedicationDto;

@Service
@AllArgsConstructor
public class FavoriteMedicationService {
  private final FavoriteMedicationRepository favoriteMedicationRepository;
  private final FavoriteDoseRepository favoriteDoseRepository;

  @Transactional
  public FavoriteMedicationRequestDto saveFavoriteMedication(FavoriteMedicationRequestDto favoriteMedicationRequestDto) {
    List<FavoriteMedication> favoriteMedicationList = new ArrayList<>();
    List<FavoriteMedicationDto> favoriteMedicationDtoList = favoriteMedicationRequestDto.getFavoriteMedicationDtoList();
    List<FavoriteDoseDto> favoriteDoseDtoList = favoriteMedicationRequestDto.getFavoriteDoseDtoList();
    List<FavoriteDose> favoriteDoseList = favoriteDoseRepository.saveAll(favoriteDoseDtoList.stream()
        .map(doseDto -> mapFavoriteDose(doseDto)).collect(Collectors.toList()));
    for (FavoriteMedicationDto favoriteMedicationDto : favoriteMedicationDtoList) {
      FavoriteMedication favoriteMedication = mapFavoriteMedication(favoriteMedicationDto);
      for (FavoriteDose favoriteDose : favoriteDoseList) {
        if (favoriteMedicationDto.getMixDoseReferenceId().equals(favoriteDose.getMixDoseReferenceId())) {
          favoriteMedication.getFavoriteMedicationDoseList().add(FavoriteMedicationDose.builder()
              .favoriteDose(favoriteDose)
              .favoriteMedication(favoriteMedication)
              .build());
        }
      }
      favoriteMedicationList.add(favoriteMedication);
    }
    List<FavoriteMedication> savedFavoriteMedicationList = favoriteMedicationRepository.saveAll(favoriteMedicationList);
    List<FavoriteMedicationDto> savedFavoriteMedicationDtoList = savedFavoriteMedicationList.stream().map(favoriteMedication -> mapFavoriteMedicationDto(favoriteMedication)).collect(Collectors.toList());
    List<FavoriteDoseDto> savedFavoriteDoseDtoList = favoriteDoseList.stream().map(favoriteDose -> mapFavoriteDoseDto(favoriteDose)).collect(Collectors.toList());
    return FavoriteMedicationRequestDto.builder()
        .favoriteMedicationDtoList(savedFavoriteMedicationDtoList)
        .favoriteDoseDtoList(savedFavoriteDoseDtoList)
        .build();
  }
}
