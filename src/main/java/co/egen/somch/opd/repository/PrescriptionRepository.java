package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionRepository extends JpaRepository<Prescription, String>, QuerydslPredicateExecutor<Prescription> {
}
