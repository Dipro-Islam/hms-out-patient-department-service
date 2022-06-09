package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteMedicationDoseDto {
  private String id;
  private FavoriteMedicationDto favoriteMedicationDto;
  private String favoriteMedicationId;
  private FavoriteDoseDto favoriteDoseDto;
  private String favoriteDoseId;
}
