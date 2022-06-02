package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionVital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionVitalRepository extends JpaRepository<PrescriptionVital, String>, QuerydslPredicateExecutor<PrescriptionVital> {
}
