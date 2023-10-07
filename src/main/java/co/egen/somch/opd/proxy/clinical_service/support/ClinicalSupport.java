package co.egen.somch.opd.proxy.clinical_service.support;


import co.egen.somch.common.dto.clinical_service.*;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.clinical_service.ClinicalApi;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ClinicalSupport {

  private final ClinicalApi clinicalApi;

  public AdmissionRequestDto saveAdmissionRequest(AdmissionRequestDto admissionRequestDto) {
    ApiResponse<AdmissionRequestDto> admissionRequestDtoApiResponse = clinicalApi.saveAdmissionRequest(admissionRequestDto).getBody();
    return Optional.of(admissionRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Admission Request save failed."));
  }

  public PatientAdmissionInfoDto getOneAdmissionInfoByPatient(PatientAdmissionInfoSearchDto patientAdmissionInfoSearchDto) {
    ApiResponse<PatientAdmissionInfoDto> patientAdmissionInfoDtoApiResponse = clinicalApi.getOneAdmissionInfoByPatient(patientAdmissionInfoSearchDto).getBody();
    return Optional.of(patientAdmissionInfoDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Patient Admission Info search failed."));
  }

  public AdmissionRequestDto updateAdmissionRequest(AdmissionRequestDto admissionRequestDto) {
    return clinicalApi.updateAdmissionRequest(admissionRequestDto).getBody().getData();
  }

  public TransferRequestDto saveTransferRequest(TransferRequestDto transferRequestDto) {
    ApiResponse<TransferRequestDto> transferRequestDtoApiResponse = clinicalApi.saveTransferRequest(transferRequestDto).getBody();
    return Optional.of(transferRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Transfer Request save failed."));
  }

  public DischargeRequestDto saveDischargeRequest(DischargeRequestDto dischargeRequestDto) {
    ApiResponse<DischargeRequestDto> dischargeRequestDtoApiResponse = clinicalApi.saveDischargeRequest(dischargeRequestDto).getBody();
    return Optional.of(dischargeRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Discharge Request save failed."));
  }

  public DischargeRequestDto updateDischargeRequest(DischargeRequestDto dischargeRequestDto) {
    ApiResponse<DischargeRequestDto> dischargeRequestDtoApiResponse = clinicalApi.updateDischargeRequest(dischargeRequestDto).getBody();
    return Optional.of(dischargeRequestDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Discharge Request Update failed."));
  }

  public List<OtherServiceRequestDto> saveOtherServiceRequestList(List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    ApiResponse<List<OtherServiceRequestDto>> otherServiceRequestDtoListApiResponse = clinicalApi.saveOtherServiceRequestList(prescriptionProcedureDtoList).getBody();
    return Optional.of(otherServiceRequestDtoListApiResponse.getData()).orElseThrow(() -> new UserInformException("Other Service Request save failed."));
  }

  public List<MinorOtRequestDto> saveMinorOtRequestList(List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    ApiResponse<List<MinorOtRequestDto>> minorOtRequestDtoListApiResponse = clinicalApi.saveMinorOtRequestList(prescriptionProcedureDtoList).getBody();
    return Optional.of(minorOtRequestDtoListApiResponse.getData()).orElseThrow(() -> new UserInformException("Minor Ot Request save failed."));
  }

  public List<MinorOtRequestDto> updateMinorOtRequestList(List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    ApiResponse<List<MinorOtRequestDto>> minorOtRequestDtoListApiResponseForUpdate = clinicalApi.updateMinorOtRequestList(prescriptionProcedureDtoList).getBody();
    return Optional.of(minorOtRequestDtoListApiResponseForUpdate.getData()).orElseThrow(() -> new UserInformException("Minor Ot Request update failed."));
  }

  public List<OtherServiceRequestDto> updateOtherServiceRequestList(List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    ApiResponse<List<OtherServiceRequestDto>> OtherServiceRequestDtoListApiResponseForUpdate = clinicalApi.updateOtherServiceRequestList(prescriptionProcedureDtoList).getBody();
    return Optional.of(OtherServiceRequestDtoListApiResponseForUpdate.getData()).orElseThrow(() -> new UserInformException("Minor Ot Request update failed."));
  }

  public DeathDeclarationInfoDto saveDeathDeclarationInfo(DeathDeclarationInfoDto deathDeclarationInfoDto) {
    ApiResponse<DeathDeclarationInfoDto> deathDeclarationInfoDtoApiResponse = clinicalApi.saveDeathDeclarationInfo(deathDeclarationInfoDto).getBody();
    return Optional.of(deathDeclarationInfoDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Death Declare save failed."));
  }

  public PatientPoliceCaseDto saveUpdatePoliceCase(PatientPoliceCaseDto patientPoliceCaseDto) {
    ApiResponse<PatientPoliceCaseDto> patientPoliceCaseDtoApiResponse = clinicalApi.saveUpdatePoliceCase(patientPoliceCaseDto).getBody();
    return Optional.of(patientPoliceCaseDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Police case save failed."));
  }

  public PatientPoliceCaseDto deletePoliceCase(PatientPoliceCaseDto patientPoliceCaseDto) {
    ApiResponse<PatientPoliceCaseDto> patientPoliceCaseDtoApiResponse = clinicalApi.deletePoliceCase(patientPoliceCaseDto).getBody();
    return Optional.of(patientPoliceCaseDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Police case delete failed."));
  }

}
