package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.MedicationType;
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
public class PrescriptionMedicationDto {
  private String id;
  private String prescriptionNcId;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String prescribedById;
  private String prescribedByName;
  private String patientId;
  private String patientRegId;
  private String admissionId;

  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;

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
  private String detailNote;
  private Integer medicationSequence;
  private String medicationReferenceId;

  private List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
