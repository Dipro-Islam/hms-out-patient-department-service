package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalFindingDetailDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalFindingDetailDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionDentalFindingDetailRepository;
import co.egen.somch.opd.repository.PrescriptionTemplateDentalFindingDetailRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.QueryHints;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingDetailTransform.mapPrescriptionDentalFindingDetail;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDentalFindingDetailTransform.mapPrescriptionTemplateDentalFindingDetail;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDentalFindingDetailService {

  private final PrescriptionTemplateDentalFindingDetailRepository prescriptionTemplateDentalFindingDetailRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionTemplateDentalFindingDetail> savePrescriptionTemplateDentalFindingDetail(
    PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding, List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList) {
    if (Objects.isNull(prescriptionTemplateDentalFinding) || Objects.isNull(prescriptionTemplateDentalFinding.getId())) {
      throw new UserInformException("Prescription Template Dental Finding id is not present ");
    }
    prescriptionTemplateDentalFindingDetailList.forEach(e -> {
      if (!Objects.isNull(e)) {
        e.setPrescriptionTemplateDentalFinding(prescriptionTemplateDentalFinding);
        e.setPrescriptionTemplateDentalFindingId(prescriptionTemplateDentalFinding.getId());
        e.setEnabled(true);
        prescriptionTemplateDentalFindingDetailRepository.save(e);
      }
    });
    return prescriptionTemplateDentalFindingDetailList;
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplateDentalFindingDetail(
    PrescriptionTemplateDentalFinding prescriptionTemplateDentalFindingFromDb, List<PrescriptionTemplateDentalFindingDetailDto> prescriptionTemplateDentalFindingDetailDtoList) {
    if (Objects.nonNull(prescriptionTemplateDentalFindingFromDb) && !CollectionUtils.isEmpty(prescriptionTemplateDentalFindingDetailDtoList)) {
      List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList = prescriptionTemplateDentalFindingDetailDtoList.parallelStream()
        .map(e -> mapPrescriptionTemplateDentalFindingDetail(prescriptionTemplateDentalFindingFromDb, e))
        .collect(Collectors.toList());
      prescriptionTemplateDentalFindingDetailRepository.saveAll(prescriptionTemplateDentalFindingDetailList);
    }
  }

  public List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailListByPrescriptionTemplateDentalFindingId(String id) {
    final QPrescriptionTemplateDentalFinding pdcf = QPrescriptionTemplateDentalFinding.prescriptionTemplateDentalFinding;
    final QPrescriptionTemplateDentalFindingDetail pdcfd = QPrescriptionTemplateDentalFindingDetail.prescriptionTemplateDentalFindingDetail;
    final JPAQuery<PrescriptionTemplateDentalFindingDetail> queryDetail = new JPAQuery<>(entityManager);
    return queryDetail.from(pdcfd)
      .distinct().setHint(QueryHints.PASS_DISTINCT_THROUGH, false)
      .leftJoin(pdcfd.prescriptionTemplateDentalFinding, pdcf).fetchJoin()
      .where(pdcfd.enabled.eq(true)
        .and(pdcfd.prescriptionTemplateDentalFindingId.eq(id)))
      .fetch();
  }

}
