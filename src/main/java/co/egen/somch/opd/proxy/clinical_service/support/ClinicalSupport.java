package co.egen.somch.opd.proxy.clinical_service.support;


import co.egen.somch.common.dto.clinical_service.AdmissionRequestDto;
import co.egen.somch.common.dto.clinical_service.TransferRequestDto;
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

  public AdmissionRequestDto updateAdmissionRequest(AdmissionRequestDto admissionRequestDto) {
      return clinicalApi.updateAdmissionRequest(admissionRequestDto).getBody().getData();
  }

  public TransferRequestDto saveTransferRequest(TransferRequestDto transferRequestDto) {
    ApiResponse<TransferRequestDto> transferRequestDtoApiResponse = clinicalApi.saveTransferRequest(transferRequestDto).getBody();
    return Optional.of(transferRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Transfer Request save failed."));
  }

}
