package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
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
}
