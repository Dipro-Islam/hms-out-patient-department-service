package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionProcedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionProcedureRepository extends JpaRepository<PrescriptionProcedure, String>, QuerydslPredicateExecutor<PrescriptionProcedure> {
}
