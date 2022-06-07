package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionMedicationDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionMedicationDoseRepository extends JpaRepository<PrescriptionMedicationDose, String>, QuerydslPredicateExecutor<PrescriptionMedicationDose> {
}
