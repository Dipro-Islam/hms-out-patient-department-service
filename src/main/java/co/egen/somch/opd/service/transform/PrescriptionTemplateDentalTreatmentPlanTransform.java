package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalTreatmentPlanDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalTreatmentPlan;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionTemplateDentalTreatmentPlanTransform {

  public static List<PrescriptionTemplateDentalTreatmentPlan> mapPrescriptionTemplateDentalTreatmentPlanList(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDentalTreatmentPlanDto> prescriptionTemplateDentalTreatmentPlanDtoList) {
    return prescriptionTemplateDentalTreatmentPlanDtoList.stream()
      .map(prescriptionTemplateDentalTreatmentPlanDto -> mapPrescriptionTemplateDentalTreatmentPlan(prescriptionTemplate, prescriptionTemplateDentalTreatmentPlanDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionTemplateDentalTreatmentPlan mapPrescriptionTemplateDentalTreatmentPlan(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDentalTreatmentPlanDto prescriptionTemplateDentalTreatmentPlanDto) {
    PrescriptionTemplateDentalTreatmentPlan prescriptionTemplateDentalTreatmentPlan = PrescriptionTemplateDentalTreatmentPlan.builder()
      .id(prescriptionTemplateDentalTreatmentPlanDto.getId())
      .prescriptionTemplateId(prescriptionTemplate.getId())
      .prescriptionTemplate(prescriptionTemplate)
      .teethId(prescriptionTemplateDentalTreatmentPlanDto.getTeethId())
      .teethName(prescriptionTemplateDentalTreatmentPlanDto.getTeethName())
      .teethNcId(prescriptionTemplateDentalTreatmentPlanDto.getTeethNcId())
      .step(prescriptionTemplateDentalTreatmentPlanDto.getStep())
      .description(prescriptionTemplateDentalTreatmentPlanDto.getDescription())
      .plannedDate(prescriptionTemplateDentalTreatmentPlanDto.getPlannedDate())
      .treatmentDate(prescriptionTemplateDentalTreatmentPlanDto.getTreatmentDate())
      .build();
    if (Objects.nonNull(prescriptionTemplateDentalTreatmentPlanDto.getEnabled()) && prescriptionTemplateDentalTreatmentPlanDto.getEnabled() == false) {
      prescriptionTemplateDentalTreatmentPlan.setEnabled(false);
    }
    if (Objects.isNull(prescriptionTemplateDentalTreatmentPlanDto.getTreat()) || prescriptionTemplateDentalTreatmentPlanDto.getTreat() == false) {
      prescriptionTemplateDentalTreatmentPlan.setTreat(false);
    } else {
      prescriptionTemplateDentalTreatmentPlan.setTreat(true);
    }
    return prescriptionTemplateDentalTreatmentPlan;
  }

  public static List<PrescriptionTemplateDentalTreatmentPlanDto> mapPrescriptionTemplateDentalTreatmentPlanDtoList(List<PrescriptionTemplateDentalTreatmentPlan> prescriptionTemplateDentalTreatmentPlanList) {
    return prescriptionTemplateDentalTreatmentPlanList.stream().map(prescriptionTemplateDentalTreatmentPlan -> mapPrescriptionTemplateDentalTreatmentPlanDto(prescriptionTemplateDentalTreatmentPlan)).collect(Collectors.toList());
  }

  public static PrescriptionTemplateDentalTreatmentPlanDto mapPrescriptionTemplateDentalTreatmentPlanDto(PrescriptionTemplateDentalTreatmentPlan prescriptionTemplateDentalTreatmentPlan) {
    return PrescriptionTemplateDentalTreatmentPlanDto.builder()
      .id(prescriptionTemplateDentalTreatmentPlan.getId())
      .teethId(prescriptionTemplateDentalTreatmentPlan.getTeethId())
      .teethName(prescriptionTemplateDentalTreatmentPlan.getTeethName())
      .teethNcId(prescriptionTemplateDentalTreatmentPlan.getTeethNcId())
      .step(prescriptionTemplateDentalTreatmentPlan.getStep())
      .description(prescriptionTemplateDentalTreatmentPlan.getDescription())
      .plannedDate(prescriptionTemplateDentalTreatmentPlan.getPlannedDate())
      .treatmentDate(prescriptionTemplateDentalTreatmentPlan.getTreatmentDate())
      .createdDate(prescriptionTemplateDentalTreatmentPlan.getCreatedDate())
      .lastModifiedDate(prescriptionTemplateDentalTreatmentPlan.getLastModifiedDate())
      .enabled(prescriptionTemplateDentalTreatmentPlan.getEnabled())
      .build();
  }


  public static PrescriptionTemplateDentalTreatmentPlanDto toPrescriptionTemplateDentalTreatmentPlanDto(PrescriptionTemplateDentalTreatmentPlan prescriptionTemplateDentalTreatmentPlan) {
    var prescriptionTemplateDentalTreatmentPlanDto = new PrescriptionTemplateDentalTreatmentPlanDto();
    BeanUtils.copyProperties(prescriptionTemplateDentalTreatmentPlan, prescriptionTemplateDentalTreatmentPlanDto);
    return prescriptionTemplateDentalTreatmentPlanDto;
  }

}
