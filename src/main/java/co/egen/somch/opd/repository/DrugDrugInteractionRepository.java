package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.DrugDrugInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface DrugDrugInteractionRepository extends JpaRepository<DrugDrugInteraction, String>, QuerydslPredicateExecutor<DrugDrugInteraction> {
}
