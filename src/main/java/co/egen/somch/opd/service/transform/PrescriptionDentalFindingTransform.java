package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDentalFindingTransform {

    public static PrescriptionDentalFinding toPrescriptionDentalFinding(PrescriptionDentalFindingDto prescriptionDentalFindingDto){
        var prescriptionDentalFinding = new PrescriptionDentalFinding();
        BeanUtils.copyProperties(prescriptionDentalFindingDto,prescriptionDentalFinding);
        return prescriptionDentalFinding;
    }

    public static PrescriptionDentalFindingDto toPrescriptionDentalFindingDto(PrescriptionDentalFinding prescriptionDentalFinding){
        var prescriptionDentalFindingDto = new PrescriptionDentalFindingDto();
        BeanUtils.copyProperties(prescriptionDentalFinding,prescriptionDentalFindingDto);
        return prescriptionDentalFindingDto;
    }

    public static List<PrescriptionDentalFinding> toPrescriptionDentalFindingList(List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        if(CollectionUtils.isNotEmpty(prescriptionDentalFindingDtoList)) {
            return prescriptionDentalFindingDtoList.stream()
                    .map(prescriptionDentalFindingDto -> toPrescriptionDentalFinding(prescriptionDentalFindingDto)).collect(Collectors.toList());
        }else {
            return List.of();
        }
    }

    public static List<PrescriptionDentalFindingDto> toPrescriptionDentalFindingDtoList(List<PrescriptionDentalFinding> prescriptionDentalFindingList) {
        if(CollectionUtils.isNotEmpty(prescriptionDentalFindingList)) {
            return prescriptionDentalFindingList.stream()
                    .map(prescriptionDentalFinding -> toPrescriptionDentalFindingDto(prescriptionDentalFinding)).collect(Collectors.toList());
        }else{
            return List.of();
        }
    }


    public static PrescriptionDentalFinding mapPrescriptionDentalFinding(Prescription prescription, PrescriptionDentalFindingDto prescriptionDentalFindingDto) {
        PrescriptionDentalFinding prescriptionDentalFinding = PrescriptionDentalFinding.builder()
                .id(prescriptionDentalFindingDto.getId())
                .prescriptionId(prescription.getId())
                .prescription(prescription)
                .patientId(prescription.getPatientId())
                .patientRegId(prescription.getPatientRegId())
                .prescriptionNcId(prescription.getPrescriptionNcId())
                .otherFinding(prescriptionDentalFindingDto.getOtherFinding())
                .otherFindingFlag(prescriptionDentalFindingDto.getOtherFindingFlag())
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
                .patientId(prescriptionDentalFinding.getPatientId())
                .patientRegId(prescriptionDentalFinding.getPatientRegId())
                .otherFinding(prescriptionDentalFinding.getOtherFinding())
                .otherFindingFlag(prescriptionDentalFinding.getOtherFindingFlag())
//            .admissionId(prescriptionDentalFinding.getAdmissionId())
                .teethId(prescriptionDentalFinding.getTeethId())
                .teethName(prescriptionDentalFinding.getTeethName())
                .teethNcId(prescriptionDentalFinding.getTeethNcId())
                .createdDate(prescriptionDentalFinding.getCreatedDate())
                .lastModifiedDate(prescriptionDentalFinding.getLastModifiedDate())
                .build();
    }
}
