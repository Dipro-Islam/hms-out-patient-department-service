package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateMedicationDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateMedicationDoseRepository extends JpaRepository<PrescriptionTemplateMedicationDose, String>, QuerydslPredicateExecutor<PrescriptionTemplateMedicationDose> {
}
