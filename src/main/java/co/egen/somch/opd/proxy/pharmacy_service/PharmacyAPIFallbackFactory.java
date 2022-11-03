package co.egen.somch.opd.proxy.pharmacy_service;

import co.egen.somch.common.dto.pharmacy_service.MedicineDeliveryDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.proxy.pharmacy_service.PharmacyAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PharmacyAPIFallbackFactory implements FallbackFactory<PharmacyAPI> {

  private final ApiResponseEntityFactory responseFactory;

  @Autowired
  public PharmacyAPIFallbackFactory(ApiResponseEntityFactory responseFactory) {
    this.responseFactory = responseFactory;
  }

  @Override
  public PharmacyAPI create(Throwable cause) {
    return new PharmacyAPI() {
      @Override
      public ResponseEntity<ApiResponse<MedicineDeliveryDto>> saveMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
        return responseFactory.errorResponse("MedicineDeliveryDTO of pharmacy_service ERROR");
      }

    };
  }
}
