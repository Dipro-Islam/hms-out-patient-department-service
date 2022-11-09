package co.egen.somch.opd.ehr.controller.response_dto;

import co.egen.somch.common.dto.opd_service.*;
import lombok.*;
import org.springframework.data.domain.Page;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EhrResponseDto {

  private Page<PrescriptionDto> prescriptionDtoList;
  private Page<PrescriptionTreatmentDto> prescriptionTreatmentDtoPage;
  private Page<PrescriptionInvestigationDto> prescriptionInvestigationDtoList;
  private Page<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoList;
  private Page<PrescriptionAllergyDto> prescriptionAllergyDtoList;
  private Page<PrescriptionChiefComplaintDto> prescriptionChiefComplaintDtoList;
  private Page<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoList;
  private Page<PrescriptionVitalDto> prescriptionVitalDtoList;
  private Page<PrescriptionDiagnosisDto> prescriptionDiagnosisDtoList;
}
