package co.egen.somch.opd.proxy.pharmacy_service;

import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "pharmacy-service", fallbackFactory = PharmacyAPIFallbackFactory.class,
  configuration = FeignProxyConfig.class)
public interface PharmacyAPI {

  @PostMapping(OpdMicroServiceUsingFeignApi.PharmacyAPISaveMedicineDelivery)
  ResponseEntity<ApiResponse<MedicineDeliveryDto>> saveMedicineDelivery(
    @RequestBody MedicineDeliveryDto medicineDeliveryDTO);

}
