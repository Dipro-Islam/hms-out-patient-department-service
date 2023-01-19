package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalTreatmentPlanDto;
import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalTreatmentPlan;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDentalTreatmentPlanTransform {

  public static List<PrescriptionDentalTreatmentPlan> mapPrescriptionDentalTreatmentPlanList(Prescription prescription, List<PrescriptionDentalTreatmentPlanDto> prescriptionDentalTreatmentPlanDtoList) {
    return prescriptionDentalTreatmentPlanDtoList.stream()
            .map(prescriptionDentalTreatmentPlanDto -> mapPrescriptionDentalTreatmentPlan(prescription, prescriptionDentalTreatmentPlanDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionDentalTreatmentPlan mapPrescriptionDentalTreatmentPlan(Prescription prescription, PrescriptionDentalTreatmentPlanDto prescriptionDentalTreatmentPlanDto) {
    PrescriptionDentalTreatmentPlan prescriptionDentalTreatmentPlan = PrescriptionDentalTreatmentPlan.builder()
            .id(prescriptionDentalTreatmentPlanDto.getId())
            .prescriptionId(prescription.getId())
            .prescription(prescription)
            .prescriptionNcId(prescription.getPrescriptionNcId())
//            .admissionId(prescription.getAdmissionId())
            .patientId(prescription.getPatientId())
            .patientRegId(prescription.getPatientRegId())
            .teethId(prescriptionDentalTreatmentPlanDto.getTeethId())
            .teethName(prescriptionDentalTreatmentPlanDto.getTeethName())
            .teethNcId(prescriptionDentalTreatmentPlanDto.getTeethNcId())
            .step(prescriptionDentalTreatmentPlanDto.getStep())
            .description(prescriptionDentalTreatmentPlanDto.getDescription())
            .plannedDate(prescriptionDentalTreatmentPlanDto.getPlannedDate())
            .treatmentDate(prescriptionDentalTreatmentPlanDto.getTreatmentDate())
            .build();
    if (Objects.nonNull(prescriptionDentalTreatmentPlanDto.getEnabled()) && prescriptionDentalTreatmentPlanDto.getEnabled() == false) {
      prescriptionDentalTreatmentPlan.setEnabled(false);
    }
    if (Objects.isNull(prescriptionDentalTreatmentPlanDto.getTreat()) || prescriptionDentalTreatmentPlanDto.getTreat() == false) {
      prescriptionDentalTreatmentPlan.setTreat(false);
    } else {
      prescriptionDentalTreatmentPlan.setTreat(true);
    }
    return prescriptionDentalTreatmentPlan;
  }

/*  public static PrescriptionDentalTreatmentPlan mapPrescriptionDentalTreatmentPlan(Prescription prescription, PrescriptionDentalTreatmentPlanDto prescriptionDentalTreatmentPlanDto) {
    PrescriptionDentalTreatmentPlan prescriptionDentalTreatmentPlan = PrescriptionDentalTreatmentPlan.builder()
            .id(prescriptionDentalTreatmentPlanDto.getId())
            .prescriptionId(prescription.getId())
            .prescription(prescription)
            .prescriptionNcId(prescription.getPrescriptionNcId())
//            .admissionId(prescription.getAdmissionId())
            .teethId(prescriptionDentalTreatmentPlanDto.getTeethId())
            .teethName(prescriptionDentalTreatmentPlanDto.getTeethName())
            .teethNcId(prescriptionDentalTreatmentPlanDto.getTeethNcId())
            .step(prescriptionDentalTreatmentPlanDto.getStep())
            .description(prescriptionDentalTreatmentPlanDto.getDescription())
            .plannedDate(prescriptionDentalTreatmentPlanDto.getPlannedDate())
            .treatmentDate(prescriptionDentalTreatmentPlanDto.getTreatmentDate())
            .build();
    if (Objects.nonNull(prescriptionDentalTreatmentPlanDto.getEnabled()) && prescriptionDentalTreatmentPlanDto.getEnabled() == false) {
      prescriptionDentalTreatmentPlan.setEnabled(false);
    }
    if (Objects.isNull(prescriptionDentalTreatmentPlanDto.getTreat()) || prescriptionDentalTreatmentPlanDto.getTreat() == false) {
      prescriptionDentalTreatmentPlan.setTreat(false);
    } else {
      prescriptionDentalTreatmentPlan.setTreat(true);
    }
    return prescriptionDentalTreatmentPlan;
  }*/

  public static List<PrescriptionDentalTreatmentPlanDto> mapPrescriptionDentalTreatmentPlanDtoList(List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanList) {
    return prescriptionDentalTreatmentPlanList.stream().map(prescriptionDentalTreatmentPlan -> mapPrescriptionDentalTreatmentPlanDto(prescriptionDentalTreatmentPlan)).collect(Collectors.toList());
  }

  public static PrescriptionDentalTreatmentPlanDto mapPrescriptionDentalTreatmentPlanDto(PrescriptionDentalTreatmentPlan prescriptionDentalTreatmentPlan) {
    return PrescriptionDentalTreatmentPlanDto.builder()
            .id(prescriptionDentalTreatmentPlan.getId())
            .prescriptionId(prescriptionDentalTreatmentPlan.getPrescriptionId())
            .prescriptionNcId(prescriptionDentalTreatmentPlan.getPrescriptionNcId())
//            .admissionId(prescriptionDentalTreatmentPlan.getAdmissionId())
            .patientId(prescriptionDentalTreatmentPlan.getPatientId())
            .patientRegId(prescriptionDentalTreatmentPlan.getPatientRegId())
            .teethId(prescriptionDentalTreatmentPlan.getTeethId())
            .teethName(prescriptionDentalTreatmentPlan.getTeethName())
            .teethNcId(prescriptionDentalTreatmentPlan.getTeethNcId())
            .step(prescriptionDentalTreatmentPlan.getStep())
            .description(prescriptionDentalTreatmentPlan.getDescription())
            .plannedDate(prescriptionDentalTreatmentPlan.getPlannedDate())
            .treatmentDate(prescriptionDentalTreatmentPlan.getTreatmentDate())
            .createdDate(prescriptionDentalTreatmentPlan.getCreatedDate())
            .lastModifiedDate(prescriptionDentalTreatmentPlan.getLastModifiedDate())
            .build();
  }



  public static PrescriptionDentalTreatmentPlanDto  toPrescriptionDentalTreatmentPlanDto(PrescriptionDentalTreatmentPlan prescriptionDentalTreatmentPlan){
    var prescriptionDentalTreatmentPlanDto = new PrescriptionDentalTreatmentPlanDto();
    BeanUtils.copyProperties(prescriptionDentalTreatmentPlan,prescriptionDentalTreatmentPlanDto);
    return prescriptionDentalTreatmentPlanDto;
  }

}
