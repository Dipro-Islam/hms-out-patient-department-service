package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.FavoriteType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.lang.NonNull;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteSearchDto {
  private String doctorId;
  private String departmentId;
  @NonNull
  @Enumerated(EnumType.STRING)
  private FavoriteType favoriteType;
}
