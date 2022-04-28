package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.DrugDiseaseInteraction;
import co.egen.somch.opd.entity.ItemDetail;
import co.egen.somch.opd.entity.OpdLookupDetail;
import co.egen.somch.opd.entity.Prescription;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientDrugDiseasesInteractionDto {
  private String id;
  private String patientId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dateOfDrugDisease;
  private String identifiedDoctor;
  private Prescription prescription;
  private String prescriptionId;
  private DrugDiseaseInteraction drugDiseaseInteraction;
  private String drugDiseaseInteractionId;
  private ItemDetail itemDetail;
  private String itemDetailId;
  private String drugName;
  private OpdLookupDetail opdLookupDetail;
  private String opdLookupDetailId;
  private String diseasesName;
  private String severityText;
  private String interactionAlertMessage;
  private String severityIndicator;
}
