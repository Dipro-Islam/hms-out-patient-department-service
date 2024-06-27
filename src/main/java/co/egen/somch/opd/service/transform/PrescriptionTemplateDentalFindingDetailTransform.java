package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalFindingDetailDto;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFinding;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFindingDetail;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.entity.QPrescriptionTemplateDentalFindingDetail.prescriptionTemplateDentalFindingDetail;

public class PrescriptionTemplateDentalFindingDetailTransform {

    public static PrescriptionTemplateDentalFindingDetail toPrescriptionTemplateDentalFindingDetail(PrescriptionTemplateDentalFindingDetailDto prescriptionTemplateDentalFindingDetailDto){
        if(Objects.isNull(prescriptionTemplateDentalFindingDetailDto)){
            return null;
        }
        var prescriptionTemplateDentalFindingDetail = new PrescriptionTemplateDentalFindingDetail();
        BeanUtils.copyProperties(prescriptionTemplateDentalFindingDetailDto,prescriptionTemplateDentalFindingDetail);
        return prescriptionTemplateDentalFindingDetail;
    }

    public static PrescriptionTemplateDentalFindingDetailDto toPrescriptionTemplateDentalFindingDetailDto(PrescriptionTemplateDentalFindingDetail prescriptionTemplateDentalFindingDetail){
        var prescriptionTemplateDentalFindingDetailDto = new PrescriptionTemplateDentalFindingDetailDto();
        BeanUtils.copyProperties(prescriptionTemplateDentalFindingDetail,prescriptionTemplateDentalFindingDetailDto);
        return prescriptionTemplateDentalFindingDetailDto;
    }

    public static List<PrescriptionTemplateDentalFindingDetail> toPrescriptionTemplateDentalFindingDetailList(List<PrescriptionTemplateDentalFindingDetailDto> prescriptionTemplateDentalFindingDetailDtoList) {
        if(CollectionUtils.isNotEmpty(prescriptionTemplateDentalFindingDetailDtoList)) {
            return prescriptionTemplateDentalFindingDetailDtoList.stream()
                    .map(prescriptionTemplateDentalFindingDetailDto -> toPrescriptionTemplateDentalFindingDetail(prescriptionTemplateDentalFindingDetailDto)).collect(Collectors.toList());
        } else{
            return List.of();
        }
    }

    public static List<PrescriptionTemplateDentalFindingDetailDto> toPrescriptionTemplateDentalFindingDetailDtoList(List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList) {
        if(CollectionUtils.isNotEmpty(prescriptionTemplateDentalFindingDetailList)) {
            return prescriptionTemplateDentalFindingDetailList.stream()
                    .map(prescriptionTemplateDentalFindingDetail -> toPrescriptionTemplateDentalFindingDetailDto(prescriptionTemplateDentalFindingDetail)).collect(Collectors.toList());
        }else {
            return List.of();
        }
    }

    public static List<PrescriptionTemplateDentalFindingDetail> mapPrescriptionTemplateDentalFindingDetailList(PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding,
                                                                                                               List<PrescriptionTemplateDentalFindingDetailDto> prescriptionTemplateDentalFindingDetailDtoList) {
        return prescriptionTemplateDentalFindingDetailDtoList.stream().map(prescriptionTemplateDentalFindingDetailDto ->
                mapPrescriptionTemplateDentalFindingDetail(prescriptionTemplateDentalFinding, prescriptionTemplateDentalFindingDetailDto)).collect(Collectors.toList());
    }

    public static PrescriptionTemplateDentalFindingDetail mapPrescriptionTemplateDentalFindingDetail(
            PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding, PrescriptionTemplateDentalFindingDetailDto prescriptionTemplateDentalFindingDetailDto) {
        var t=  PrescriptionTemplateDentalFindingDetail.builder()
                .id(prescriptionTemplateDentalFindingDetailDto.getId())
                .prescriptionTemplateDentalFindingId(prescriptionTemplateDentalFinding.getId())
                .prescriptionTemplateDentalFinding(prescriptionTemplateDentalFinding)
                .opdLookupDetailId(prescriptionTemplateDentalFindingDetailDto.getOpdLookupDetailId())
                .opdLookupDetailName(prescriptionTemplateDentalFindingDetailDto.getOpdLookupDetailName())
                .userInput(prescriptionTemplateDentalFindingDetailDto.getUserInput())
                .build();
        t.setEnabled(prescriptionTemplateDentalFindingDetailDto.getEnabled());
        return t;
    }

    public static List<PrescriptionTemplateDentalFindingDetailDto> mapPrescriptionTemplateDentalFindingDetailDtoList(List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList) {
        return prescriptionTemplateDentalFindingDetailList.stream().map(prescriptionTemplateDentalFindingDetail -> mapPrescriptionTemplateDentalFindingDetailDto(prescriptionTemplateDentalFindingDetail)).collect(Collectors.toList());
    }

    public static PrescriptionTemplateDentalFindingDetailDto mapPrescriptionTemplateDentalFindingDetailDto(PrescriptionTemplateDentalFindingDetail prescriptionTemplateDentalFindingDetail) {
        return PrescriptionTemplateDentalFindingDetailDto.builder()
                .id(prescriptionTemplateDentalFindingDetail.getId())
                .prescriptionTemplateDentalFindingId(prescriptionTemplateDentalFindingDetail.getPrescriptionTemplateDentalFindingId())
                .opdLookupDetailId(prescriptionTemplateDentalFindingDetail.getOpdLookupDetailId())
                .opdLookupDetailName(prescriptionTemplateDentalFindingDetail.getOpdLookupDetailName())
                .enabled(prescriptionTemplateDentalFindingDetail.getEnabled())
                .createdDate(prescriptionTemplateDentalFindingDetail.getCreatedDate())
                .lastModifiedDate(prescriptionTemplateDentalFindingDetail.getLastModifiedDate())
                .enabled(prescriptionTemplateDentalFindingDetail.getEnabled())
                .userInput(prescriptionTemplateDentalFindingDetail.getUserInput())
                .build();
    }
}
