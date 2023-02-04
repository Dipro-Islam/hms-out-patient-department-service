package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.BeanUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionDentalFindingDetailTransform {

    public static PrescriptionDentalFindingDetail toPrescriptionDentalFindingDetail(PrescriptionDentalFindingDetailDto prescriptionDentalFindingDetailDto){
        if(Objects.isNull(prescriptionDentalFindingDetailDto)){
            return null;
        }
        var prescriptionDentalFindingDetail = new PrescriptionDentalFindingDetail();
        BeanUtils.copyProperties(prescriptionDentalFindingDetailDto,prescriptionDentalFindingDetail);
        return prescriptionDentalFindingDetail;
    }

    public static PrescriptionDentalFindingDetailDto toPrescriptionDentalFindingDetailDto(PrescriptionDentalFindingDetail prescriptionDentalFindingDetail){
        var prescriptionDentalFindingDetailDto = new PrescriptionDentalFindingDetailDto();
        BeanUtils.copyProperties(prescriptionDentalFindingDetail,prescriptionDentalFindingDetailDto);
        return prescriptionDentalFindingDetailDto;
    }

    public static List<PrescriptionDentalFindingDetail> toPrescriptionDentalFindingDetailList(List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailDtoList) {
        if(CollectionUtils.isNotEmpty(prescriptionDentalFindingDetailDtoList)) {
            return prescriptionDentalFindingDetailDtoList.stream()
                    .map(prescriptionDentalFindingDetailDto -> toPrescriptionDentalFindingDetail(prescriptionDentalFindingDetailDto)).collect(Collectors.toList());
        } else{
            return List.of();
        }
    }

    public static List<PrescriptionDentalFindingDetailDto> toPrescriptionDentalFindingDetailDtoList(List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList) {
        if(CollectionUtils.isNotEmpty(prescriptionDentalFindingDetailList)) {
            return prescriptionDentalFindingDetailList.stream()
                    .map(prescriptionDentalFindingDetail -> toPrescriptionDentalFindingDetailDto(prescriptionDentalFindingDetail)).collect(Collectors.toList());
        }else {
            return List.of();
        }
    }

    public static List<PrescriptionDentalFindingDetail> mapPrescriptionDentalFindingDetailList(PrescriptionDentalFinding prescriptionDentalFinding,
                                                                                               List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailDtoList) {
        return prescriptionDentalFindingDetailDtoList.stream().map(prescriptionDentalFindingDetailDto ->
                mapPrescriptionDentalFindingDetail(prescriptionDentalFinding, prescriptionDentalFindingDetailDto)).collect(Collectors.toList());
    }

    public static PrescriptionDentalFindingDetail mapPrescriptionDentalFindingDetail(
            PrescriptionDentalFinding prescriptionDentalFinding, PrescriptionDentalFindingDetailDto prescriptionDentalFindingDetailDto) {
        var t=  PrescriptionDentalFindingDetail.builder()
                .id(prescriptionDentalFindingDetailDto.getId())
                .prescriptionDentalFindingId(prescriptionDentalFinding.getId())
                .prescriptionDentalFinding(prescriptionDentalFinding)
                .opdLookupDetailId(prescriptionDentalFindingDetailDto.getOpdLookupDetailId())
                .opdLookupDetailName(prescriptionDentalFindingDetailDto.getOpdLookupDetailName())
                .userInput(prescriptionDentalFindingDetailDto.getUserInput())
                .build();
        t.setEnabled(prescriptionDentalFindingDetailDto.getEnabled());
        return t;
    }

    public static List<PrescriptionDentalFindingDetailDto> mapPrescriptionDentalFindingDetailDtoList(List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList) {
        return prescriptionDentalFindingDetailList.stream().map(prescriptionDentalFindingDetail -> mapPrescriptionDentalFindingDetailDto(prescriptionDentalFindingDetail)).collect(Collectors.toList());
    }

    public static PrescriptionDentalFindingDetailDto mapPrescriptionDentalFindingDetailDto(PrescriptionDentalFindingDetail prescriptionDentalFindingDetail) {
        return PrescriptionDentalFindingDetailDto.builder()
                .id(prescriptionDentalFindingDetail.getId())
                .prescriptionDentalFindingId(prescriptionDentalFindingDetail.getPrescriptionDentalFindingId())
                .opdLookupDetailId(prescriptionDentalFindingDetail.getOpdLookupDetailId())
                .opdLookupDetailName(prescriptionDentalFindingDetail.getOpdLookupDetailName())
                .enabled(prescriptionDentalFindingDetail.getEnabled())
                .createdDate(prescriptionDentalFindingDetail.getCreatedDate())
                .lastModifiedDate(prescriptionDentalFindingDetail.getLastModifiedDate())
                .enabled(prescriptionDentalFindingDetail.getEnabled())
                .userInput(prescriptionDentalFindingDetail.getUserInput())
                .build();
    }
}
