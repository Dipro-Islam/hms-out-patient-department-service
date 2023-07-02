package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;
import co.egen.somch.opd.entity.QPrescriptionDentalFinding;
import co.egen.somch.opd.repository.PrescriptionDentalFindingRepository;
import co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform;
import co.egen.somch.opd.service.transform.PrescriptionDentalFindingTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform.mapPrescriptionDentalFindingDetailDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionDentalFindingService {
    private final PrescriptionDentalFindingRepository prescriptionDentalFindingRepository;
    private final PrescriptionDentalFindingDetailService prescriptionDentalFindingDetailService;
    private final EntityManager entityManager;


    @Transactional
    public void savePrescriptionDentalFinding(Prescription prescription, List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        prescriptionDentalFindingDtoList.forEach(e->{
            PrescriptionDentalFinding prescriptionDentalFinding =PrescriptionDentalFindingTransform.toPrescriptionDentalFinding(e);
            prescriptionDentalFinding.setPrescription(prescription);
            prescriptionDentalFinding.setPrescriptionId(prescription.getId());
            prescriptionDentalFinding.setPrescriptionNcId(prescription.getPrescriptionNcId());
            prescriptionDentalFinding.setPatientId(prescription.getPatientId());
            prescriptionDentalFinding.setPatientRegId(prescription.getPatientRegId());
            prescriptionDentalFinding.setAdmissionId(prescription.getAdmissionId());
            prescriptionDentalFinding.setAdmissionNcId(prescription.getAdmissionNcId());
            prescriptionDentalFinding.setEnabled(true);
            PrescriptionDentalFinding prescriptionDentalFindingFromDb =prescriptionDentalFindingRepository.save(prescriptionDentalFinding);
            prescriptionDentalFindingDetailService.savePrescriptionDentalFindingDetail(prescriptionDentalFindingFromDb,e.getPrescriptionDentalFindingDetailDtoList());
        });

    }
/*    public void updatePrescriptionDentalFinding(Prescription prescription, List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalFindingDtoList)) {
            List<PrescriptionDentalFinding> prescriptionDentalFindingList = prescriptionDentalFindingDtoList.stream()
                    .map(prescriptionDentalFindingDto -> mapPrescriptionDentalFinding(prescription, prescriptionDentalFindingDto))
                    .collect(Collectors.toList());
            prescriptionDentalFindingRepository.saveAll(prescriptionDentalFindingList);
        }
    }*/
    public void updatePrescriptionDentalFinding(Prescription prescription, List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
        if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalFindingDtoList)) {
            prescriptionDentalFindingDtoList.forEach(e->{
                PrescriptionDentalFinding prescriptionDentalFinding =PrescriptionDentalFindingTransform.toPrescriptionDentalFinding(e);
                prescriptionDentalFinding.setPrescription(prescription);
                prescriptionDentalFinding.setPrescriptionId(prescription.getId());
                prescriptionDentalFinding.setPrescriptionNcId(prescription.getPrescriptionNcId());
                prescriptionDentalFinding.setPatientId(prescription.getPatientId());
                prescriptionDentalFinding.setPatientRegId(prescription.getPatientRegId());
                prescriptionDentalFinding.setAdmissionId(prescription.getAdmissionId());
                prescriptionDentalFinding.setAdmissionNcId(prescription.getAdmissionNcId());
                PrescriptionDentalFinding prescriptionDentalFindingFromDb = prescriptionDentalFindingRepository.save(prescriptionDentalFinding);
                prescriptionDentalFindingDetailService.updatePrescriptionDentalFindingDetail(
                        prescriptionDentalFindingFromDb,e.getPrescriptionDentalFindingDetailDtoList());
            });
        }
    }

    public List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoListByPrescriptionId(String prescriptionId) {
        final QPrescriptionDentalFinding qPrescriptionDentalFinding = QPrescriptionDentalFinding.prescriptionDentalFinding;
        final JPAQuery<PrescriptionDentalFinding> query = new JPAQuery<>(entityManager);
        var prescriptionDentalFindingList = query.from(qPrescriptionDentalFinding)
                .where(qPrescriptionDentalFinding.enabled.eq(true)
                        .and(qPrescriptionDentalFinding.prescriptionId.eq(prescriptionId)))
                .fetch();

        if (!CollectionUtils.isEmpty(prescriptionDentalFindingList)) {
            List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList = mapPrescriptionDentalFindingDtoList(prescriptionDentalFindingList);
            for (PrescriptionDentalFindingDto prescriptionDentalFindingDto : prescriptionDentalFindingDtoList) {
                List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList = prescriptionDentalFindingDetailService
                        .prescriptionDentalFindingDetailListByPrescriptionDentalFindingId(prescriptionDentalFindingDto.getId());
                prescriptionDentalFindingDto.setPrescriptionDentalFindingDetailDtoList(mapPrescriptionDentalFindingDetailDtoList(prescriptionDentalFindingDetailList));
            }
            return prescriptionDentalFindingDtoList;
        }
        return Collections.EMPTY_LIST;
    }
}
