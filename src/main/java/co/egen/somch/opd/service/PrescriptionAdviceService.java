package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.dto.PrescriptionAdviceDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAdvice;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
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

import static co.egen.somch.opd.service.predicate.PrescriptionAdvicePredicateService.getPrescriptionAdvicePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceDto;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.mapPrescriptionAdviceDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionAdviceService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionAdviceDto> prescriptionAdviceDtoListByPrescriptionId(String id, PrescriptionDto responseDto) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = adviceQuery.from(pad)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAdviceList)) {
      return mapPrescriptionAdviceDtoList(prescriptionAdviceList, responseDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionAdviceDto> searchPrescriptionAdviceList(PrescriptionAdviceSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionDto, prescriptionAdvice))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
