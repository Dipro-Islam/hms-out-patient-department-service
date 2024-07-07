package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.PrescriptionChronicDiseaseSearchDto;
import co.egen.somch.opd.dto.AgeWiseChronicDiseaseDto;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionChronicDisease;
import co.egen.somch.opd.service.predicate.PrescriptionChronicDiseasePredicateService;
import com.querydsl.core.types.Projections;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrescriptionChronicDiseaseQueryService {

  private final EntityManager entityManager;

  public List<AgeWiseChronicDiseaseDto> getAgeWiseChronicDiseaseDtoList(PrescriptionChronicDiseaseSearchDto searchDto) {
    QPrescriptionChronicDisease chronicDisease = QPrescriptionChronicDisease.prescriptionChronicDisease;
    QPrescription prescription = QPrescription.prescription;

    return new JPAQueryFactory(entityManager)
      .select(Projections.bean(
        AgeWiseChronicDiseaseDto.class,
        chronicDisease.opdLookupDetailName,
        prescription.createdDate.year().subtract(prescription.dob.year()).as("age"),
        chronicDisease.count().as("totalCount")
      ))
      .from(chronicDisease)
      .leftJoin(chronicDisease.prescription, prescription)
      .where(PrescriptionChronicDiseasePredicateService.getDiseaseProfile(searchDto))
      .groupBy(chronicDisease.opdLookupDetailName, prescription.createdDate.year().subtract(prescription.dob.year()))
      .orderBy(chronicDisease.opdLookupDetailName.asc())
      .fetch();
  }


}
