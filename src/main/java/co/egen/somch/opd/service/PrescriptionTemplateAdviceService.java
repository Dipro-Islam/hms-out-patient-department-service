package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAdviceDto;
import co.egen.somch.opd.entity.PrescriptionTemplateAdvice;
import co.egen.somch.opd.entity.QPrescriptionTemplateAdvice;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateAdviceTransform.mapPrescriptionTemplateAdviceDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateAdviceService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateAdviceDto> prescriptionTemplateAdviceDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList = getPrescriptionTemplateAdviceList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionTemplateAdviceList)) {
      return mapPrescriptionTemplateAdviceDtoList(prescriptionTemplateAdviceList);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionTemplateAdvice> getPrescriptionTemplateAdviceList(String prescriptionTemplateId) {
    final QPrescriptionTemplateAdvice pad = QPrescriptionTemplateAdvice.prescriptionTemplateAdvice;
    final JPAQuery<PrescriptionTemplateAdvice> adviceQuery = new JPAQuery<>(entityManager);
    return adviceQuery.from(pad)
        .where(pad.enabled.eq(true)
            .and(pad.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
