package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateDiagnosisRepository extends JpaRepository<PrescriptionTemplateDiagnosis, String>, QuerydslPredicateExecutor<PrescriptionTemplateDiagnosis> {
}
