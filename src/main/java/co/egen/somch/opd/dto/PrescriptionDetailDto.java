package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.OtNoteType;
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
  private Integer billingIndicator;
  private Integer dentalTreatmentStep;
  private String reportDeliveryStatus;
  private String dentalTreatmentPlan;
  @Enumerated(EnumType.STRING)
  private OtNoteType otNoteType;
  private String otRequestId;
  private String updatePrescriptionData;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  protected LocalDateTime lastModifiedDate;
}
