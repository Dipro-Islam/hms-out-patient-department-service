package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionVitalSearchDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionVitalDto;
import co.egen.somch.opd.entity.*;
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

import static co.egen.somch.opd.service.predicate.PrescriptionVitalPredicateService.getPrescriptionVitalPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.mapPrescriptionVitalDto;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.mapPrescriptionVitalDtoList;

@Service
@AllArgsConstructor
public class PrescriptionVitalService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionVitalDto> prescriptionVitalDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionVital pv = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> vitalQuery = new JPAQuery<>(entityManager);
    var prescriptionVitalList = vitalQuery.from(pv)
        .where(pv.enabled.eq(true)
            .and(pv.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionVitalList)) {
      return mapPrescriptionVitalDtoList(prescriptionVitalList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionVitalDto> searchPrescriptionVitalList(PrescriptionVitalSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionVitalPredicate(searchDto);

    final QPrescriptionVital pad = QPrescriptionVital.prescriptionVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionVital> query = new JPAQuery<>(entityManager);
    var prescriptionVitalList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionVitalDto> resultList = prescriptionVitalList.stream()
        .map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionDto, prescriptionVital))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
