package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.dto.PrescriptionChronicDiseaseDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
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

import static co.egen.somch.opd.service.predicate.PrescriptionChronicDiseasePredicateService.getPrescriptionChronicDiseasePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDiseaseDto;
import static co.egen.somch.opd.service.transform.PrescriptionChronicDiseaseTransform.mapPrescriptionChronicDiseaseDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionChronicDiseaseService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionChronicDiseaseDto> prescriptionChronicDiseaseDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionChronicDisease pchr = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final JPAQuery<PrescriptionChronicDisease> chronicQuery = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = chronicQuery.from(pchr)
        .where(pchr.enabled.eq(true)
            .and(pchr.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionChronicDiseaseList)) {
      return mapPrescriptionChronicDiseaseDtoList(prescriptionChronicDiseaseList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionChronicDiseaseDto> searchPrescriptionChronicDiseaseList(PrescriptionChronicDiseaseSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionChronicDiseasePredicate(searchDto);

    final QPrescriptionChronicDisease pad = QPrescriptionChronicDisease.prescriptionChronicDisease;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChronicDisease> query = new JPAQuery<>(entityManager);
    var prescriptionChronicDiseaseList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionChronicDiseaseDto> resultList = prescriptionChronicDiseaseList.stream()
        .map(prescriptionChronicDisease -> mapPrescriptionChronicDiseaseDto(prescriptionDto, prescriptionChronicDisease))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
