package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.OtNoteType;
import io.swagger.models.auth.In;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrescriptionDetailSearchDto implements Searchable {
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
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
