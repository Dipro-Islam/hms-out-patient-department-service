package co.egen.somch.opd.service.query;

import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.repository.PrescriptionRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.List;

import static co.egen.somch.opd.service.predicate.PrescriptionPredicateService.getPrescriptionPredicate;

@Service
@RequiredArgsConstructor
public class PrescriptionQueryService {

  private final EntityManager entityManager;

  public List<Prescription> getPrescriptionList(PrescriptionSearchDto searchDto) {

    Predicate predicate = getPrescriptionPredicate(searchDto);
    final QPrescription qPrescription = QPrescription.prescription;

    return new JPAQuery<Prescription>(entityManager).from(qPrescription)
        .where(predicate)
        .orderBy(qPrescription.prescriptionDate.asc())
        .fetch();
  }

}
