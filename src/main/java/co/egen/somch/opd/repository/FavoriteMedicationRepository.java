package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteMedicationRepository extends JpaRepository<FavoriteMedication, String>, QuerydslPredicateExecutor<FavoriteMedication> {
}
