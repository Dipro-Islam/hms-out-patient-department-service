package co.egen.somch.opd.ehr.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.*;
import co.egen.somch.opd.controller.response_dto.EhrResponseDto;
import co.egen.somch.opd.controller.response_dto.PatientTimelineResponseDto;
import co.egen.somch.opd.enums.RequestedPrescriptionDetailEnum;
import co.egen.somch.opd.service.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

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
        searchPrescriptions(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.ALLERGY)) {
        searchAllergies(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.CHIEF_COMPLAINT)) {
        searchChiefComplaints(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.CHRONIC_DISEASE)) {
        searchChronicDiseases(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.MEDICATION)) {
        searchMedications(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.INVESTIGATION)) {
        searchInvestigations(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.PAST_HISTORY)) {
        searchPastHistories(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.VITAL)) {
        searchVitals(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.DIAGNOSIS)) {
        searchDiagnosis(searchDto, ehrResponseDto, ehrSearchDetailDto);
      }
    }
    return ehrResponseDto;
  }

  public PatientTimelineResponseDto getPatientTimeline(EhrSearchDto searchDto) {
    //todo which data shown in timeline?
    return null;
  }

  private void searchDiagnosis(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    if (CollectionUtils.isEmpty(searchDto.getDiagnosisTypeList())) {
      throw new RuntimeException("Diagnosis Type can not be null");
    }
    PrescriptionDiagnosisSearchDto detailSearchDto = PrescriptionDiagnosisSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .diagnosisTypeList(searchDto.getDiagnosisTypeList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionDiagnosisDto> pagedDetailResponseDto = prescriptionDiagnosisService.searchPrescriptionDiagnosisPage(detailSearchDto);
    ehrResponseDto.setPrescriptionDiagnosisDtoList(pagedDetailResponseDto);
  }

  private void searchVitals(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionVitalSearchDto detailSearchDto = PrescriptionVitalSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionVitalDto> pagedDetailResponseDto = prescriptionVitalService.searchPrescriptionVitalPage(detailSearchDto);
    ehrResponseDto.setPrescriptionVitalDtoList(pagedDetailResponseDto);
  }

  private void searchPastHistories(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionPastHistorySearchDto detailSearchDto = PrescriptionPastHistorySearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionPastHistoryDto> pagedDetailResponseDto = prescriptionPastHistoryService.searchPrescriptionPastHistoryPage(detailSearchDto);
    ehrResponseDto.setPrescriptionPastHistoryDtoList(pagedDetailResponseDto);
  }

  private void searchInvestigations(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionInvestigationSearchDto detailSearchDto = PrescriptionInvestigationSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionInvestigationDto> pagedDetailResponseDto = prescriptionInvestigationService.searchPrescriptionInvestigationPage(detailSearchDto);
    ehrResponseDto.setPrescriptionInvestigationDtoList(pagedDetailResponseDto);
  }

  private void searchMedications(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionMedicationSearchDto detailSearchDto = PrescriptionMedicationSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionMedicationRequestResponseDto> pagedDetailResponseDto = prescriptionMedicationService.searchPrescriptionMedicationPage(detailSearchDto);
    ehrResponseDto.setPrescriptionMedicationDtoList(pagedDetailResponseDto);
  }

  private void searchChronicDiseases(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionChronicDiseaseSearchDto detailSearchDto = PrescriptionChronicDiseaseSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionChronicDiseaseDto> pagedDetailResponseDto = prescriptionChronicDiseaseService.searchPrescriptionChronicDiseasePage(detailSearchDto);
    ehrResponseDto.setPrescriptionChronicDiseaseDtoList(pagedDetailResponseDto);
  }

  private void searchChiefComplaints(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionChiefComplaintSearchDto detailSearchDto = PrescriptionChiefComplaintSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionChiefComplaintDto> pagedDetailResponseDto = prescriptionChiefComplaintService.searchPrescriptionChiefComplaintPage(detailSearchDto);
    ehrResponseDto.setPrescriptionChiefComplaintDtoList(pagedDetailResponseDto);
  }

  private void searchAllergies(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionAllergySearchDto detailSearchDto = PrescriptionAllergySearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionAllergyDto> pagedDetailResponseDto = prescriptionAllergyService.searchPrescriptionAllergyPage(detailSearchDto);
    ehrResponseDto.setPrescriptionAllergyDtoList(pagedDetailResponseDto);
  }

  private void searchPrescriptions(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionSearchDto detailSearchDto = PrescriptionSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .createDateFrom(searchDto.getFromDate())
            .createDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionDto> pagedDetailResponseDto = prescriptionService.searchPrescriptionPage(detailSearchDto);
    ehrResponseDto.setPrescriptionDtoList(pagedDetailResponseDto);
  }
}
