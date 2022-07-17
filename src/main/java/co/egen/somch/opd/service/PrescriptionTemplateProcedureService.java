package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.QPrescriptionTemplateProcedure;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.mapPrescriptionTemplateProcedureDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateProcedureService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateProcedure ppro = QPrescriptionTemplateProcedure.prescriptionTemplateProcedure;
    final JPAQuery<PrescriptionTemplateProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionTemplateProcedureList = procedureQuery.from(ppro)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureList)) {
      return mapPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureList);
    }
    return Collections.EMPTY_LIST;
  }

//  public Page<PrescriptionProcedureDto> searchPrescriptionProcedureList(PrescriptionProcedureSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionProcedurePredicate(searchDto);
//
//    final QPrescriptionProcedure pad = QPrescriptionProcedure.prescriptionProcedure;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionProcedure> query = new JPAQuery<>(entityManager);
//    var prescriptionProcedureList = query.from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionProcedureDto> resultList = prescriptionProcedureList.stream()
//        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }
//
//  public Page<PrescriptionProcedureDto> searchPrescriptionProcedurePage(PrescriptionProcedureSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionProcedurePredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionProcedureSortKey.sortKeyMap);
//
//    final QPrescriptionProcedure pad = QPrescriptionProcedure.prescriptionProcedure;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionProcedure> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionProcedure.class));
//    var prescriptionProcedureList = querydsl.applySorting(pageable.getSort(), query).from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionProcedureDto> resultList = prescriptionProcedureList.stream()
//        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
}
