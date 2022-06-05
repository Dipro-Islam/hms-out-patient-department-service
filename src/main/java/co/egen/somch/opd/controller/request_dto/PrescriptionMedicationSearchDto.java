package co.egen.somch.opd.controller.request_dto;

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
public class PrescriptionMedicationSearchDto {
  private String prescriptionNcId;
  private String prescriptionId;
  private String admissionId;
  private String itemId;
  private String itemName;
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
  private Boolean mixDoseIndicator;
  private String mixDoseReferenceId;
  private String mixMedicationSequence;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDateTo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDateTo;
}
