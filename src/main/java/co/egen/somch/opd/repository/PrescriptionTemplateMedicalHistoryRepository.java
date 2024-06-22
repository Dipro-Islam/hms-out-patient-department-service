package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateMedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateMedicalHistoryRepository extends JpaRepository<PrescriptionTemplateMedicalHistory, String>, QuerydslPredicateExecutor<PrescriptionTemplateMedicalHistory> {
}
