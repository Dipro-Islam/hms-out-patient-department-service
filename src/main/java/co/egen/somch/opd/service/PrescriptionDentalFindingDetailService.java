package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionDentalFindingDetailRepository;
import co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform;
import co.egen.somch.opd.service.transform.PrescriptionDentalFindingTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.QueryHints;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform.mapPrescriptionDentalFindingDetail;
import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform.mapPrescriptionDentalFindingDetailList;
import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingTransform.mapPrescriptionDentalFinding;

@Service
@AllArgsConstructor
public class PrescriptionDentalFindingDetailService {

    private final PrescriptionDentalFindingDetailRepository prescriptionDentalFindingDetailRepository;
    private final EntityManager entityManager;

    @Transactional
    public void savePrescriptionDentalFindingDetail(
            PrescriptionDentalFinding prescriptionDentalFinding,
            List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailDtoList) {

        List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList = PrescriptionDentalFindingDetailTransform
                .toPrescriptionDentalFindingDetailList(prescriptionDentalFindingDetailDtoList);

        prescriptionDentalFindingDetailList.forEach(e->{
            if(!Objects.isNull(e)){
                e.setPrescriptionDentalFinding(prescriptionDentalFinding);
                e.setPrescriptionDentalFindingId(prescriptionDentalFinding.getId());
                e.setEnabled(true);
                prescriptionDentalFindingDetailRepository.save(e);
            }
        });
    }

    public void updatePrescriptionDentalFindingDetail(PrescriptionDentalFinding prescriptionDentalFindingFromDb,
                                                        List<PrescriptionDentalFindingDetailDto> prescriptionDentalFindingDetailDtoList) {
        if (Objects.nonNull(prescriptionDentalFindingFromDb) && !CollectionUtils.isEmpty(prescriptionDentalFindingDetailDtoList)) {
            List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailList = prescriptionDentalFindingDetailDtoList.parallelStream()
                    .map(e -> mapPrescriptionDentalFindingDetail(prescriptionDentalFindingFromDb, e))
                    .collect(Collectors.toList());
            prescriptionDentalFindingDetailRepository.saveAll(prescriptionDentalFindingDetailList);
        }
    }

    public List<PrescriptionDentalFindingDetail> prescriptionDentalFindingDetailListByPrescriptionDentalFindingId(String id) {
        final QPrescriptionDentalFinding pdcf = QPrescriptionDentalFinding.prescriptionDentalFinding;
        final QPrescriptionDentalFindingDetail pdcfd = QPrescriptionDentalFindingDetail.prescriptionDentalFindingDetail;
        final JPAQuery<PrescriptionDentalFindingDetail> queryDetail = new JPAQuery<>(entityManager);
        return queryDetail.from(pdcfd)
                .distinct().setHint(QueryHints.PASS_DISTINCT_THROUGH, false)
                .leftJoin(pdcfd.prescriptionDentalFinding, pdcf).fetchJoin()
                .where(pdcfd.enabled.eq(true)
                        .and(pdcfd.prescriptionDentalFindingId.eq(id)))
                .fetch();
    }
}
