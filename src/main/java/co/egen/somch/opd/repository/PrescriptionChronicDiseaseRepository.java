package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionChronicDisease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionChronicDiseaseRepository extends JpaRepository<PrescriptionChronicDisease, String>, QuerydslPredicateExecutor<PrescriptionChronicDisease> {
}
