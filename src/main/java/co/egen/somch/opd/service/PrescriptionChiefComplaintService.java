package co.egen.somch.opd.service;

import co.egen.somch.opd.controller.request_dto.PrescriptionChiefComplaintSearchDto;
import co.egen.somch.opd.dto.PrescriptionChiefComplaintDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionChiefComplaint;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChiefComplaint;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.predicate.PrescriptionAdvicePredicateService.getPrescriptionAdvicePredicate;
import static co.egen.somch.opd.service.predicate.PrescriptionChiefComplaintPredicateService.getPrescriptionChiefComplaintPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionChiefComplaintDto;
import static co.egen.somch.opd.service.transform.PrescriptionTransform.mapPrescriptionDto;

@Service
@AllArgsConstructor
public class PrescriptionChiefComplaintService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public Page<PrescriptionChiefComplaintDto> searchPrescriptionChiefComplaintList(PrescriptionChiefComplaintSearchDto searchDto) {
    Prescription prescription = entityValidationService.validatePrescription(searchDto.getPrescriptionId());
    PrescriptionDto prescriptionDto = mapPrescriptionDto(prescription);
    Predicate predicate = getPrescriptionChiefComplaintPredicate(searchDto);

    final QPrescriptionChiefComplaint pad = QPrescriptionChiefComplaint.prescriptionChiefComplaint;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionChiefComplaint> query = new JPAQuery<>(entityManager);
    var prescriptionChiefComplaintList = query.from(pad)
        .leftJoin(pad.prescription, p)
        .where(predicate)
        .fetch();

    List<PrescriptionChiefComplaintDto> resultList = prescriptionChiefComplaintList.stream()
        .map(prescriptionChiefComplaint -> mapPrescriptionChiefComplaintDto(prescription, prescriptionDto, prescriptionChiefComplaint))
        .collect(Collectors.toList());

    return new PageImpl<>(resultList);
  }
}
