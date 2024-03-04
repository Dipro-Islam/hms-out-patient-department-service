package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.TransformUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import co.egen.somch.opd.repository.PrescriptionTreatmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.PrescriptionTreatmentPredicate;
import co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTreatmentService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionTreatmentRepository prescriptionTreatmentRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionTreatment>  savePrescriptionTreatment(List<PrescriptionTreatment> prescriptionTreatmentList) {
    prescriptionTreatmentList.forEach(ptd->{
      if(Objects.isNull(ptd.getPrescription()) || Objects.isNull(ptd.getPrescription().getId())){
        throw new UserInformException("No prescription id in prescription treatment");
      }
    });
    for (PrescriptionTreatment prescriptionTreatment : prescriptionTreatmentList) {
      if(Objects.isNull(prescriptionTreatment.getTotalMedicine())){
        throw new UserInformException("Total medicine quantity can not be null");
      }
      prescriptionTreatment.setGivenTotalMedicine(0.0);
      prescriptionTreatment.setReplaceMedicineId(null);
      prescriptionTreatment.setReplaceMedicineName(null);
      prescriptionTreatment.setGivenTotalMedicineForReplace(0.0);
    }
    return prescriptionTreatmentRepository.saveAll(prescriptionTreatmentList);
  }

  public Page<PrescriptionTreatmentDto> search(PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {
    //todo use this in search
    //currentEmployeeProvider.getCurrentEmployee().getId();
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<PrescriptionTreatment> query = new JPAQuery<>(entityManager);
    Pageable pageable = PageRequest.of(prescriptionTreatmentSearchDto.getPage(), prescriptionTreatmentSearchDto.getSize());

    var prescriptionTreatmentList = query.from(qPrescriptionTreatment)
      .where(PrescriptionTreatmentPredicate.getPredicate(prescriptionTreatmentSearchDto))
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qPrescriptionTreatment.createdDate.desc())
      .fetch();
    List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList =
      toPrescriptionTreatmentDtoList(prescriptionTreatmentList);
    return new PageImpl<>(prescriptionTreatmentDtoList, pageable, query.fetchCount());
  }

  public List<PrescriptionTreatmentDto> prescriptionTreatmentDtoListByPrescriptionId(String prescriptionId) {
    List<PrescriptionTreatment> prescriptionTreatmentList = getPrescriptionTreatmentList(prescriptionId);
    if (!CollectionUtils.isEmpty(prescriptionTreatmentList)) {
      return toPrescriptionTreatmentDtoList(prescriptionTreatmentList);
    }
    return Collections.EMPTY_LIST;
  }

  public List<PrescriptionTreatment> getPrescriptionTreatmentList(String prescriptionId) {
    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<PrescriptionTreatment> complaintQuery = new JPAQuery<>(entityManager);
    return complaintQuery.from(qPrescriptionTreatment)
      .where(qPrescriptionTreatment.enabled.eq(true)
        .and(qPrescriptionTreatment.prescriptionId.eq(prescriptionId)))
      .orderBy(qPrescriptionTreatment.treatmentSerial.asc())
      .fetch();
  }

}
