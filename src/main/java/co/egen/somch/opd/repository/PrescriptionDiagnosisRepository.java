package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDiagnosis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionDiagnosisRepository extends JpaRepository<PrescriptionDiagnosis, String>, QuerydslPredicateExecutor<PrescriptionDiagnosis> {
}
