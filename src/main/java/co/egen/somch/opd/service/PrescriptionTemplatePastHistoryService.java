package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChiefComplaintDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplatePastHistory;
import co.egen.somch.opd.repository.PrescriptionTemplatePastHistoryRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateChiefComplaintTransform.mapPrescriptionTemplateChiefComplaint;
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplatePastHistoryService {
  private final PrescriptionTemplatePastHistoryRepository prescriptionTemplatePastHistoryRepository;
  private final EntityManager entityManager;

  public void savePrescriptionTemplatePastHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoList){
    if (!CollectionUtils.isEmpty(prescriptionTemplatePastHistoryDtoList)) {
      prescriptionTemplatePastHistoryRepository.saveAll(mapPrescriptionTemplatePastHistoryList(prescriptionTemplate, prescriptionTemplatePastHistoryDtoList));
    }
  }

  public List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplatePastHistory> prescriptionPastHistoryList = getPrescriptionTemplatePastHistoryList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionTemplatePastHistoryDtoList(prescriptionPastHistoryList);
    }
    return Collections.EMPTY_LIST;
  }

  public void updatePrescriptionTemplatePastHistory(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplatePastHistoryDto> requestedPrescriptionTemplatePastHistoryDtoList){
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplatePastHistoryDtoList)) {
      List<PrescriptionTemplatePastHistoryDto> fetchedPrescriptionTemplatePastHistoryDtoList = prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(prescriptionTemplate.getId());
      List<PrescriptionTemplatePastHistoryDto> deletedPrescriptionTemplatePastHistoryDtoList = fetchedPrescriptionTemplatePastHistoryDtoList.stream()
              .filter(request -> !requestedPrescriptionTemplatePastHistoryDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionTemplatePastHistory> deletedPrescriptionTemplatePastHistoryList = deletedPrescriptionTemplatePastHistoryDtoList.stream().map(
              prescriptionTemplatePastHistoryDto -> {
                PrescriptionTemplatePastHistory prescriptionTemplatePastHistory = mapPrescriptionTemplatePastHistory(prescriptionTemplate, prescriptionTemplatePastHistoryDto);
                prescriptionTemplatePastHistory.setEnabled(false);
                return prescriptionTemplatePastHistory;
              }).collect(Collectors.toList());

      List<PrescriptionTemplatePastHistory> requestedPrescriptionTemplatePastHistoryList = requestedPrescriptionTemplatePastHistoryDtoList.stream()
              .map(prescriptionTemplatePastHistoryDto -> mapPrescriptionTemplatePastHistory(prescriptionTemplate, prescriptionTemplatePastHistoryDto))
              .collect(Collectors.toList());
      List<PrescriptionTemplatePastHistory> prescriptionTemplatePastHistoryList = Stream.concat(
              deletedPrescriptionTemplatePastHistoryList.stream(),
              requestedPrescriptionTemplatePastHistoryList.stream()).collect(Collectors.toList());

      prescriptionTemplatePastHistoryRepository.saveAll(prescriptionTemplatePastHistoryList);
    }
  }

  private List<PrescriptionTemplatePastHistory> getPrescriptionTemplatePastHistoryList(String prescriptionTemplateId) {
    final QPrescriptionTemplatePastHistory phis = QPrescriptionTemplatePastHistory.prescriptionTemplatePastHistory;
    final JPAQuery<PrescriptionTemplatePastHistory> pastHistoryQuery = new JPAQuery<>(entityManager);
    return pastHistoryQuery.from(phis)
        .where(phis.enabled.eq(true)
            .and(phis.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
