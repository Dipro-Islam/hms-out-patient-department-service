package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionInvestigationSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionInvestigationDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionInvestigation;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionInvestigation;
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

import static co.egen.somch.opd.service.predicate.PrescriptionInvestigationPredicateService.getPrescriptionInvestigationPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionInvestigationDto;

@Service
@AllArgsConstructor
public class PrescriptionInvestigationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public Page<PrescriptionInvestigationDto> searchPrescriptionInvestigationList(PrescriptionInvestigationSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionInvestigationPredicate(searchDto);

    final QPrescriptionInvestigation pad = QPrescriptionInvestigation.prescriptionInvestigation;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionInvestigation> query = new JPAQuery<>(entityManager);
    var prescriptionInvestigationList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionInvestigationDto> resultList = prescriptionInvestigationList.stream()
        .map(prescriptionInvestigation -> mapPrescriptionInvestigationDto(prescription, prescriptionDto, prescriptionInvestigation))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
