package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.dto.PrescriptionDoseDto;
import co.egen.somch.opd.dto.PrescriptionMedicationDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionMedicationRequestDto {
  private List<PrescriptionMedicationDto> prescriptionMedicationDtoList;
  private List<PrescriptionDoseDto> prescriptionDoseDtoList;
}
