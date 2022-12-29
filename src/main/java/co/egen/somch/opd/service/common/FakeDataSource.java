package co.egen.somch.opd.service.common;

import co.egen.somch.opd.dto.prescription_report.PrescriptionDentalTreatmentPlanReportDto;
import co.egen.somch.opd.dto.prescription_report.PrescriptionLabelReportDto;

import java.util.List;

public class FakeDataSource {


  public static List<PrescriptionDentalTreatmentPlanReportDto> getPrescriptionDentalTreatmentPlanReportDtoList() {
    return List.of(
        PrescriptionDentalTreatmentPlanReportDto.builder().teethName("Teeth 11").step("Step 1").description("Description 1").plannedDate("12/12/2022").treatmentDate("14/12/2022").build(),
        PrescriptionDentalTreatmentPlanReportDto.builder().teethName("Teeth 11").step("Step 2").description("Description 2").plannedDate("13/12/2022").treatmentDate("16/12/2022").build(),
        PrescriptionDentalTreatmentPlanReportDto.builder().teethName("Teeth 12").step("Step 1").description("Description 1").plannedDate("14/12/2022").treatmentDate("17/12/2022").build()
    );
  }

  public static List<PrescriptionLabelReportDto> getPrescriptionLabelReportDtoList() {
    return List.of(
        PrescriptionLabelReportDto.builder().label("Label 1").text("Table Data 1").build(),
        PrescriptionLabelReportDto.builder().label("Label 2").text("Table Data 2").build(),
        PrescriptionLabelReportDto.builder().label("Label 3").text("Table Data 3").build()
    );
  }
}
