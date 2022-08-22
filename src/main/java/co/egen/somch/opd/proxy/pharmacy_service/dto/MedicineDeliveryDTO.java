package co.egen.somch.opd.proxy.pharmacy_service.dto;

import co.egen.somch.opd.proxy.pharmacy_service.enums.DeliveryStatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MedicineDeliveryDTO {

  private String id;

  private String deliveryNcId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime deliveryDate;

  private String prescriptionId;
  private String prescriptionNcId;

  private String patientId;
  private String patientNcId;
  private String patientName;

  @Enumerated(EnumType.STRING)
  private DeliveryStatusEnum deliveryStatus;

  private List<MedicineDeliveryDetailDTO> medicineDeliveryDetailDTOList;
}
