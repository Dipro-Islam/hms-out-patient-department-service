package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PatientDrugDiseasesInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PatientDrugDiseasesInteractionRepository extends JpaRepository<PatientDrugDiseasesInteraction, String>, QuerydslPredicateExecutor<PatientDrugDiseasesInteraction> {
}
