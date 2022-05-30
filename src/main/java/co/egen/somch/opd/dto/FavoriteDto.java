package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.FavoriteType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.NonNull;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteDto {
  private String id;
  private String favouriteItemId;//lookup
  private String favouriteItemName;//lookup
  private Integer duration;
  private String durationUnitId; //lookup
  private String durationUnitName; //lookup
  private String doctorId;
  private String departmentId;
  private String departmentName;
  @NonNull
  @Enumerated(EnumType.STRING)
  private FavoriteType favoriteType;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
