package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedicationDoseSearchDto extends SearchDto {
  private String prescriptionId;
  private String prescriptionMedicationId;
  private String prescriptionDoseId;
  private String patientId;
  private String patientRegId;
  private String prescribedById;
  private String prescribedByName;
}
