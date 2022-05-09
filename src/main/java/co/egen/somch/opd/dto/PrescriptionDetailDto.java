package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.enums.OtNoteType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionDetailDto {
  private String id;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String admissionId;
  private String headId; //department, Opd_service_item, Opd_setup_detail, reg_lookup-detail
  private String prescriptionData;
  private String finding;
  private String quantity;
  private String billingIndicator;
  private String dentalTreatmentStep;
  private Boolean reportDeliveryStatus;
  private String dentalTreatmentPlan;
  @Enumerated(EnumType.STRING)
  private OtNoteType otNoteType;
  private String otRequestId;
  private String updatePrescriptionData;
}
