package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteMedication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.List;

public interface FavoriteMedicationRepository extends JpaRepository<FavoriteMedication, String>, QuerydslPredicateExecutor<FavoriteMedication> {
  List<FavoriteMedication> getFavoriteMedicationByReferenceId(String referenceId);
}
