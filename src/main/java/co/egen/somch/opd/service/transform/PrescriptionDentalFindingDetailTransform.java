package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionDentalFindingDetailTransform {
    public static List<PrescriptionDentalFindingDetail> mapPrescriptionDentalFindingDetailList(PrescriptionDentalFinding prescriptionDentalFinding,
                                                                                               List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailDtoList) {
        return prescriptionDentalFindingDetailDtoList.stream().map(prescriptionDentalFindingDetailDto ->
                mapPrescriptionDentalFindingDetail(prescriptionDentalFinding, prescriptionDentalFindingDetailDto)).collect(Collectors.toList());
    }

    public static PrescriptionDentalFindingDetail mapPrescriptionDentalFindingDetail(PrescriptionDentalFinding prescriptionDentalFinding, PrescriptionDentalFindingDetailDto prescriptionDentalFindingDetailDto) {
        return PrescriptionDentalFindingDetail.builder()
                .prescriptionDentalFindingId(prescriptionDentalFinding.getId())
                .prescriptionDentalFinding(prescriptionDentalFinding)
                .clinicalFindingId(prescriptionDentalFindingDetailDto.getClinicalFindingId())
                .clinicalFindingName(prescriptionDentalFindingDetailDto.getClinicalFindingName())
                .build();
    }

    public static List<PrescriptionDentalFindingDetailDto> mapPrescriptionDentalFindingDetailDtoList(List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList) {
        return prescriptionDentalFindingDetailList.stream().map(prescriptionDentalFindingDetail -> mapPrescriptionDentalFindingDetailDto(prescriptionDentalFindingDetail)).collect(Collectors.toList());
    }

    public static PrescriptionDentalFindingDetailDto mapPrescriptionDentalFindingDetailDto(PrescriptionDentalFindingDetail prescriptionDentalFindingDetail) {
        return PrescriptionDentalFindingDetailDto.builder()
                .id(prescriptionDentalFindingDetail.getId())
                .prescriptionDentalFindingId(prescriptionDentalFindingDetail.getPrescriptionDentalFindingId())
                .clinicalFindingId(prescriptionDentalFindingDetail.getClinicalFindingId())
                .clinicalFindingName(prescriptionDentalFindingDetail.getClinicalFindingName())
                .enabled(prescriptionDentalFindingDetail.getEnabled())
                .createdDate(prescriptionDentalFindingDetail.getCreatedDate())
                .lastModifiedDate(prescriptionDentalFindingDetail.getLastModifiedDate())
                .build();
    }
}
