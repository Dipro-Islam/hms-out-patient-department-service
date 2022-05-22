package co.egen.somch.opd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class DynamicGroupDetailDto {
  private String id;
  private DynamicGroupDto dynamicGroupDto;
  private String dynamicGroupId;
  private String detailText;
  private String description;
  private Integer serialNo;
  private Boolean defaultIndicator;
  private Boolean valueTypeIndicator;
  private DynamicGroupDetailDto parentDynamicGroupDetailDto;
  private String parentDynamicGroupDetailId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
