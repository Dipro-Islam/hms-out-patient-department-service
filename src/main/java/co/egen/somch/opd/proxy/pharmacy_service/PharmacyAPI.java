package co.egen.somch.opd.proxy.pharmacy_service;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.service.ProxyConfiguration;
import co.egen.somch.opd.proxy.pharmacy_service.dto.MedicineDeliveryDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "pharmacy-service",
  fallbackFactory = PharmacyAPIFallbackFactory.class,
  configuration = ProxyConfiguration.class)
public interface PharmacyAPI {

  @PostMapping("/api/v1/pharmacy/medicine-delivery")
  @PreAuthorize("hasAnyRole('system-admin')")
  ResponseEntity<ApiResponse<MedicineDeliveryDTO>> saveMedicineDelivery(
    @RequestBody MedicineDeliveryDTO medicineDeliveryDTO
    );

}
