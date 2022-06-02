package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionDoseRepository extends JpaRepository<PrescriptionDose, String>, QuerydslPredicateExecutor<PrescriptionDose> {
}
