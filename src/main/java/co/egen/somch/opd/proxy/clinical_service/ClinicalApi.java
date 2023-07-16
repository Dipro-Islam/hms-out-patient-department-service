package co.egen.somch.opd.proxy.clinical_service;

import co.egen.somch.common.dto.clinical_service.AdmissionRequestDto;
import co.egen.somch.common.dto.clinical_service.TransferRequestDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "clinical-service", configuration = FeignProxyConfig.class)
public interface ClinicalApi {

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAdmissionRequest)
  ResponseEntity<ApiResponse<AdmissionRequestDto>> saveAdmissionRequest(
    @RequestBody AdmissionRequestDto admissionRequestDto);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAdmissionRequest)
  ResponseEntity<ApiResponse<AdmissionRequestDto>> updateAdmissionRequest(
    @RequestBody AdmissionRequestDto admissionRequestDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveTransferRequest)
  ResponseEntity<ApiResponse<TransferRequestDto>> saveTransferRequest(
    @RequestBody TransferRequestDto transferRequestDto);


}
