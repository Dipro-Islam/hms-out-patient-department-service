package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateProcedureRepository extends JpaRepository<PrescriptionTemplateProcedure, String>, QuerydslPredicateExecutor<PrescriptionTemplateProcedure> {
}
