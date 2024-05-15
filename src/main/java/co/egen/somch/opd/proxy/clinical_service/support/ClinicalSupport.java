package co.egen.somch.opd.proxy.clinical_service.support;


import co.egen.somch.common.dto.clinical_service.*;
import co.egen.somch.common.dto.clinical_service.request_dto.OtRequisitionSearchDto;
import co.egen.somch.common.dto.clinical_service.request_dto.PatientAdmissionInfoSearchDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.opd.proxy.clinical_service.ClinicalApi;
import lombok.AllArgsConstructor;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ClinicalSupport {

  private final ClinicalApi clinicalApi;


  public PrescriptionDto saveAdmissionWithRequisition(PrescriptionDto prescriptionDto) {
    ApiResponse<PrescriptionDto> admissionWithRequisitionApiResponse =
      clinicalApi.saveAdmissionWithRequisition(prescriptionDto).getBody();
    if (Objects.nonNull(admissionWithRequisitionApiResponse)
      && Objects.nonNull(admissionWithRequisitionApiResponse.getStatus())
      && admissionWithRequisitionApiResponse.getStatus()) {
      return admissionWithRequisitionApiResponse.getData();
    } else {
      throw new UserInformException("Save failed.");
    }
  }

  public PrescriptionDto updateAdmissionWithRequisition(PrescriptionDto prescriptionDto) {
    ApiResponse<PrescriptionDto> admissionWithRequisitionApiResponse =
      clinicalApi.updateAdmissionWithRequisition(prescriptionDto).getBody();
    if (Objects.nonNull(admissionWithRequisitionApiResponse)
      && Objects.nonNull(admissionWithRequisitionApiResponse.getStatus())
      && admissionWithRequisitionApiResponse.getStatus()) {
      return admissionWithRequisitionApiResponse.getData();
    } else {
      throw new UserInformException("Update failed.");
    }
  }


  public PatientAdmissionInfoDto getOneAdmissionInfoByPatient(PatientAdmissionInfoSearchDto patientAdmissionInfoSearchDto) {
    ApiResponse<PatientAdmissionInfoDto> patientAdmissionInfoDtoApiResponse = clinicalApi.getOneAdmissionInfoByPatient(patientAdmissionInfoSearchDto).getBody();
    return Optional.of(patientAdmissionInfoDtoApiResponse.getData()).orElseThrow(() -> new UserInformException("Patient Admission Info search failed."));
  }

  public List<PatientAdmissionInfoDto> searchPatientAdmissionInfo(PatientAdmissionInfoSearchDto searchDto) {
    ApiResponse<Page<PatientAdmissionInfoDto>> response = clinicalApi.searchPatientAdmissionInfo(searchDto).getBody();
    return Optional.of(response.getData().getContent()).orElseThrow(() -> new UserInformException("Patient Admission Info search failed."));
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

  public Boolean deletePoliceCase(PatientPoliceCaseDto patientPoliceCaseDto) {
    clinicalApi.deletePoliceCase(patientPoliceCaseDto);
    return true;
  }

  public List<OtRequisitionDto> searchWithMedication(OtRequisitionSearchDto searchDto) {
    ApiResponse<Page<OtRequisitionDto>> page = clinicalApi.searchWithMedication(searchDto).getBody();
    if (Objects.isNull(page)) {
      throw new UserInformException("Minor Ot Request update failed.");
    }
    return page.getData().getContent();
  }


}
