package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.OtNoteType;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionDetailSearchDto extends SearchDto {
  private String prescriptionId;
  private String admissionId;
  private String headId;
  private String prescriptionData;
  private String finding;
  private String quantity;
  private Integer billingIndicator;
  private Integer dentalTreatmentStep;
  private String reportDeliveryStatus;
  private String dentalTreatmentPlan;
  @Enumerated(EnumType.STRING)
  private OtNoteType otNoteType;
  private String otRequestId;
  private String updatePrescriptionData;
}
