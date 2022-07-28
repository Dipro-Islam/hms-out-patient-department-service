package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionMedicationQuantityDto {
    PrescriptionMedicationDto prescriptionMedicationDto;
    List<PrescriptionDoseDto> prescriptionDoseDtoList;
}
