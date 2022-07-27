package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateMedicationRepository extends JpaRepository<PrescriptionTemplateMedication, String>, QuerydslPredicateExecutor<PrescriptionTemplateMedication> {
}
