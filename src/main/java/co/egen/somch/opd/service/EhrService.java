package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.opd.controller.request_dto.*;
import co.egen.somch.opd.controller.response_dto.EhrResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EhrService {
  private PrescriptionService prescriptionService;
  private PrescriptionMedicationService prescriptionMedicationService;
  private PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private PrescriptionAllergyService prescriptionAllergyService;
  private PrescriptionInvestigationService prescriptionInvestigationService;

  public EhrResponseDto searchPrescriptionData(EhrSearchDto searchDto) {
    EhrResponseDto ehrResponseDto = EhrResponseDto.builder().build();
    List<EhrSearchDetailDto> ehrSearchDetailDtoList = searchDto.getEhrSearchDetailDtoList();
    for (EhrSearchDetailDto ehrSearchDetailDto : ehrSearchDetailDtoList) {
      if (ehrSearchDetailDto.getRequestedDetail().equals("Prescription")) {
        PrescriptionSearchDto detailSearchDto = PrescriptionSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionDto> pagedDetailResponseDto = prescriptionService.searchPrescriptionPage(detailSearchDto);
        ehrResponseDto.setPrescriptionDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals("Medication")) {
        PrescriptionMedicationSearchDto detailSearchDto = PrescriptionMedicationSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionMedicationDto> pagedDetailResponseDto = prescriptionMedicationService.searchPrescriptionMedicationPage(detailSearchDto);
        ehrResponseDto.setPrescriptionMedicationDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals("ChronicDisease")) {
        PrescriptionChronicDiseaseSearchDto detailSearchDto = PrescriptionChronicDiseaseSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionChronicDiseaseDto> pagedDetailResponseDto = prescriptionChronicDiseaseService.searchPrescriptionChronicDiseasePage(detailSearchDto);
        ehrResponseDto.setPrescriptionChronicDiseaseDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals("Allergy")) {
        PrescriptionAllergySearchDto detailSearchDto = PrescriptionAllergySearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionAllergyDto> pagedDetailResponseDto = prescriptionAllergyService.searchPrescriptionAllergyPage(detailSearchDto);
        ehrResponseDto.setPrescriptionAllergyDtoList(pagedDetailResponseDto);
      }
      if (ehrSearchDetailDto.getRequestedDetail().equals("Investigation")) {
        PrescriptionInvestigationSearchDto detailSearchDto = PrescriptionInvestigationSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .patientRegIdList(searchDto.getPatientRegIdList())
            .build();
        detailSearchDto.setPage(ehrSearchDetailDto.getPage());
        detailSearchDto.setSize(ehrSearchDetailDto.getSize());
        Page<PrescriptionInvestigationDto> pagedDetailResponseDto = prescriptionInvestigationService.searchPrescriptionInvestigationPage(detailSearchDto);
        ehrResponseDto.setPrescriptionInvestigationDtoList(pagedDetailResponseDto);
      }
    }
    return ehrResponseDto;
  }
}
