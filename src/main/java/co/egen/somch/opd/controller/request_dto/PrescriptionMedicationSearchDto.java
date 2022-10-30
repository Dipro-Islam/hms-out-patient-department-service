package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionMedicationSearchDto extends SearchDto {
  private String id;
  private String prescriptionNcId;
  private List<String> prescriptionNcIdList;
  private String prescriptionId;
  private List<String> prescriptionIdList;
  private String patientRegId;
  private List<String> patientRegIdList;
  private String admissionId;
  @Enumerated(EnumType.STRING)
  private PackTypeEnum packTypeKey;
  private String packTypeValue;
  private String genericId;
  private String genericName;
  private String medicineId;
  private String medicineName;
  private String replaceMedicineId;
  private String replaceMedicineName;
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
