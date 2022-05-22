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
public class FavoriteSetupDto {
  private String id;
  private String name;
  private String departmentId;
  private String departmentName;
  private String doctorId;
  private String favouriteItemId;
  private String favouriteValue;
  private String brandNameId;
  private String dosage;
  private String duration;
  private String medicineInstruction;
  private String route;
  private Boolean continueIndicator;
  private Double itemQuantity;
  private String strength;
  private String brandNameUniqueId;
  private String lookupId;
  private Integer departmentStatus;
  private String genericBarcode;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
