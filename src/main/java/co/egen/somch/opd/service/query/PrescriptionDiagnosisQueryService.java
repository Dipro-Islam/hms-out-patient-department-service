package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionDiagnosisSearchDto;
import co.egen.somch.opd.dto.AgeWiseChronicDiseaseDto;
import co.egen.somch.opd.dto.AgeWiseDiagnosisDto;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.entity.QPrescriptionDiagnosis;
import co.egen.somch.opd.service.predicate.PrescriptionChronicDiseasePredicateService;
import co.egen.somch.opd.service.predicate.PrescriptionDiagnosisPredicateService;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionDiagnosisQueryService {

  private final EntityManager entityManager;

  public List<AgeWiseDiagnosisDto> getAgeWiseChronicDiseaseDtoList(PrescriptionDiagnosisSearchDto searchDto) {
    QPrescriptionDiagnosis qPrescriptionDiagnosis = QPrescriptionDiagnosis.prescriptionDiagnosis;
    QPrescription prescription = QPrescription.prescription;
    return new JPAQueryFactory(entityManager)
      .select(Projections.bean(
        AgeWiseDiagnosisDto.class,
        qPrescriptionDiagnosis.opdLookupDetailName,
        prescription.createdDate.year().subtract(prescription.dob.year()).as("age"),
        qPrescriptionDiagnosis.count().as("totalCount")
      ))
      .from(qPrescriptionDiagnosis)
      .leftJoin(qPrescriptionDiagnosis.prescription, prescription)
      .where(PrescriptionDiagnosisPredicateService.getDiseaseProfile(searchDto))
      .groupBy(qPrescriptionDiagnosis.opdLookupDetailName, prescription.createdDate.year().subtract(prescription.dob.year()))
      .orderBy(qPrescriptionDiagnosis.opdLookupDetailName.asc())
      .fetch();
  }
}
