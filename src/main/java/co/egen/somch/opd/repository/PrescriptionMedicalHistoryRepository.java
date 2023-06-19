package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionMedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionMedicalHistoryRepository extends JpaRepository<PrescriptionMedicalHistory, String>, QuerydslPredicateExecutor<PrescriptionMedicalHistory> {
}
