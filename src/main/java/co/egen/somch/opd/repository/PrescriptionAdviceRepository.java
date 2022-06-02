package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionAdvice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionAdviceRepository extends JpaRepository<PrescriptionAdvice, String>, QuerydslPredicateExecutor<PrescriptionAdvice> {
}
