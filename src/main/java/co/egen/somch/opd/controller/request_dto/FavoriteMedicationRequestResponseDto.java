package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.dto.FavoriteDoseDto;
import co.egen.somch.opd.dto.FavoriteMedicationDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteMedicationRequestResponseDto {
  private List<FavoriteMedicationDto> favoriteMedicationDtoList;
  private List<FavoriteDoseDto> favoriteDoseDtoList;
}
