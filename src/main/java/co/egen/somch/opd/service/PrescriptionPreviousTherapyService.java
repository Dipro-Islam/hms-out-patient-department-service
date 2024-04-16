package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionPreviousTherapyDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionPreviousTherapySearchDto;
import co.egen.somch.opd.entity.PrescriptionPreviousTherapy;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionPreviousTherapy;
import co.egen.somch.opd.repository.PrescriptionPreviousTherapyRepository;
import co.egen.somch.opd.service.predicate.PrescriptionPreviousTherapyPredicateService;
import co.egen.somch.opd.service.transform.PrescriptionPreviousTherapyTransform;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor
public class PrescriptionPreviousTherapyService {

  private final PrescriptionPreviousTherapyRepository prescriptionPreviousTherapyRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionPreviousTherapy> savePrescriptionPreviousTherapy(List<PrescriptionPreviousTherapy> prescriptionPreviousTherapyList) {
    prescriptionPreviousTherapyList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Previous Therapy");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionPreviousTherapyList)) {
      return prescriptionPreviousTherapyRepository.saveAll(prescriptionPreviousTherapyList);
    } else {
      throw new UserInformException("Prescription Previous Therapy List is empty");
    }
  }

  public Page<PrescriptionPreviousTherapyDto> searchPrescriptionPreviousTherapyPage(PrescriptionPreviousTherapySearchDto searchDto) {
    Predicate predicate = PrescriptionPreviousTherapyPredicateService.getPredicate(searchDto);
    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());
    final QPrescriptionPreviousTherapy ppt = QPrescriptionPreviousTherapy.prescriptionPreviousTherapy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPreviousTherapy> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionPreviousTherapy.class));
    var prescriptionPreviousTherapyList = querydsl.applySorting(pageable.getSort(), query).from(ppt)
      .leftJoin(ppt.prescription, p)
      .where(predicate)
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .fetch();
    List<PrescriptionPreviousTherapyDto> resultList = prescriptionPreviousTherapyList.stream()
      .map(prescriptionPreviousTherapy -> PrescriptionPreviousTherapyTransform.toPrescriptionPreviousTherapyDto(prescriptionPreviousTherapy))
      .collect(Collectors.toList());
    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public List<PrescriptionPreviousTherapyDto> searchPrescriptionPreviousTherapyList(PrescriptionPreviousTherapySearchDto searchDto) {
    Predicate predicate = PrescriptionPreviousTherapyPredicateService.getPredicate(searchDto);
    final QPrescriptionPreviousTherapy ppt = QPrescriptionPreviousTherapy.prescriptionPreviousTherapy;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionPreviousTherapy> query = new JPAQuery<>(entityManager);
    var prescriptionPreviousTherapyList = query.from(ppt)
      .leftJoin(ppt.prescription, p)
      .where(predicate)
      .fetch();
    if (CollectionUtils.isEmpty(prescriptionPreviousTherapyList)) {
      return Collections.EMPTY_LIST;
    }
    return prescriptionPreviousTherapyList.stream()
      .map(prescriptionPreviousTherapy -> PrescriptionPreviousTherapyTransform.toPrescriptionPreviousTherapyDto(prescriptionPreviousTherapy))
      .collect(Collectors.toList());
  }

}
