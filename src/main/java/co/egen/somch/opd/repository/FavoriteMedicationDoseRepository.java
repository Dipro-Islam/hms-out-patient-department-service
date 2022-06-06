package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteMedicationDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteMedicationDoseRepository extends JpaRepository<FavoriteMedicationDose, String>, QuerydslPredicateExecutor<FavoriteMedicationDose> {
}
