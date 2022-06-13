package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionPastHistorySearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionPastHistoryDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionPastHistory;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionPastHistory;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionPastHistoryPredicateService.getPrescriptionPastHistoryPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistoryDto;
import static co.egen.somch.opd.service.transform.PrescriptionPastHistoryTransform.mapPrescriptionPastHistoryDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionPastHistoryService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionPastHistoryDto> prescriptionPastHistoryDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionPastHistory phis = QPrescriptionPastHistory.prescriptionPastHistory;
    final JPAQuery<PrescriptionPastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = pastHistoryQuery.from(phis)
        .where(phis.enabled.eq(true)
            .and(phis.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionPastHistoryDtoList(prescriptionPastHistoryList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionPastHistoryDto> searchPrescriptionPastHistoryList(PrescriptionPastHistorySearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionPastHistoryPredicate(searchDto);

    final QPrescriptionPastHistory pad = QPrescriptionPastHistory.prescriptionPastHistory;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPastHistory> query = new JPAQuery<>(entityManager);
    var prescriptionPastHistoryList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionPastHistoryDto> resultList = prescriptionPastHistoryList.stream()
        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescriptionDto, prescriptionPastHistory))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
