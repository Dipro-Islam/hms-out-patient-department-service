package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionDetailSearchDto;
import co.egen.somch.opd.dto.PrescriptionDetailDto;
import co.egen.somch.opd.entity.PrescriptionDetail;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDetail;
import co.egen.somch.opd.service.enums.PrescriptionDetailSortKey;
import co.egen.somch.opd.repository.PrescriptionDetailRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.common.Utils.getPageable;
import static co.egen.somch.opd.service.predicate.PrescriptionDetailPredicateService.getPrescriptionDetailPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionDetailTransform.preparePrescriptionDetail;
import static co.egen.somch.opd.service.transform.PrescriptionDetailTransform.preparePrescriptionDetailDto;

@Service
@Transactional
@AllArgsConstructor
public class PrescriptionDetailService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionDetailRepository prescriptionDetailRepository;

  public PrescriptionDetailDto savePrescriptionDetail(PrescriptionDetailDto prescriptionDetailDto) {
    PrescriptionDetail prescriptionDetail = preparePrescriptionDetail(PrescriptionDetail.builder(), prescriptionDetailDto);
    prescriptionDetail = prescriptionDetailRepository.save(prescriptionDetail);
    return preparePrescriptionDetailDto(prescriptionDetail, PrescriptionDetailDto.builder());
  }

  public PrescriptionDetailDto updatePrescriptionDetailById(String id, PrescriptionDetailDto prescriptionDetailDto) {
    PrescriptionDetail prescriptionDetail = entityValidationService.validatePrescriptionDetail(id);
    var ref = new Object() {
      PrescriptionDetail updatedPrescriptionDetail;
    };
    if (Objects.nonNull(prescriptionDetail)) {
      prescriptionDetail.setPrescriptionId(prescriptionDetailDto.getPrescriptionId());
      prescriptionDetail.setAdmissionId(prescriptionDetailDto.getAdmissionId());
      prescriptionDetail.setHeadId(prescriptionDetailDto.getHeadId());
      prescriptionDetail.setPrescriptionData(prescriptionDetailDto.getPrescriptionData());
      prescriptionDetail.setFinding(prescriptionDetailDto.getFinding());
      prescriptionDetail.setQuantity(prescriptionDetailDto.getQuantity());
      prescriptionDetail.setBillingIndicator(prescriptionDetailDto.getBillingIndicator());
      prescriptionDetail.setDentalTreatmentStep(prescriptionDetailDto.getDentalTreatmentStep());
      prescriptionDetail.setReportDeliveryStatus(prescriptionDetailDto.getReportDeliveryStatus());
      prescriptionDetail.setOtNoteType(prescriptionDetailDto.getOtNoteType());
      prescriptionDetail.setOtRequestId(prescriptionDetailDto.getOtRequestId());
      prescriptionDetail.setUpdatePrescriptionData(prescriptionDetailDto.getUpdatePrescriptionData());
      prescriptionDetail.setEnabled(true);
      ref.updatedPrescriptionDetail = prescriptionDetailRepository.save(prescriptionDetail);
    }
    return preparePrescriptionDetailDto(ref.updatedPrescriptionDetail, PrescriptionDetailDto.builder());
  }

  public void disablePrescriptionDetail(String id) {
    PrescriptionDetail prescriptionDetail = entityValidationService.validatePrescriptionDetail(id);
    if (Objects.nonNull(prescriptionDetail)) {
      prescriptionDetail.setEnabled(false);
      prescriptionDetailRepository.save(prescriptionDetail);
    }
  }

  public PrescriptionDetailDto getPrescriptionDetailById(String id) {
    entityValidationService.validatePrescriptionDetail(id);

    final QPrescriptionDetail pd = QPrescriptionDetail.prescriptionDetail;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionDetail> query = new JPAQuery<>(entityManager);

    var prescriptionDetail = query.from(pd)
        .leftJoin(pd.prescription, p)
        .where(pd.enabled.eq(true)
            .and(pd.id.eq(id)))
        .fetchFirst();

    return preparePrescriptionDetailDto(prescriptionDetail, PrescriptionDetailDto.builder());
  }

  public Page<PrescriptionDetailDto> searchPrescriptionDetailPage(PrescriptionDetailSearchDto searchDto) {
    Predicate predicate = getPrescriptionDetailPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionDetailSortKey.sortKeyMap);

    final QPrescriptionDetail pd = QPrescriptionDetail.prescriptionDetail;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionDetail> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionDetail.class));
    var prescriptionDetailList = querydsl.applySorting(pageable.getSort(), query)
        .from(pd)
        .leftJoin(pd.prescription, p)
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();

    List<PrescriptionDetailDto> resultList = prescriptionDetailList.stream()
        .map(prescriptionDetail -> preparePrescriptionDetailDto(prescriptionDetail, PrescriptionDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }

  public Page<PrescriptionDetailDto> searchPrescriptionDetailList(PrescriptionDetailSearchDto searchDto) {
    Predicate predicate = getPrescriptionDetailPredicate(searchDto);

    final QPrescriptionDetail pd = QPrescriptionDetail.prescriptionDetail;
    final QPrescription p = QPrescription.prescription;
    final JPAQuery<PrescriptionDetail> query = new JPAQuery<>(entityManager);

    var prescriptionDetailList = query.from(pd)
        .leftJoin(pd.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionDetailDto> resultList = prescriptionDetailList.stream()
        .map(prescriptionDetail -> preparePrescriptionDetailDto(prescriptionDetail, PrescriptionDetailDto.builder()))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
