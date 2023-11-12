package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalTreatmentPlanDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.controller.request_dto.PrescriptionDentalTreatmentPlanSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDentalTreatmentPlan;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionDentalTreatmentPlan;
import co.egen.somch.opd.repository.PrescriptionDentalTreatmentPlanRepository;
import co.egen.somch.opd.service.transform.PrescriptionDentalTreatmentPlanTransform;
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
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionWithDentalTreatmentPlanDto;

@Service
@AllArgsConstructor
public class PrescriptionDentalTreatmentPlanService {
  private final PrescriptionDentalTreatmentPlanRepository prescriptionDentalTreatmentPlanRepository;
  private final EntityManager entityManager;

  public List<PrescriptionDentalTreatmentPlan> savePrescriptionDentalTreatmentPlan(List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanList) {
    prescriptionDentalTreatmentPlanList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription Dental Treatment Plan");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionDentalTreatmentPlanList)) {
      return prescriptionDentalTreatmentPlanRepository.saveAll(prescriptionDentalTreatmentPlanList);
    } else {
      throw new UserInformException("Prescription Chief Complaint List is empty");
    }
  }

  public void updatePrescriptionDentalTreatmentPlan(Prescription prescription, List<PrescriptionDentalTreatmentPlanDto> prescriptionDentalTreatmentPlanDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalTreatmentPlanDtoList)) {
      List<PrescriptionDentalTreatmentPlan> prescriptionDentalTreatmentPlanList = prescriptionDentalTreatmentPlanDtoList.stream()
        .map(prescriptionDentalTreatmentPlanDto -> mapPrescriptionDentalTreatmentPlan(prescription, prescriptionDentalTreatmentPlanDto))
        .collect(Collectors.toList());
      prescriptionDentalTreatmentPlanRepository.saveAll(prescriptionDentalTreatmentPlanList);
    }
  }

  public List<PrescriptionDentalTreatmentPlanDto> prescriptionDentalTreatmentPlanDtoListByPrescriptionId(String prescriptionId) {
    final QPrescriptionDentalTreatmentPlan pdtp = QPrescriptionDentalTreatmentPlan.prescriptionDentalTreatmentPlan;
    final JPAQuery<PrescriptionDentalTreatmentPlan> query = new JPAQuery<>(entityManager);
    var prescriptionDentalTreatmentPlanList = query.from(pdtp)
      .where(pdtp.enabled.eq(true)
        .and(pdtp.prescriptionId.eq(prescriptionId)))
      .fetch();

    if (!CollectionUtils.isEmpty(prescriptionDentalTreatmentPlanList)) {
      return mapPrescriptionDentalTreatmentPlanDtoList(prescriptionDentalTreatmentPlanList);
    }
    return Collections.EMPTY_LIST;
  }

  public Page<PrescriptionDentalTreatmentPlanDto> getPrescriptionDentalTreatmentPlanDtoPageByPatientId(PrescriptionDentalTreatmentPlanSearchDto searchDto) {
    final QPrescription qPrescription = QPrescription.prescription;
    final QPrescriptionDentalTreatmentPlan qPrescriptionDentalTreatmentPlan = QPrescriptionDentalTreatmentPlan.prescriptionDentalTreatmentPlan;
    final JPAQuery<PrescriptionDentalTreatmentPlan> query = new JPAQuery<>(entityManager);

    Pageable pageable = PageRequest.of(searchDto.getPage(), searchDto.getSize(),
      Sort.by("createdDate").descending());

    var prescriptionDentalTreatmentPlanList = query.from(qPrescriptionDentalTreatmentPlan)
      .leftJoin(qPrescriptionDentalTreatmentPlan.prescription, qPrescription).fetchJoin()
      .where(qPrescription.patientId.eq(searchDto.getPatientId()))
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qPrescriptionDentalTreatmentPlan.createdDate.desc())
      .fetch();

    List<PrescriptionDentalTreatmentPlanDto> resultList = prescriptionDentalTreatmentPlanList.stream()
      .map(prescriptionDentalTreatmentPlan -> toPrescriptionDentalTreatmentPlanDto(prescriptionDentalTreatmentPlan))
      .collect(Collectors.toList());

    return new PageImpl<>(resultList, pageable, query.fetchCount());
  }
}

