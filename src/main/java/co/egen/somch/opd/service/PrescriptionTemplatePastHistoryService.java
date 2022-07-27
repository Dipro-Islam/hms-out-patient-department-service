package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplatePastHistory;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistoryDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplatePastHistoryService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplatePastHistoryDto> prescriptionTemplatePastHistoryDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplatePastHistory> prescriptionPastHistoryList = getPrescriptionTemplatePastHistoryList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionPastHistoryList)) {
      return mapPrescriptionTemplatePastHistoryDtoList(prescriptionPastHistoryList);
    }
    return Collections.EMPTY_LIST;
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
