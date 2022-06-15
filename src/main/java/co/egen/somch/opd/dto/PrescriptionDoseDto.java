package co.egen.somch.opd.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDoseDto {
  private String id;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String prescriptionNcId;
  private String prescribedById;
  private String prescribedByName;
  private String patientId;
  private String patientRegId;
  private String admissionId;
  private String dosageQuantity;
  private String dosageId;
  private String dosageName;
  private Integer duration;
  private String durationUnitId; //lookup
  private String durationUnitName; //lookup
  private Double itemQuantity;
  private String instructionId; //lookup
  private String instructionName; //lookup
  private String strength;
  private String medicineNote;
  private Integer doseSequence;
  private String doseReferenceId;
  private Boolean continueIndicator;

  private List<PrescriptionMedicationDoseDto> prescriptionMedicationDoseDtoList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
