package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionMedicationDoseSearchDto extends SearchDto {
  private String prescriptionId;
  private String prescriptionMedicationId;
  private String prescriptionDoseId;
  private String patientId;
  private String patientRegId;
  private String prescribedById;
  private String prescribedByName;
}
