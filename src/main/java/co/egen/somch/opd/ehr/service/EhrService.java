package co.egen.somch.opd.ehr.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.*;
import co.egen.somch.opd.controller.response_dto.EhrResponseDto;
import co.egen.somch.opd.enums.RequestedPrescriptionDetailEnum;
import co.egen.somch.opd.service.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class EhrService {
  private PrescriptionService prescriptionService;
  private PrescriptionMedicationService prescriptionMedicationService;
  private PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private PrescriptionAllergyService prescriptionAllergyService;
  private PrescriptionInvestigationService prescriptionInvestigationService;
  private PrescriptionChiefComplaintService prescriptionChiefComplaintService;
  private PrescriptionPastHistoryService prescriptionPastHistoryService;
  private PrescriptionVitalService prescriptionVitalService;
  private PrescriptionDiagnosisService prescriptionDiagnosisService;

  public EhrResponseDto searchPrescriptionData(EhrSearchDto searchDto) {
    EhrResponseDto ehrResponseDto = EhrResponseDto.builder().build();
    List<EhrSearchDetailDto> ehrSearchDetailDtoList = searchDto.getEhrSearchDetailDtoList();
    for (EhrSearchDetailDto ehrSearchDetailDto : ehrSearchDetailDtoList) {
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.PRESCRIPTION)) {
        PrescriptionSearchDto detailSearchDto = PrescriptionSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createDateFrom(searchDto.getCreatedDateFrom())
                .createDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionDto> pagedDetailResponseDto = prescriptionService.searchPrescriptionPage(detailSearchDto);
        ehrResponseDto.setPrescriptionDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.ALLERGY)) {
        PrescriptionAllergySearchDto detailSearchDto = PrescriptionAllergySearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionAllergyDto> pagedDetailResponseDto = prescriptionAllergyService.searchPrescriptionAllergyPage(detailSearchDto);
        ehrResponseDto.setPrescriptionAllergyDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.CHIEF_COMPLAINT)) {
        PrescriptionChiefComplaintSearchDto detailSearchDto = PrescriptionChiefComplaintSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionChiefComplaintDto> pagedDetailResponseDto = prescriptionChiefComplaintService.searchPrescriptionChiefComplaintPage(detailSearchDto);
        ehrResponseDto.setPrescriptionChiefComplaintDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.CHRONIC_DISEASE)) {
        PrescriptionChronicDiseaseSearchDto detailSearchDto = PrescriptionChronicDiseaseSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionChronicDiseaseDto> pagedDetailResponseDto = prescriptionChronicDiseaseService.searchPrescriptionChronicDiseasePage(detailSearchDto);
        ehrResponseDto.setPrescriptionChronicDiseaseDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.MEDICATION)) {
        PrescriptionMedicationSearchDto detailSearchDto = PrescriptionMedicationSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionMedicationRequestResponseDto> pagedDetailResponseDto = prescriptionMedicationService.searchPrescriptionMedicationPage(detailSearchDto);
        ehrResponseDto.setPrescriptionMedicationDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.INVESTIGATION)) {
        PrescriptionInvestigationSearchDto detailSearchDto = PrescriptionInvestigationSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionInvestigationDto> pagedDetailResponseDto = prescriptionInvestigationService.searchPrescriptionInvestigationPage(detailSearchDto);
        ehrResponseDto.setPrescriptionInvestigationDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.PAST_HISTORY)) {
        PrescriptionPastHistorySearchDto detailSearchDto = PrescriptionPastHistorySearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionPastHistoryDto> pagedDetailResponseDto = prescriptionPastHistoryService.searchPrescriptionPastHistoryPage(detailSearchDto);
        ehrResponseDto.setPrescriptionPastHistoryDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.VITAL)) {
        PrescriptionVitalSearchDto detailSearchDto = PrescriptionVitalSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionVitalDto> pagedDetailResponseDto = prescriptionVitalService.searchPrescriptionVitalPage(detailSearchDto);
        ehrResponseDto.setPrescriptionVitalDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.DIAGNOSIS)) {
        if(CollectionUtils.isEmpty(searchDto.getDiagnosisTypeList())){
          throw new RuntimeException("Diagnosis Type can not be null");
        }
        PrescriptionDiagnosisSearchDto detailSearchDto = PrescriptionDiagnosisSearchDto.builder()
                .patientRegId(searchDto.getPatientRegId())
                .patientRegIdList(searchDto.getPatientRegIdList())
                .diagnosisTypeList(searchDto.getDiagnosisTypeList())
                .createdDateFrom(searchDto.getCreatedDateFrom())
                .createdDateTo(searchDto.getCreatedDateTo())
                .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionDiagnosisDto> pagedDetailResponseDto = prescriptionDiagnosisService.searchPrescriptionDiagnosisPage(detailSearchDto);
        ehrResponseDto.setPrescriptionDiagnosisDtoList(pagedDetailResponseDto);
      }
    }
    return ehrResponseDto;
  }
}
