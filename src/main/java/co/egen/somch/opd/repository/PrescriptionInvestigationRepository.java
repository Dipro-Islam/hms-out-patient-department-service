package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionInvestigation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionInvestigationRepository extends JpaRepository<PrescriptionInvestigation, String>, QuerydslPredicateExecutor<PrescriptionInvestigation> {
}
