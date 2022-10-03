package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FavoriteMedicationSearchDto extends SearchDto {
  private String doctorId;
  private String departmentId;
  private String genericName;
  private String medicineName;
}
