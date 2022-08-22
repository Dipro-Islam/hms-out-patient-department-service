package co.egen.somch.opd.proxy.pharmacy_service.support;


import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.pharmacy_service.PharmacyAPI;

import co.egen.somch.opd.proxy.pharmacy_service.dto.MedicineDeliveryDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class PharmacySupport {
  private final PharmacyAPI pharmacyAPI;

  public PharmacySupport(PharmacyAPI pharmacyAPI) {
    this.pharmacyAPI = pharmacyAPI;
  }

  public MedicineDeliveryDTO saveMedicineDelivery(MedicineDeliveryDTO medicineDeliveryDTO) {
    ApiResponse<MedicineDeliveryDTO> apiRes = pharmacyAPI.saveMedicineDelivery(medicineDeliveryDTO).getBody();

    return Optional.of(apiRes.getData())
      .orElseThrow(
        () -> new RuntimeException("MedicineDelivery save failed.")
      );
  }

}
