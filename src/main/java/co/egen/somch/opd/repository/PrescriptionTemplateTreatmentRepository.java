package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateTreatment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateTreatmentRepository extends JpaRepository<PrescriptionTemplateTreatment, String>,
  QuerydslPredicateExecutor<PrescriptionTemplateTreatment> {
}
