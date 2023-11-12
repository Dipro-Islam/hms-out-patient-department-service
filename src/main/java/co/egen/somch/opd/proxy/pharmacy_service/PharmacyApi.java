package co.egen.somch.opd.proxy.pharmacy_service;

import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;

import co.egen.somch.opd.entity.Prescription;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "pharmacy-service", configuration = FeignProxyConfig.class)
public interface PharmacyApi {

  @PostMapping(OpdMicroServiceUsingFeignApi.PharmacyAPISavesWithMedicineDeliveryDto)
  ResponseEntity<ApiResponse<MedicineDeliveryDto>> saveMedicineDelivery(
    @RequestBody MedicineDeliveryDto medicineDeliveryWithDetailDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.PharmacyAPIUpdateWithMedicineDeliveryDto)
  ResponseEntity<ApiResponse<MedicineDeliveryDto>> updateMedicineDelivery(
    @RequestBody MedicineDeliveryDto medicineDeliveryDto);

}
