package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalClinicalFindingDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalClinicalFinding;
import co.egen.somch.opd.entity.QPrescriptionDentalClinicalFinding;
import co.egen.somch.opd.repository.PrescriptionDentalClinicalFindingRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalClinicalFindingTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionDentalClinicalFindingService {
  private final PrescriptionDentalClinicalFindingRepository prescriptionDentalClinicalFindingRepository;
  private final EntityManager entityManager;

  public void savePrescriptionDentalClinicalFinding(Prescription prescription, List<PrescriptionDentalClinicalFindingDto> prescriptionDentalClinicalFindingDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalClinicalFindingDtoList)) {
      prescriptionDentalClinicalFindingRepository.saveAll(mapPrescriptionDentalClinicalFindingList(prescription, prescriptionDentalClinicalFindingDtoList));
    }
  }

  public void updatePrescriptionDentalClinicalFinding(Prescription prescription, List<PrescriptionDentalClinicalFindingDto> prescriptionDentalClinicalFindingDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalClinicalFindingDtoList)) {
      List<PrescriptionDentalClinicalFinding> requestedPrescriptionAdviceList = prescriptionDentalClinicalFindingDtoList.stream()
              .map(prescriptionDentalClinicalFindingDto -> mapPrescriptionDentalClinicalFinding(prescription, prescriptionDentalClinicalFindingDto))
              .collect(Collectors.toList());
      prescriptionDentalClinicalFindingRepository.saveAll(requestedPrescriptionAdviceList);
    }
  }

  public List<PrescriptionDentalClinicalFindingDto> prescriptionDentalClinicalFindingDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionDentalClinicalFinding pdcf = QPrescriptionDentalClinicalFinding.prescriptionDentalClinicalFinding;
    final JPAQuery<PrescriptionDentalClinicalFinding> query = new JPAQuery<>(entityManager);
    var prescriptionDentalClinicalFindingList = query.from(pdcf)
            .where(pdcf.enabled.eq(true)
                    .and(pdcf.prescriptionId.eq(prescriptionId)))
            .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDentalClinicalFindingList)) {
      return mapPrescriptionDentalClinicalFindingDtoList(prescriptionDentalClinicalFindingList);
    }
    return Collections.EMPTY_LIST;
  }
}
