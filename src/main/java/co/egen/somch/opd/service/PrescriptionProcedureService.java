package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionProcedureSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionProcedure;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionProcedure;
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

import static co.egen.somch.opd.service.predicate.PrescriptionProcedurePredicateService.getPrescriptionProcedurePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureDto;
import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionProcedureService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionProcedureDto> prescriptionProcedureDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionProcedure ppro = QPrescriptionProcedure.prescriptionProcedure;
    final JPAQuery<PrescriptionProcedure> procedureQuery = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = procedureQuery.from(ppro)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionProcedureList)) {
      return mapPrescriptionProcedureDtoList(prescriptionProcedureList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionProcedureDto> searchPrescriptionProcedureList(PrescriptionProcedureSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionProcedurePredicate(searchDto);

    final QPrescriptionProcedure pad = QPrescriptionProcedure.prescriptionProcedure;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionProcedure> query = new JPAQuery<>(entityManager);
    var prescriptionProcedureList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionProcedureDto> resultList = prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionDto, prescriptionProcedure))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
