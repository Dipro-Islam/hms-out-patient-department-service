package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.opd_service.FavoriteDoseDto;
import co.egen.somch.common.dto.opd_service.FavoriteMedicationDto;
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
public class FavoriteMedicationRequestDto {
  private List<FavoriteMedicationDto> favoriteMedicationDtoList;
  private List<FavoriteDoseDto> favoriteDoseDtoList;
}
