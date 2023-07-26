package co.egen.somch.opd.ehr.service;

import co.egen.somch.common.dto.opd_service.*;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.registration_service.PatientRegInfoDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentPatientAccountProvider;
import co.egen.somch.opd.controller.request_dto.*;
import co.egen.somch.opd.ehr.controller.request_dto.EhrSearchDto;
import co.egen.somch.opd.ehr.controller.response_dto.EhrResponseDto;
import co.egen.somch.opd.ehr.controller.response_dto.PatientTimelineResponseDto;
import co.egen.somch.opd.enums.RequestedPrescriptionDetailEnum;
import co.egen.somch.opd.proxy.registration_service.dto.PatientRegistrationSearch;
import co.egen.somch.opd.proxy.registration_service.support.RegistrationSupport;
import co.egen.somch.opd.service.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class EhrService {
  private PrescriptionService prescriptionService;
  private PrescriptionChronicDiseaseService prescriptionChronicDiseaseService;
  private PrescriptionAllergyService prescriptionAllergyService;
  private PrescriptionInvestigationService prescriptionInvestigationService;
  private PrescriptionChiefComplaintService prescriptionChiefComplaintService;
  private PrescriptionPastHistoryService prescriptionPastHistoryService;
  private PrescriptionVitalService prescriptionVitalService;
  private PrescriptionDiagnosisService prescriptionDiagnosisService;
  private PrescriptionTreatmentService prescriptionTreatmentService;
  private final CurrentPatientAccountProvider currentPatientAccountProvider;
  private final RegistrationSupport registrationSupport;

  public Boolean hasAccess(String patientRegId) {
    if(Objects.isNull(currentPatientAccountProvider.getCurrentPatientAccount())){
      return false;
    }
    var currentPatientAccountId= currentPatientAccountProvider.getCurrentPatientAccount().getId();
    List<PatientRegInfoDto> patientRegInfoDtoList = getPatientRegInfoList(new PatientRegistrationSearch().setPatientRegId(patientRegId));
    if(!patientRegInfoDtoList.isEmpty()){
      List<PatientRegInfoDto> matchedPatientRegInfoDtoList = patientRegInfoDtoList.stream()
              .filter(patientRegInfoDto-> Objects.nonNull(patientRegInfoDto.getPatientAccountId()) &&
                      patientRegInfoDto.getPatientAccountId().equals(currentPatientAccountId)).collect(Collectors.toList());
      return matchedPatientRegInfoDtoList.size() > 0;
    }
    return false;
  }

  public List<PatientRegInfoDto> getPatientRegInfoList(PatientRegistrationSearch patientRegistrationSearch) {
    return registrationSupport.getPatientRegInfoList(patientRegistrationSearch);
  }

  public EhrResponseDto searchPrescriptionDataByPatient(EhrSearchDto searchDto) {
    if(hasAccess(searchDto.getPatientRegId())){
      return this.searchPrescriptionData(searchDto);
    }
    throw new UserInformException("user do not have access to this patient reg id");
  }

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
      if (ehrSearchDetailDto.getRequestedDetail().equals(RequestedPrescriptionDetailEnum.TREATMENT)) {
        searchTreatment(searchDto, ehrResponseDto, ehrSearchDetailDto);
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



  public List<PatientTimelineResponseDto> getPatientTimeline(EhrSearchDto searchDto) {
    //todo which data shown in timeline? prescription, investigation
    PrescriptionSearchDto detailSearchDto = PrescriptionSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .createDateFrom(searchDto.getFromDate())
            .createDateTo(searchDto.getToDate())
            .build();
    Page<PrescriptionDto> prescriptionDtoList = prescriptionService.searchPrescriptionList(detailSearchDto);
    List<PatientTimelineResponseDto> patientTimelineResponseDtoForPrescriptionList = prescriptionDtoList.stream().map(prescriptionDto -> {
      PatientTimelineResponseDto patientTimelineResponseDto = PatientTimelineResponseDto.builder()
              .id(prescriptionDto.getId())
              .event("prescription")
              .createdDate(prescriptionDto.getCreatedDate())
              .build();
      return patientTimelineResponseDto;
    }).collect(Collectors.toList());

    PrescriptionInvestigationSearchDto prescriptionInvestigationSearchDto = PrescriptionInvestigationSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    Page<PrescriptionInvestigationDto> investigationDtoList = prescriptionInvestigationService.searchPrescriptionInvestigationPage(prescriptionInvestigationSearchDto);
    List<PatientTimelineResponseDto> patientTimelineResponseDtoForInvestigationList = investigationDtoList.stream().map(investigationDto -> {
      PatientTimelineResponseDto patientTimelineResponseDto = PatientTimelineResponseDto.builder()
              .id(investigationDto.getId())
              .event(investigationDto.getInvestigationName())
              .createdDate(investigationDto.getCreatedDate())
              .build();
      return patientTimelineResponseDto;
    }).collect(Collectors.toList());

    List<PatientTimelineResponseDto> responseDtoList = Stream.concat(patientTimelineResponseDtoForPrescriptionList.stream(), patientTimelineResponseDtoForInvestigationList.stream())
            .collect(Collectors.toList());
    responseDtoList.sort(Comparator.comparing(PatientTimelineResponseDto::getCreatedDate, Comparator.nullsFirst(Comparator.naturalOrder())));
    return responseDtoList;
  }

  private void searchDiagnosis(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    if (CollectionUtils.isEmpty(searchDto.getDiagnosisTypeList())) {
      throw new UserInformException("Diagnosis Type can not be null");
    }
    PrescriptionDiagnosisSearchDto detailSearchDto = PrescriptionDiagnosisSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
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
            .createdDateFrom(searchDto.getFromDate())
            .createdDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionInvestigationDto> pagedDetailResponseDto = prescriptionInvestigationService.searchPrescriptionInvestigationPage(detailSearchDto);
    ehrResponseDto.setPrescriptionInvestigationDtoList(pagedDetailResponseDto);
  }

  private void searchTreatment(EhrSearchDto ehrSearchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto = PrescriptionTreatmentSearchDto.builder()
            .patientRegId(ehrSearchDto.getPatientRegId())
            .createdDateFrom(ehrSearchDto.getFromDate())
            .createdDateTo(ehrSearchDto.getToDate())
            .build();
    prescriptionTreatmentSearchDto.setPage(ehrSearchDetailDto.getPage());
    prescriptionTreatmentSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionTreatmentDto> pagedDetailResponseDto = prescriptionTreatmentService.search(prescriptionTreatmentSearchDto);
    ehrResponseDto.setPrescriptionTreatmentDtoPage(pagedDetailResponseDto);
  }

  private void searchChronicDiseases(EhrSearchDto searchDto, EhrResponseDto ehrResponseDto, EhrSearchDetailDto ehrSearchDetailDto) {
    PrescriptionChronicDiseaseSearchDto detailSearchDto = PrescriptionChronicDiseaseSearchDto.builder()
            .patientRegId(searchDto.getPatientRegId())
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
            .createDateFrom(searchDto.getFromDate())
            .createDateTo(searchDto.getToDate())
            .build();
    detailSearchDto.setPage(ehrSearchDetailDto.getPage());
    detailSearchDto.setSize(ehrSearchDetailDto.getSize());
    Page<PrescriptionDto> pagedDetailResponseDto = prescriptionService.searchPrescriptionPage(detailSearchDto);
    ehrResponseDto.setPrescriptionDtoList(pagedDetailResponseDto);
  }
}
