package co.egen.somch.opd.proxy.pharmacy_service.support;


import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseCode;
import co.egen.somch.common.utill.ErrorUtil;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.proxy.pharmacy_service.PharmacyApi;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import feign.FeignException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

@Component
@AllArgsConstructor
public class PharmacySupport {

  private final PharmacyApi pharmacyApi;

  public MedicineDeliveryDto saveMedicineDelivery(MedicineDeliveryDto medicineDeliveryWithDetailDto) {
    ApiResponse<MedicineDeliveryDto> medicineDeliveryDtoApiResponse
      = pharmacyApi.saveMedicineDelivery(medicineDeliveryWithDetailDto).getBody();
    return Optional.of(medicineDeliveryDtoApiResponse.getData())
      .orElseThrow(() -> new UserInformException("MedicineDelivery save failed."));
  }

  public MedicineDeliveryDto updateMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
      return pharmacyApi.updateMedicineDelivery(medicineDeliveryDto).getBody().getData();
  }

}
