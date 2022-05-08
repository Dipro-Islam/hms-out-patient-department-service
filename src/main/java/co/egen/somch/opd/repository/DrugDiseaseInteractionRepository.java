package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.DrugDiseaseInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface DrugDiseaseInteractionRepository extends JpaRepository<DrugDiseaseInteraction, String>, QuerydslPredicateExecutor<DrugDiseaseInteraction> {
}
