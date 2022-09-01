package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionVitalSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionVital;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionVital;
import co.egen.somch.opd.repository.PrescriptionVitalRepository;
import co.egen.somch.opd.service.enums.PrescriptionVitalSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionVitalPredicateService.getPrescriptionVitalPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionVitalTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionVitalService {
  private final PrescriptionVitalRepository prescriptionVitalRepository;
  private final EntityManager entityManager;

  public void savePrescriptionVital(Prescription prescription, List<PrescriptionVitalDto> prescriptionVitalDtoList){
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionVitalDtoList)) {
      prescriptionVitalRepository.saveAll(mapPrescriptionVitalList(prescription, prescriptionVitalDtoList));
    }
  }

  public List<PrescriptionVitalDto> prescriptionVitalDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionVital pv = QPrescriptionVital.prescriptionVital;
    final JPAQuery<PrescriptionVital> vitalQuery = new JPAQuery<>(entityManager);
    var prescriptionVitalList = vitalQuery.from(pv)
        .where(pv.enabled.eq(true)
            .and(pv.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionVitalList)) {
      return mapPrescriptionVitalDtoList(prescriptionVitalList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionVitalDto> searchPrescriptionVitalList(PrescriptionVitalSearchDto searchDto) {
    Predicate predicate = getPrescriptionVitalPredicate(searchDto);

    final QPrescriptionVital pad = QPrescriptionVital.prescriptionVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionVital> query = new JPAQuery<>(entityManager);
    var prescriptionVitalList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionVitalDto> resultList = prescriptionVitalList.stream()
        .map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionVital))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionVitalDto> searchPrescriptionVitalPage(PrescriptionVitalSearchDto searchDto) {
    Predicate predicate = getPrescriptionVitalPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionVitalSortKey.sortKeyMap);

    final QPrescriptionVital pad = QPrescriptionVital.prescriptionVital;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionVital> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionVital.class));
    var prescriptionVitalList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionVitalDto> resultList = prescriptionVitalList.stream()
        .map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionVital))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionVitalByPrescriptionId(Prescription prescription, List<PrescriptionVitalDto> requestedPrescriptionVitalDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionVitalDto> fetchedPrescriptionVitalDtoList = prescriptionVitalDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionVitalDto> deletedPrescriptionVitalDtoList = fetchedPrescriptionVitalDtoList.stream()
              .filter(request -> !requestedPrescriptionVitalDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionVital> deletedPrescriptionVitalList = deletedPrescriptionVitalDtoList.stream().map(
              prescriptionVitalDto -> {
                PrescriptionVital prescriptionVital = mapPrescriptionVital(prescription, prescriptionVitalDto);
                prescriptionVital.setEnabled(false);
                return prescriptionVital;
              }).collect(Collectors.toList());

      List<PrescriptionVitalDto> savedPrescriptionVitalDtoList = requestedPrescriptionVitalDtoList.stream().filter(
                      request -> !fetchedPrescriptionVitalDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionVital> savedPrescriptionVitalList = savedPrescriptionVitalDtoList.stream()
              .map(prescriptionVitalDto -> mapPrescriptionVital(prescription, prescriptionVitalDto))
              .collect(Collectors.toList());

      List<PrescriptionVitalDto> updatedPrescriptionVitalDtoList = requestedPrescriptionVitalDtoList.stream().filter(
                      request -> fetchedPrescriptionVitalDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionVital> updatedPrescriptionVitalList = updatedPrescriptionVitalDtoList.stream()
              .map(prescriptionVitalDto -> mapPrescriptionVital(prescription, prescriptionVitalDto))
              .collect(Collectors.toList());

      List<PrescriptionVital> tempList = Stream.concat(
              deletedPrescriptionVitalList.stream(),
              savedPrescriptionVitalList.stream()).collect(Collectors.toList());
      List<PrescriptionVital> prescriptionVitalList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionVitalList.stream()).collect(Collectors.toList());
      prescriptionVitalRepository.saveAll(prescriptionVitalList);
    }
  }
}
