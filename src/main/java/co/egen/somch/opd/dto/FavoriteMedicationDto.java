package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.MedicationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteMedicationDto {
  private String id;
  @Enumerated(EnumType.STRING)
  private MedicationTypeEnum medicationType;
  private String itemId;//lookup
  private String itemName;//lookup
  private String doctorId;
  private String departmentId;
  private String departmentName;
  private String medicinePackTypeId;
  private String medicinePackTypeName;
  private String genericId;
  private String genericName;
  private String brandId;
  private String brandName;
  private String routeId;
  private String routeName;
  private Boolean continueIndicator;
  private String detailNote;
  private Integer medicationSequence;
  private String medicationReferenceId;
  private List<FavoriteMedicationDoseDto> favoriteMedicationDoseDtoList;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
