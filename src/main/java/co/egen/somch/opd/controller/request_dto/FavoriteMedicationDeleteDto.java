package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FavoriteMedicationDeleteDto {
  private String medicationId;
  private String doseId;
  private String referenceId;
}
