package co.egen.somch.opd.proxy.pharmacy_service;

import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class PharmacyApiFallback implements FallbackFactory<PharmacyApi> {

  private final ApiResponseEntityFactory responseFactory;

  @Autowired
  public PharmacyApiFallback(ApiResponseEntityFactory responseFactory) {
    this.responseFactory = responseFactory;
  }

  @Override
  public PharmacyApi create(Throwable cause) {
    /*return new PharmacyApi() {
      @Override
      public ResponseEntity<ApiResponse<MedicineDeliveryDto>> saveMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
        return responseFactory.errorResponse("MedicineDeliveryDTO of pharmacy_service ERROR");
      }

    };*/
    return null;
  }
}
