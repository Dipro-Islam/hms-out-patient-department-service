package co.egen.somch.opd.proxy.clinical_service.support;


import co.egen.somch.common.dto.clinical_service.AdmissionRequestDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.clinical_service.ClinicalApi;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class ClinicalSupport {

  private final ClinicalApi clinicalApi;

  public AdmissionRequestDto saveAdmissionRequest(AdmissionRequestDto admissionRequestDto) {
    ApiResponse<AdmissionRequestDto> admissionRequestDtoApiResponse = clinicalApi.saveAdmissionRequest(admissionRequestDto).getBody();
    return Optional.of(admissionRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Admission Request save failed."));
  }

 /* public MedicineDeliveryDto updateMedicineDelivery(MedicineDeliveryDto medicineDeliveryDto) {
      return pharmacyApi.updateMedicineDelivery(medicineDeliveryDto).getBody().getData();
  }*/

}
