package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDentalClinicalFinding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionDentalClinicalFindingRepository extends JpaRepository<PrescriptionDentalClinicalFinding, String>, QuerydslPredicateExecutor<PrescriptionDentalClinicalFinding> {
}
