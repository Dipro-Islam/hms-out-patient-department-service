package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplatePastHistory;
import co.egen.somch.opd.repository.PrescriptionTemplatePastHistoryRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateChiefComplaintTransform.mapPrescriptionTemplateChiefComplaintList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplatePastHistoryService {

  private final PrescriptionTemplatePastHistoryRepository prescriptionTemplatePastHistoryRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public void savePrescriptionTemplatePastHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoList) {
    if (!CollectionUtils.isEmpty(prescriptionTemplatePastHistoryDtoList)) {
      List<PrescriptionTemplatePastHistory> prescriptionTemplatePastHistoryList =
        mapPrescriptionTemplatePastHistoryList(prescriptionTemplate, prescriptionTemplatePastHistoryDtoList);
      var prescriptionTemplateChiefComplaintList2 =
        prescriptionTemplatePastHistoryList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
      prescriptionTemplatePastHistoryRepository.saveAll(prescriptionTemplateChiefComplaintList2);
    }
  }

  public List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplatePastHistory> prescriptionPastHistoryList = getPrescriptionTemplatePastHistoryList(prescriptionTemplateId);
    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionTemplatePastHistoryDtoList(prescriptionPastHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplatePastHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplatePastHistoryDto> requestedPrescriptionTemplatePastHistoryDtoList) {
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplatePastHistoryDtoList)) {
      List<PrescriptionTemplatePastHistory> requestedPrescriptionTemplatePastHistoryList = requestedPrescriptionTemplatePastHistoryDtoList.stream()
        .map(prescriptionTemplatePastHistoryDto -> mapPrescriptionTemplatePastHistory(prescriptionTemplate, prescriptionTemplatePastHistoryDto))
        .collect(Collectors.toList());
      prescriptionTemplatePastHistoryRepository.saveAll(requestedPrescriptionTemplatePastHistoryList);
    }
  }

  public List<PrescriptionTemplatePastHistory> getPrescriptionTemplatePastHistoryList(String prescriptionTemplateId) {
    final QPrescriptionTemplatePastHistory phis = QPrescriptionTemplatePastHistory.prescriptionTemplatePastHistory;
    final JPAQuery<PrescriptionTemplatePastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    return pastHistoryQuery.from(phis)
      .where(phis.enabled.eq(true)
        .and(phis.prescriptionTemplateId.eq(prescriptionTemplateId)))
      .fetch();
  }
}
