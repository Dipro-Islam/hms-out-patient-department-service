package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.FavoriteType;
import lombok.*;
import org.springframework.lang.NonNull;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FavoriteSearchDto extends SearchDto {

  private String prescribedById;
  private String prescribedByName;
  private String departmentId;

  private String opdLookupDetailNcId;
  @NonNull
  private List<FavoriteType> favoriteEnumTypeList;
}
