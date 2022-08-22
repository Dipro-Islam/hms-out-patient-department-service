package co.egen.somch.opd.proxy.pharmacy_service.dto;

import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.opd.proxy.pharmacy_service.enums.DeliveryStatusEnum;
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
@AllArgsConstructor
@NoArgsConstructor
public class MedicineDeliveryDetailDTO {
  private String id;

  @Enumerated(EnumType.STRING)
  private MedicationType medicationType;

  private String prescriptionMedicationId;
  //private InventoryItemDto inventoryItemDto;
  private String inventoryItemId;
  private String inventoryItemName;
  private String genericId;
  private String genericName;
  private Double totalMedicineQuantity;

  private Integer medicationSequence;
  private String medicationReferenceId;

  private String unitOfMeasure;
  private Double givenMedicineQuantity;
  private String givenMedicineUnitOfMeasure;
  //private InventoryItemDto replaceMedicineDto;
  private String replaceMedicineId;
  private String replaceMedicineName;
  private Double givenReplaceMedicineQuantity;
  //private StoreDTO storeDTO;
  private String storeId;
  private String storeName;
  private MedicineDeliveryDTO medicineDeliveryDTO;
  private String medicineDeliveryId;

  @Enumerated(EnumType.STRING)
  private DeliveryStatusEnum deliveryStatus;

}
