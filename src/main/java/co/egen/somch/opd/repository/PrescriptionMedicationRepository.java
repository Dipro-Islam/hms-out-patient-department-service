package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionMedicationRepository extends JpaRepository<PrescriptionMedication, String>, QuerydslPredicateExecutor<PrescriptionMedication> {
}
