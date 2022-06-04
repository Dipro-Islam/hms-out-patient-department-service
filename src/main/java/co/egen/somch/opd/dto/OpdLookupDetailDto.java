package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.OpdLookupEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class OpdLookupDetailDto {
  private String id;
  private String name;
  private String description;
  private Integer serialNo;

  @NotEmpty
  @Enumerated(EnumType.STRING)
  private OpdLookupEnum lookupEnumKey;
  private String lookupEnumValue;

  private OpdLookupDetailDto parentOpdLookupDetailDto;
  private String parentId;
  private Boolean defaultIndicator;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;

  private Boolean enabled;
}
