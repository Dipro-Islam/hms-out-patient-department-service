package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedicationSearchDto extends SearchDto {
  private String prescriptionNcId;
  private List<String> prescriptionNcIdList;
  private String prescriptionId;
  private List<String> prescriptionIdList;
  private String patientRegId;
  private List<String> patientRegIdList;
  private String admissionId;
  private String itemId;
  private String itemName;
  private String opdLookupDetailNcId; //lookupDetail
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
  private LocalDate createdDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate createdDateTo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate lastModifiedDateFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDate lastModifiedDateTo;
}
