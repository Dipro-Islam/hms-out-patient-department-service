package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDentalFindingTransform {
    public static List<PrescriptionDentalFinding> mapPrescriptionDentalFindingList(Prescription prescription, List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        return prescriptionDentalFindingDtoList.stream()
                .map(prescriptionDentalFindingDto -> mapPrescriptionDentalFinding(prescription, prescriptionDentalFindingDto))
                .collect(Collectors.toList());
    }

    public static PrescriptionDentalFinding mapPrescriptionDentalFinding(Prescription prescription, PrescriptionDentalFindingDto prescriptionDentalFindingDto) {
        PrescriptionDentalFinding prescriptionDentalFinding = PrescriptionDentalFinding.builder()
                .id(prescriptionDentalFindingDto.getId())
                .prescriptionId(prescription.getId())
                .prescription(prescription)
                .prescriptionNcId(prescription.getPrescriptionNcId())
//            .admissionId(prescription.getAdmissionId())
                .teethId(prescriptionDentalFindingDto.getTeethId())
                .teethName(prescriptionDentalFindingDto.getTeethName())
                .teethNcId(prescriptionDentalFindingDto.getTeethNcId())
                .build();
        if (Objects.nonNull(prescriptionDentalFindingDto.getEnabled()) && prescriptionDentalFindingDto.getEnabled() == false) {
            prescriptionDentalFinding.setEnabled(false);
        }
        return prescriptionDentalFinding;
    }

    public static List<PrescriptionDentalFindingDto> mapPrescriptionDentalFindingDtoList(List<PrescriptionDentalFinding> prescriptionDentalFindingList) {
        return prescriptionDentalFindingList.stream().map(prescriptionDentalFinding -> mapPrescriptionDentalFindingDto(prescriptionDentalFinding)).collect(Collectors.toList());
    }

    public static PrescriptionDentalFindingDto mapPrescriptionDentalFindingDto(PrescriptionDentalFinding prescriptionDentalFinding) {
        return PrescriptionDentalFindingDto.builder()
                .id(prescriptionDentalFinding.getId())
                .prescriptionId(prescriptionDentalFinding.getPrescriptionId())
                .prescriptionNcId(prescriptionDentalFinding.getPrescriptionNcId())
//            .admissionId(prescriptionDentalFinding.getAdmissionId())
                .teethId(prescriptionDentalFinding.getTeethId())
                .teethName(prescriptionDentalFinding.getTeethName())
                .teethNcId(prescriptionDentalFinding.getTeethNcId())
                .createdDate(prescriptionDentalFinding.getCreatedDate())
                .lastModifiedDate(prescriptionDentalFinding.getLastModifiedDate())
                .build();
    }
}
