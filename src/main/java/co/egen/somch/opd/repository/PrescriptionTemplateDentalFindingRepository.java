package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDentalFinding;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFinding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateDentalFindingRepository extends JpaRepository<PrescriptionTemplateDentalFinding, String>, QuerydslPredicateExecutor<PrescriptionTemplateDentalFinding> {
}
