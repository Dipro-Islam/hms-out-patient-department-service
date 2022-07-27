package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.QPrescriptionTemplateProcedure;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.mapPrescriptionTemplateProcedureDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateProcedureService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList = getPrescriptionTemplateProcedureList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureList)) {
      return mapPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureList);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionTemplateProcedure> getPrescriptionTemplateProcedureList(String prescriptionTemplateId) {
    final QPrescriptionTemplateProcedure ppro = QPrescriptionTemplateProcedure.prescriptionTemplateProcedure;
    final JPAQuery<PrescriptionTemplateProcedure> procedureQuery = new JPAQuery<>(entityManager);
    return procedureQuery.from(ppro)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
