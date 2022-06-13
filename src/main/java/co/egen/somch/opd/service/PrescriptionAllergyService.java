package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionAllergySearchDto;
import co.egen.somch.opd.dto.PrescriptionAllergyDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAllergy;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAllergy;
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

import static co.egen.somch.opd.service.predicate.PrescriptionAllergyPredicateService.getPrescriptionAllergyPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.mapPrescriptionAllergyDto;
import static co.egen.somch.opd.service.transform.PrescriptionAllergyTransform.mapPrescriptionAllergyDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionAllergyService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionAllergyDto> prescriptionAllergyDtoListByPrescriptionId(String id, PrescriptionDto prescriptionDto) {
    final QPrescriptionAllergy pal = QPrescriptionAllergy.prescriptionAllergy;
    final JPAQuery<PrescriptionAllergy> allergyQuery = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = allergyQuery.from(pal)
        .where(pal.enabled.eq(true)
            .and(pal.prescriptionId.eq(id)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAllergyList)) {
      return mapPrescriptionAllergyDtoList(prescriptionAllergyList, prescriptionDto);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionAllergyDto> searchPrescriptionAllergyList(PrescriptionAllergySearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionAllergyPredicate(searchDto);

    final QPrescriptionAllergy pad = QPrescriptionAllergy.prescriptionAllergy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAllergy> query = new JPAQuery<>(entityManager);
    var prescriptionAllergyList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAllergyDto> resultList = prescriptionAllergyList.stream()
        .map(prescriptionAllergy -> mapPrescriptionAllergyDto(prescriptionDto, prescriptionAllergy))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
