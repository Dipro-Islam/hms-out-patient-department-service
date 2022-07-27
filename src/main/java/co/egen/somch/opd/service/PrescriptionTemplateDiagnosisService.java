package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionTemplateDiagnosis;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateDiagnosisTransform.mapPrescriptionTemplateDiagnosisDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDiagnosisService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList = getPrescriptionTemplateDiagnosisList(prescriptionTemplateId);
    if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisList)) {
      return mapPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisList);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionTemplateDiagnosis> getPrescriptionTemplateDiagnosisList(String prescriptionTemplateId) {
    final QPrescriptionTemplateDiagnosis pdia = QPrescriptionTemplateDiagnosis.prescriptionTemplateDiagnosis;
    final JPAQuery<PrescriptionTemplateDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    return diagnosisQuery.from(pdia)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
