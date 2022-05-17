package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionMedicineSearchDto;
import co.egen.somch.opd.dto.PrescriptionMedicineDto;
import co.egen.somch.opd.entity.PrescriptionMedicine;
import co.egen.somch.opd.entity.QItemDetail;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionMedicine;
import co.egen.somch.opd.enums.PrescriptionMedicineSortKey;
import co.egen.somch.opd.enums.SortOrder;
import co.egen.somch.opd.repository.PrescriptionMedicineRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionMedicinePredicateService.getPrescriptionMedicinePredicate;
import static co.egen.somch.opd.service.transform.PrescriptionMedicineTransform.preparePrescriptionMedicine;
import static co.egen.somch.opd.service.transform.PrescriptionMedicineTransform.preparePrescriptionMedicineDto;

@Service
@Transactional
@AllArgsConstructor
public class PrescriptionMedicineService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionMedicineRepository prescriptionMedicineRepository;

  public PrescriptionMedicineDto savePrescriptionMedicine(PrescriptionMedicineDto prescriptionMedicineDto) {
    PrescriptionMedicine prescriptionMedicine = preparePrescriptionMedicine(PrescriptionMedicine.builder(), prescriptionMedicineDto);
    prescriptionMedicine = prescriptionMedicineRepository.save(prescriptionMedicine);
    return preparePrescriptionMedicineDto(prescriptionMedicine, PrescriptionMedicineDto.builder());
  }

  public PrescriptionMedicineDto updatePrescriptionMedicineById(String id, PrescriptionMedicineDto prescriptionMedicineDto) {
    PrescriptionMedicine prescriptionMedicine = entityValidationService.validatePrescriptionMedicine(id);
    var ref = new Object() {
      PrescriptionMedicine updatedPrescriptionMedicine;
    };
    if (Objects.nonNull(prescriptionMedicine)) {
      prescriptionMedicine.setPrescriptionId(prescriptionMedicineDto.getPrescriptionId());
      prescriptionMedicine.setAdmissionId(prescriptionMedicineDto.getAdmissionId());
      prescriptionMedicine.setEnabled(true);
      ref.updatedPrescriptionMedicine = prescriptionMedicineRepository.save(prescriptionMedicine);
    }
    return preparePrescriptionMedicineDto(ref.updatedPrescriptionMedicine, PrescriptionMedicineDto.builder());
  }

  public void disablePrescriptionMedicine(String id) {
    PrescriptionMedicine prescriptionMedicine = entityValidationService.validatePrescriptionMedicine(id);
    if (Objects.nonNull(prescriptionMedicine)) {
      prescriptionMedicine.setEnabled(false);
      prescriptionMedicineRepository.save(prescriptionMedicine);
    }
  }

  public PrescriptionMedicineDto getPrescriptionMedicineById(String id) {
    entityValidationService.validatePrescriptionMedicine(id);

    final QPrescriptionMedicine pe = QPrescriptionMedicine.prescriptionMedicine;
    final QPrescription p = QPrescription.prescription;
    final QItemDetail i = QItemDetail.itemDetail;
    final JPAQuery<PrescriptionMedicine> query = new JPAQuery<>(entityManager);

    var prescriptionMedicine = query.from(pe)
        .leftJoin(pe.prescription, p)
        .leftJoin(pe.itemDetail, i)
        .where(pe.enabled.eq(true)
            .and(pe.id.eq(id)))
        .fetchFirst();

    return preparePrescriptionMedicineDto(prescriptionMedicine, PrescriptionMedicineDto.builder());
  }

  public Page<PrescriptionMedicineDto> searchPrescriptionMedicinePage(PrescriptionMedicineSearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicinePredicate(searchDto);
    Pageable pageable = getPageable(searchDto);

    final QPrescriptionMedicine pe = QPrescriptionMedicine.prescriptionMedicine;
    final QPrescription p = QPrescription.prescription;
    final QItemDetail i = QItemDetail.itemDetail;
    final JPAQuery<PrescriptionMedicine> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedicine.class));
    var prescriptionMedicineList = querydsl.applySorting(pageable.getSort(), query)
        .from(pe)
        .leftJoin(pe.prescription, p)
        .leftJoin(pe.itemDetail, i)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionMedicineDto> resultList = prescriptionMedicineList.stream()
        .map(prescriptionMedicine -> preparePrescriptionMedicineDto(prescriptionMedicine, PrescriptionMedicineDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionMedicineDto> searchPrescriptionMedicineList(PrescriptionMedicineSearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicinePredicate(searchDto);

    final QPrescriptionMedicine pe = QPrescriptionMedicine.prescriptionMedicine;
    final QPrescription p = QPrescription.prescription;
    final QItemDetail i = QItemDetail.itemDetail;
    final JPAQuery<PrescriptionMedicine> query = new JPAQuery<>(entityManager);

    var prescriptionMedicineList = query.from(pe)
        .leftJoin(pe.prescription, p)
        .leftJoin(pe.itemDetail, i)
        .where(predicate)
        .fetch();

    List<PrescriptionMedicineDto> resultList = prescriptionMedicineList.stream()
        .map(prescriptionMedicine -> preparePrescriptionMedicineDto(prescriptionMedicine, PrescriptionMedicineDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }

  private Pageable getPageable(PrescriptionMedicineSearchDto searchDto) { //todo interface for searchDto
    Pageable pageable;
    if (Objects.nonNull(searchDto.getSortKey())) {
      Sort sortCriteria;
      if (searchDto.getSortOrder().equals(SortOrder.DESC.getParamSortOrder())) {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).descending();
      } else {
        sortCriteria = Sort.by(convertToSortKey(searchDto.getSortKey())).ascending();
      }
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(), sortCriteria);
    } else {
      pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize());
    }
    return pageable;
  }

  private String convertToSortKey(String key) {
    return PrescriptionMedicineSortKey.sortKeyMap.get(key);
  }
}
