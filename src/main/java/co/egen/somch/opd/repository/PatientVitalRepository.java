package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionPatientVital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PatientVitalRepository extends JpaRepository<PrescriptionPatientVital, String>, QuerydslPredicateExecutor<PrescriptionPatientVital> {
}
