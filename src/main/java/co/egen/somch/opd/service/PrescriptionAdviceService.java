package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionAdviceDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionAdviceSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionAdvice;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionAdvice;
import co.egen.somch.opd.repository.PrescriptionAdviceRepository;
import co.egen.somch.opd.service.enums.PrescriptionAdviceSortKey;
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
import static co.egen.somch.opd.service.predicate.PrescriptionAdvicePredicateService.getPrescriptionAdvicePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionAdviceTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionAdviceService {
  private final PrescriptionAdviceRepository prescriptionAdviceRepository;
  private final EntityManager entityManager;

  public void savePrescriptionAdvice(Prescription prescription, List<PrescriptionAdviceDto> prescriptionAdviceDtoList){
      if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionAdviceDtoList)) {
          prescriptionAdviceRepository.saveAll(mapPrescriptionAdviceList(prescription, prescriptionAdviceDtoList));
      }
  }

  public List<PrescriptionAdviceDto> prescriptionAdviceDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final JPAQuery<PrescriptionAdvice> adviceQuery = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = adviceQuery.from(pad)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionId.eq(prescriptionId)))
        .fetch();

    if (!CollectionUtils.isEmpty(prescriptionAdviceList)) {
      return mapPrescriptionAdviceDtoList(prescriptionAdviceList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionAdviceDto> searchPrescriptionAdviceList(PrescriptionAdviceSearchDto searchDto) {
    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
    var prescriptionAdviceList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  public Page<PrescriptionAdviceDto> searchPrescriptionAdvicePage(PrescriptionAdviceSearchDto searchDto) {
    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionAdviceSortKey.sortKeyMap);

    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionAdvice.class));
    var prescriptionAdviceList = querydsl.applySorting(pageable.getSort(), query).from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public void updatePrescriptionAdviceByPrescriptionId(Prescription prescription, List<PrescriptionAdviceDto> requestedPrescriptionAdviceDtoList) {
    if (Objects.nonNull(prescription)) {
      List<PrescriptionAdviceDto> fetchedPrescriptionAdviceDtoList = prescriptionAdviceDtoListByPrescriptionId(prescription.getId());
      List<PrescriptionAdviceDto> deletedPrescriptionAdviceDtoList = fetchedPrescriptionAdviceDtoList.stream()
              .filter(request -> !requestedPrescriptionAdviceDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAdvice> deletedPrescriptionAdviceList = deletedPrescriptionAdviceDtoList.stream().map(
              prescriptionAdviceDto -> {
                PrescriptionAdvice prescriptionAdvice = mapPrescriptionAdvice(prescription, prescriptionAdviceDto);
                prescriptionAdvice.setEnabled(false);
                return prescriptionAdvice;
              }).collect(Collectors.toList());

      List<PrescriptionAdviceDto> savedPrescriptionAdviceDtoList = requestedPrescriptionAdviceDtoList.stream().filter(
                      request -> !fetchedPrescriptionAdviceDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAdvice> savedPrescriptionAdviceList = savedPrescriptionAdviceDtoList.stream()
              .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
              .collect(Collectors.toList());

      List<PrescriptionAdviceDto> updatedPrescriptionAdviceDtoList = requestedPrescriptionAdviceDtoList.stream().filter(
                      request -> fetchedPrescriptionAdviceDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionAdvice> updatedPrescriptionAdviceList = updatedPrescriptionAdviceDtoList.stream()
              .map(prescriptionAdviceDto -> mapPrescriptionAdvice(prescription, prescriptionAdviceDto))
              .collect(Collectors.toList());

      List<PrescriptionAdvice> tempList = Stream.concat(
              deletedPrescriptionAdviceList.stream(),
              savedPrescriptionAdviceList.stream()).collect(Collectors.toList());
      List<PrescriptionAdvice> prescriptionAdviceList = Stream.concat(
              tempList.stream(),
              updatedPrescriptionAdviceList.stream()).collect(Collectors.toList());
      prescriptionAdviceRepository.saveAll(prescriptionAdviceList);
    }
  }
}
