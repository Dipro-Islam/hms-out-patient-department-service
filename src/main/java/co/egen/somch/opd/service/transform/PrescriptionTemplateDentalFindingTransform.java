package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFinding;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateDentalFindingTransform {

    public static PrescriptionTemplateDentalFinding toPrescriptionTemplateDentalFinding(PrescriptionTemplateDentalFindingDto prescriptionTemplateDentalFindingDto){
        var prescriptionTemplateDentalFinding = new PrescriptionTemplateDentalFinding();
        BeanUtils.copyProperties(prescriptionTemplateDentalFindingDto,prescriptionTemplateDentalFinding);
        return prescriptionTemplateDentalFinding;
    }

    public static PrescriptionTemplateDentalFindingDto toPrescriptionTemplateDentalFindingDto(PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding){
        var prescriptionTemplateDentalFindingDto = new PrescriptionTemplateDentalFindingDto();
        BeanUtils.copyProperties(prescriptionTemplateDentalFinding,prescriptionTemplateDentalFindingDto);
        return prescriptionTemplateDentalFindingDto;
    }

    public static List<PrescriptionTemplateDentalFinding> toPrescriptionTemplateDentalFindingList(List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoList) {
        if(CollectionUtils.isNotEmpty(prescriptionTemplateDentalFindingDtoList)) {
            return prescriptionTemplateDentalFindingDtoList.stream()
                    .map(prescriptionTemplateDentalFindingDto -> toPrescriptionTemplateDentalFinding(prescriptionTemplateDentalFindingDto)).collect(Collectors.toList());
        }else {
            return List.of();
        }
    }

    public static List<PrescriptionTemplateDentalFindingDto> toPrescriptionTemplateDentalFindingDtoList(List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingList) {
        if(CollectionUtils.isNotEmpty(prescriptionTemplateDentalFindingList)) {
            return prescriptionTemplateDentalFindingList.stream()
                    .map(prescriptionTemplateDentalFinding -> toPrescriptionTemplateDentalFindingDto(prescriptionTemplateDentalFinding)).collect(Collectors.toList());
        }else{
            return List.of();
        }
    }


    public static PrescriptionTemplateDentalFinding mapPrescriptionTemplateDentalFinding(PrescriptionTemplate prescriptionTemplate, PrescriptionTemplateDentalFindingDto prescriptionTemplateDentalFindingDto) {
        PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding = PrescriptionTemplateDentalFinding.builder()
                .id(prescriptionTemplateDentalFindingDto.getId())
                .prescriptionTemplateId(prescriptionTemplate.getId())
                .prescriptionTemplate(prescriptionTemplate)
                .otherFinding(prescriptionTemplateDentalFindingDto.getOtherFinding())
                .otherFindingFlag(prescriptionTemplateDentalFindingDto.getOtherFindingFlag())
                .teethId(prescriptionTemplateDentalFindingDto.getTeethId())
                .teethName(prescriptionTemplateDentalFindingDto.getTeethName())
                .teethNcId(prescriptionTemplateDentalFindingDto.getTeethNcId())
                .build();
            prescriptionTemplateDentalFinding.setEnabled(prescriptionTemplateDentalFindingDto.getEnabled());

        return prescriptionTemplateDentalFinding;
    }

    public static List<PrescriptionTemplateDentalFindingDto> mapPrescriptionTemplateDentalFindingDtoList(List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingList) {
        return prescriptionTemplateDentalFindingList.stream().map(prescriptionTemplateDentalFinding -> mapPrescriptionTemplateDentalFindingDto(prescriptionTemplateDentalFinding)).collect(Collectors.toList());
    }

    public static PrescriptionTemplateDentalFindingDto mapPrescriptionTemplateDentalFindingDto(PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding) {
        return PrescriptionTemplateDentalFindingDto.builder()
                .id(prescriptionTemplateDentalFinding.getId())
                .otherFinding(prescriptionTemplateDentalFinding.getOtherFinding())
                .otherFindingFlag(prescriptionTemplateDentalFinding.getOtherFindingFlag())
//            .admissionId(prescriptionTemplateDentalFinding.getAdmissionId())
                .teethId(prescriptionTemplateDentalFinding.getTeethId())
                .teethName(prescriptionTemplateDentalFinding.getTeethName())
                .teethNcId(prescriptionTemplateDentalFinding.getTeethNcId())
                .createdDate(prescriptionTemplateDentalFinding.getCreatedDate())
                .lastModifiedDate(prescriptionTemplateDentalFinding.getLastModifiedDate())
                .enabled(prescriptionTemplateDentalFinding.getEnabled())
                .build();
    }
}
