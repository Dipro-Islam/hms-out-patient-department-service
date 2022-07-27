package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChiefComplaintDto;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateChiefComplaintTransform.mapPrescriptionTemplateChiefComplaintDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateChiefComplaintService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateChiefComplaintDto> prescriptionTemplateChiefComplaintDtoListByPrescriptionId(String prescriptionTemplateId) {
    List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList = getPrescriptionTemplateChiefComplaintList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionTemplateChiefComplaintList)) {
      return mapPrescriptionTemplateChiefComplaintDtoList(prescriptionTemplateChiefComplaintList);
    }
    return Collections.EMPTY_LIST;
  }

  private List<PrescriptionTemplateChiefComplaint> getPrescriptionTemplateChiefComplaintList(String prescriptionTemplateId) {
    final QPrescriptionTemplateChiefComplaint pcom = QPrescriptionTemplateChiefComplaint.prescriptionTemplateChiefComplaint;
    final JPAQuery<PrescriptionTemplateChiefComplaint> complaintQuery = new JPAQuery<>(entityManager);
    return complaintQuery.from(pcom)
        .where(pcom.enabled.eq(true)
            .and(pcom.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
