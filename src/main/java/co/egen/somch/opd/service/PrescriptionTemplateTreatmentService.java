package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateTreatmentDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescriptionTemplateTreatment;
import co.egen.somch.opd.repository.PrescriptionTemplateTreatmentRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


import static co.egen.somch.opd.service.transform.PrescriptionTemplateAllergyTransform.mapPrescriptionTemplateAllergyDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateTreatmentService {

  private final EntityManager entityManager;
  private final PrescriptionTemplateTreatmentRepository prescriptionTemplateTreatmentRepository;

  public List<PrescriptionTemplateTreatmentDto> prescriptionTemplateTreatmentDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateTreatment> prescriptionTemplateTreatmentList = getPrescriptionTemplateTreatmentList(prescriptionTemplateId);
    if (!CollectionUtils.isEmpty(prescriptionTemplateTreatmentList)) {
      return mapPrescriptionTemplateTreatmentDtoList(prescriptionTemplateTreatmentList);
    }
    return Collections.EMPTY_LIST;
  }

  @org.springframework.transaction.annotation.Transactional
  public void savePrescriptionTemplateTreatment(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTreatmentDto> prescriptionTemplateTreatmentDtoList) {
    if (!CollectionUtils.isEmpty(prescriptionTemplateTreatmentDtoList)) {
      List<PrescriptionTemplateTreatment> prescriptionTemplateTreatmentList =
        mapPrescriptionTemplateTreatmentList(prescriptionTemplate, prescriptionTemplateTreatmentDtoList);
      var prescriptionTemplateTreatmentList2 =
        prescriptionTemplateTreatmentList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
      prescriptionTemplateTreatmentRepository.saveAll(prescriptionTemplateTreatmentList2);
    }
  }

  private List<PrescriptionTemplateTreatment> getPrescriptionTemplateTreatmentList(String prescriptionTemplateId) {
    final QPrescriptionTemplateTreatment ptt = QPrescriptionTemplateTreatment.prescriptionTemplateTreatment;
    final JPAQuery<PrescriptionTemplateTreatment> complaintQuery = new JPAQuery<>(entityManager);
    return complaintQuery.from(ptt)
      .where(ptt.enabled.eq(true)
        .and(ptt.prescriptionTemplateId.eq(prescriptionTemplateId)))
      .fetch();
  }
}
