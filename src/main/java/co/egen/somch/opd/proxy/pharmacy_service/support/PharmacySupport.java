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
  private final ErrorUtil errorUtil;


  public MedicineDeliveryDto saveMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
    ApiResponse<MedicineDeliveryDto> medicineDeliveryDtoApiResponse = pharmacyApi.saveMedicineDelivery(medicineDeliveryDto).getBody();
    return Optional.of(medicineDeliveryDtoApiResponse.getData()).orElseThrow(() -> new RuntimeException("MedicineDelivery save failed."));
  }

  //todo implement
  public MedicineDeliveryDto updateMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
    try {
      ApiResponse<MedicineDeliveryDto> medicineDeliveryDtoApiResponse = pharmacyApi.updateMedicineDelivery(medicineDeliveryDto).getBody();
      return medicineDeliveryDtoApiResponse.getData();
    } catch (FeignException.InternalServerError ise) {
      if (this.errorUtil.isUserInformException(ise)) {
        throw new UserInformException(this.errorUtil.getUserInformException(ise));
      } else {
        throw new UserInformException("Unexpected error occurred, contact to your system administrator");
      }
    }
  }


}
