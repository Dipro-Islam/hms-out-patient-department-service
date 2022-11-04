package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.common.utill.ObjectUtil;
import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.entity.PrescriptionTreatment;
import co.egen.somch.opd.entity.QPrescriptionTreatment;
import co.egen.somch.opd.repository.PrescriptionTreatmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.PrescriptionTreatmentPredicate;
import co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import javax.persistence.EntityManager;
import java.util.List;

@Service
@AllArgsConstructor
public class PrescriptionTreatmentService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionTreatmentRepository prescriptionTreatmentRepository;
  private final CurrentEmployeeProvider currentEmployeeProvider;

  public PrescriptionTreatmentDto saveList(List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {

    var prescriptionTreatmentList =
      PrescriptionTreatmentTransform.toPrescriptionTreatmentList(prescriptionTreatmentDtoList);

    //List<String> idList = ObjectUtil.getIdList(prescriptionTreatmentList);
    // get all treatment from db by precription id
    // delete un matched then  all treatment from db by precription id

    prescriptionTreatmentRepository.saveAll(prescriptionTreatmentList);
//PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList(prescriptionTreatmentList)
    return null;
  }


  public Page<PrescriptionTreatmentDto> search(PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {

    //todo use this in search
    currentEmployeeProvider.getCurrentEmployee().getId();

    final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
    final JPAQuery<PrescriptionTreatment> query = new JPAQuery<>(entityManager);
    Pageable pageable = PageRequest.of(prescriptionTreatmentSearchDto.getPage(), prescriptionTreatmentSearchDto.getSize(),
      Sort.by("createdDate").descending());

    var prescriptionTreatmentList = query.from(qPrescriptionTreatment)
      .where(PrescriptionTreatmentPredicate.getPredicate(prescriptionTreatmentSearchDto))
      .limit(pageable.getPageSize())
      .offset(pageable.getOffset())
      .orderBy(qPrescriptionTreatment.createdDate.desc())
      .fetch();

    List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList =
      PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList(prescriptionTreatmentList);

    return new PageImpl<>(prescriptionTreatmentDtoList, pageable, query.fetchCount());
  }
}
