package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.AllergySetup;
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
public class PatientAllergyDto {
  private String id;
  private String patientId;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  protected LocalDate allergyDate;
  private String doctorId;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private AllergySetupDto allergySetupDto;
  private String allergySetupId;
  private String allergyName;
  private String allergySeverityId;
  private String allergySeverityText;
  private String severityText;
  private String remarks;
}
