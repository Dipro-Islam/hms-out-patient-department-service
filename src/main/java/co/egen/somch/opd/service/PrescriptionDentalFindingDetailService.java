package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;
import co.egen.somch.opd.repository.PrescriptionDentalFindingDetailRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform.mapPrescriptionDentalFindingDetailList;

@Service
@AllArgsConstructor
public class PrescriptionDentalFindingDetailService {
    private final PrescriptionDentalFindingDetailRepository prescriptionDentalFindingDetailRepository;
    private final EntityManager entityManager;

    public void savePrescriptionDentalFindingDetail(List<PrescriptionDentalFinding> prescriptionDentalFindingList,
                                                    List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        Map<String, List<PrescriptionDentalFindingDetailDto>> tempMap = prescriptionDentalFindingDtoList.stream()
                .collect(Collectors.toMap(prescriptionDentalFindingDto -> prescriptionDentalFindingDto.getTeethId(),
                        prescriptionDentalFindingDto -> prescriptionDentalFindingDto.getPrescriptionDentalFindingDetailDtoList()));
        List<List<PrescriptionDentalFindingDetail>> prescriptionDentalFindingDetailList = prescriptionDentalFindingList
                .stream().filter(prescriptionDentalFinding -> tempMap.containsKey(prescriptionDentalFinding.getTeethId()))
                .map(prescriptionDentalFinding -> mapPrescriptionDentalFindingDetailList(prescriptionDentalFinding,
                        tempMap.get(prescriptionDentalFinding.getTeethId())))
                .collect(Collectors.toList());
        List<PrescriptionDentalFindingDetail> flattenedPrescriptionDentalFindingDetailList = prescriptionDentalFindingDetailList.stream()
                .flatMap(dentalFindingDetailList -> dentalFindingDetailList.stream()) .collect(Collectors.toList());
        prescriptionDentalFindingDetailRepository.saveAll(flattenedPrescriptionDentalFindingDetailList);
    }
}
