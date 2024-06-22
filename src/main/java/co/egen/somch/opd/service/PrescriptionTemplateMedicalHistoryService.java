package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicalHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateMedicalHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplateMedicalHistory;
import co.egen.somch.opd.repository.PrescriptionTemplateMedicalHistoryRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicalHistoryTransform.*;


@Service
@AllArgsConstructor
public class PrescriptionTemplateMedicalHistoryService {

  private final PrescriptionTemplateMedicalHistoryRepository prescriptionTemplateMedicalHistoryRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public void savePrescriptionTemplateMedicalHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicalHistoryDto> prescriptionTemplateMedicalHistoryDtoList) {
    if (!CollectionUtils.isEmpty(prescriptionTemplateMedicalHistoryDtoList)) {
      List<PrescriptionTemplateMedicalHistory> prescriptionTemplateMedicalHistoryList =
        mapPrescriptionTemplateMedicalHistoryList(prescriptionTemplate, prescriptionTemplateMedicalHistoryDtoList);
      var prescriptionTemplateMedicalHistoryList2 =
        prescriptionTemplateMedicalHistoryList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
      prescriptionTemplateMedicalHistoryRepository.saveAll(prescriptionTemplateMedicalHistoryList2);
    }
  }

  public List<PrescriptionTemplateMedicalHistoryDto> prescriptionTemplateMedicalHistoryDtoListByPrescriptionId(String prescriptionTemplateId) {
    List<PrescriptionTemplateMedicalHistory> prescriptionTemplateMedicalHistoryList = getPrescriptionTemplateMedicalHistoryList(prescriptionTemplateId);
    if (!CollectionUtils.isEmpty(prescriptionTemplateMedicalHistoryList)) {
      return mapPrescriptionTemplateMedicalHistoryDtoList(prescriptionTemplateMedicalHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplateMedicalHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicalHistoryDto> requestedPrescriptionTemplateMedicalHistoryDtoList) {
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateMedicalHistoryDtoList)) {
      List<PrescriptionTemplateMedicalHistory> requestedPrescriptionTemplateMedicalHistoryList = requestedPrescriptionTemplateMedicalHistoryDtoList.stream()
        .map(prescriptionTemplateMedicalHistoryDto -> mapPrescriptionTemplateMedicalHistory(prescriptionTemplate, prescriptionTemplateMedicalHistoryDto))
        .collect(Collectors.toList());
      prescriptionTemplateMedicalHistoryRepository.saveAll(requestedPrescriptionTemplateMedicalHistoryList);
    }
  }

  public List<PrescriptionTemplateMedicalHistory> getPrescriptionTemplateMedicalHistoryList(String prescriptionTemplateId) {
    final QPrescriptionTemplateMedicalHistory ptmh = QPrescriptionTemplateMedicalHistory.prescriptionTemplateMedicalHistory;
    final JPAQuery<PrescriptionTemplateMedicalHistory> medicalHistoryQuery = new JPAQuery<>(entityManager);
    return medicalHistoryQuery.from(ptmh)
      .where(ptmh.enabled.eq(true)
        .and(ptmh.prescriptionTemplateId.eq(prescriptionTemplateId)))
      .fetch();
  }
}
