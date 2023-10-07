package co.egen.somch.opd.proxy.clinical_service;

import co.egen.somch.common.dto.clinical_service.*;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "clinical-service", configuration = FeignProxyConfig.class)
public interface ClinicalApi {

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAdmissionRequest)
  ResponseEntity<ApiResponse<AdmissionRequestDto>> saveAdmissionRequest(
    @RequestBody AdmissionRequestDto admissionRequestDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISearchAdmissionInfo)
  ResponseEntity<ApiResponse<PatientAdmissionInfoDto>> getOneAdmissionInfoByPatient(
    @RequestBody PatientAdmissionInfoSearchDto patientAdmissionInfoSearchDto);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAdmissionRequest)
  ResponseEntity<ApiResponse<AdmissionRequestDto>> updateAdmissionRequest(
    @RequestBody AdmissionRequestDto admissionRequestDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveTransferRequest)
  ResponseEntity<ApiResponse<TransferRequestDto>> saveTransferRequest(
    @RequestBody TransferRequestDto transferRequestDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveDischargeRequest)
  ResponseEntity<ApiResponse<DischargeRequestDto>> saveDischargeRequest(
    @RequestBody DischargeRequestDto dischargeRequestDto);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIUpdateDischargeRequest)
  ResponseEntity<ApiResponse<DischargeRequestDto>> updateDischargeRequest(
    @RequestBody DischargeRequestDto dischargeRequestDto);


  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveOtherServiceRequest)
  ResponseEntity<ApiResponse<List<OtherServiceRequestDto>>> saveOtherServiceRequestList(
    @RequestBody List<PrescriptionProcedureDto> prescriptionProcedureDtoList);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAndUpdateMinorOtRequest)
  ResponseEntity<ApiResponse<List<MinorOtRequestDto>>> saveMinorOtRequestList(
    @RequestBody List<PrescriptionProcedureDto> prescriptionProcedureDtoList);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveAndUpdateMinorOtRequest)
  ResponseEntity<ApiResponse<List<MinorOtRequestDto>>> updateMinorOtRequestList(
    @RequestBody List<PrescriptionProcedureDto> prescriptionProcedureDtoList);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIUpdateOtherServiceRequest)
  ResponseEntity<ApiResponse<List<OtherServiceRequestDto>>> updateOtherServiceRequestList(
    @RequestBody List<PrescriptionProcedureDto> prescriptionProcedureDtoList);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveDeathDeclarationInfo)
  ResponseEntity<ApiResponse<DeathDeclarationInfoDto>> saveDeathDeclarationInfo(
    @RequestBody DeathDeclarationInfoDto deathDeclarationInfoDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIPoliceCase)
  ResponseEntity<ApiResponse<PatientPoliceCaseDto>> saveUpdatePoliceCase(
    @RequestBody PatientPoliceCaseDto patientPoliceCaseDto);

  @DeleteMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIPoliceCase)
  ResponseEntity<ApiResponse<PatientPoliceCaseDto>> deletePoliceCase(
    @RequestBody PatientPoliceCaseDto patientPoliceCaseDto);

}
