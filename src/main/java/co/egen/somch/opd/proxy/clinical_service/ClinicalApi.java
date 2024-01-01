package co.egen.somch.opd.proxy.clinical_service;

import co.egen.somch.common.dto.clinical_service.*;
import co.egen.somch.common.dto.clinical_service.request_dto.OtRequisitionSearchDto;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.common.feign.FeignProxyConfig;
import co.egen.somch.common.feign.OpdMicroServiceUsingFeignApi;
import co.egen.somch.common.model.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(name = "clinical-service", configuration = FeignProxyConfig.class)
public interface ClinicalApi {

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIAdmissionWithRequisition)
  ResponseEntity<ApiResponse<PrescriptionDto>> saveAdmissionWithRequisition(
    @RequestBody PrescriptionDto prescriptionDto);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIAdmissionWithRequisition)
  ResponseEntity<ApiResponse<PrescriptionDto>> updateAdmissionWithRequisition(
    @RequestBody PrescriptionDto prescriptionDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISearchAdmissionInfo)
  ResponseEntity<ApiResponse<PatientAdmissionInfoDto>> getOneAdmissionInfoByPatient(
    @RequestBody PatientAdmissionInfoSearchDto patientAdmissionInfoSearchDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISearchAdmission)
  ResponseEntity<ApiResponse<Page<PatientAdmissionInfoDto>>> searchPatientAdmissionInfo(
      @RequestBody PatientAdmissionInfoSearchDto patientAdmissionInfoSearchDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveTransferRequest)
  ResponseEntity<ApiResponse<TransferRequestDto>> saveTransferRequest(
    @RequestBody TransferRequestDto transferRequestDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPISaveDischargeRequest)
  ResponseEntity<ApiResponse<DischargeRequestDto>> saveDischargeRequest(
    @RequestBody DischargeRequestDto dischargeRequestDto);

  @PutMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIUpdateDischargeRequest)
  ResponseEntity<ApiResponse<DischargeRequestDto>> updateDischargeRequest(
    @RequestBody DischargeRequestDto dischargeRequestDto);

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
  ResponseEntity<ApiResponse<Boolean>> deletePoliceCase(
    @RequestBody PatientPoliceCaseDto patientPoliceCaseDto);

  @PostMapping(OpdMicroServiceUsingFeignApi.ClinicalAPIOtRequisitionWithMedication)
  ResponseEntity<ApiResponse<Page<OtRequisitionDto>>> searchWithMedication(
    @RequestBody OtRequisitionSearchDto patientPoliceCaseDto);

}
