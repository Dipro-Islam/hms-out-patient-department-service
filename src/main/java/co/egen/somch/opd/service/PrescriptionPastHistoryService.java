package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionPastHistorySearchDto;
import co.egen.somch.opd.dto.PrescriptionAdviceDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionPastHistoryDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionAdvicePredicateService.getPrescriptionAdvicePredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionPastHistoryPredicateService.getPrescriptionPastHistoryPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionPastHistoryService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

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
        .map(prescriptionPastHistory -> mapPrescriptionPastHistoryDto(prescription, prescriptionDto, prescriptionPastHistory))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
