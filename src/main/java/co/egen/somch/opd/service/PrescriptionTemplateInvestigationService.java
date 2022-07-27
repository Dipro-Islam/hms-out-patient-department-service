package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.opd.entity.PrescriptionTemplateInvestigation;
import co.egen.somch.opd.entity.QPrescriptionTemplateInvestigation;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateInvestigationTransform.mapPrescriptionTemplateInvestigationDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateInvestigationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateInvestigationDto> prescriptionTemplateInvestigationDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateInvestigation> prescriptionInvestigationList = getPrescriptionTemplateInvestigationList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
      return mapPrescriptionTemplateInvestigationDtoList(prescriptionInvestigationList);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionTemplateInvestigation> getPrescriptionTemplateInvestigationList(String prescriptionTemplateId) {
    final QPrescriptionTemplateInvestigation pinv = QPrescriptionTemplateInvestigation.prescriptionTemplateInvestigation;
    final JPAQuery<PrescriptionTemplateInvestigation> investigationQuery = new JPAQuery<>(entityManager);
    return investigationQuery.from(pinv)
        .where(pinv.enabled.eq(true)
            .and(pinv.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
