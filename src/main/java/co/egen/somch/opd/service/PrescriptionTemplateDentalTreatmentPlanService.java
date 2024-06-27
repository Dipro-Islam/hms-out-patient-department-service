package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalTreatmentPlanDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalTreatmentPlanDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionDentalTreatmentPlanSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionDentalTreatmentPlanRepository;
import co.egen.somch.opd.repository.PrescriptionTemplateDentalTreatmentPlanRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalTreatmentPlanTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDentalTreatmentPlanTransform.mapPrescriptionTemplateDentalTreatmentPlan;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDentalTreatmentPlanTransform.mapPrescriptionTemplateDentalTreatmentPlanDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDentalTreatmentPlanService {

  private final PrescriptionTemplateDentalTreatmentPlanRepository prescriptionTemplateDentalTreatmentPlanRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionTemplateDentalTreatmentPlan> savePrescriptionTemplateDentalTreatmentPlan(List<PrescriptionTemplateDentalTreatmentPlan> prescriptionTemplateDentalTreatmentPlanList) {
    prescriptionTemplateDentalTreatmentPlanList.forEach(e -> {
      if (Objects.isNull(e.getPrescriptionTemplate()) || Objects.isNull(e.getPrescriptionTemplate().getId())) {
        throw new UserInformException("Prescription Template id is not present in Prescription Dental Treatment Plan");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionTemplateDentalTreatmentPlanList)) {
      return prescriptionTemplateDentalTreatmentPlanRepository.saveAll(prescriptionTemplateDentalTreatmentPlanList);
    } else {
      throw new UserInformException("Prescription Template Chief Complaint List is empty");
    }
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplateDentalTreatmentPlan(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDentalTreatmentPlanDto> prescriptionTemplateDentalTreatmentPlanDtoList) {
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(prescriptionTemplateDentalTreatmentPlanDtoList)) {
      List<PrescriptionTemplateDentalTreatmentPlan> prescriptionTemplateDentalTreatmentPlanList = prescriptionTemplateDentalTreatmentPlanDtoList.stream()
        .map(prescriptionTemplateDentalTreatmentPlanDto -> mapPrescriptionTemplateDentalTreatmentPlan(prescriptionTemplate, prescriptionTemplateDentalTreatmentPlanDto))
        .collect(Collectors.toList());
      prescriptionTemplateDentalTreatmentPlanRepository.saveAll(prescriptionTemplateDentalTreatmentPlanList);
    }
  }

  public List<PrescriptionTemplateDentalTreatmentPlanDto> prescriptionTemplateDentalTreatmentPlanDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateDentalTreatmentPlan pdtp = QPrescriptionTemplateDentalTreatmentPlan.prescriptionTemplateDentalTreatmentPlan;
    final JPAQuery<PrescriptionTemplateDentalTreatmentPlan> query = new JPAQuery<>(entityManager);
    var prescriptionTemplateDentalTreatmentPlanList = query.from(pdtp)
      .where(pdtp.enabled.eq(true)
        .and(pdtp.prescriptionTemplateId.eq(prescriptionTemplateId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTemplateDentalTreatmentPlanList)) {
      return mapPrescriptionTemplateDentalTreatmentPlanDtoList(prescriptionTemplateDentalTreatmentPlanList);
    }
    return Collections.EMPTY_LIST;
  }



}

