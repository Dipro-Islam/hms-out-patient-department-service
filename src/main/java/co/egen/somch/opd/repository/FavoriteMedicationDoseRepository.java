package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteMedicationDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.List;

public interface FavoriteMedicationDoseRepository extends JpaRepository<FavoriteMedicationDose, String>, QuerydslPredicateExecutor<FavoriteMedicationDose> {
  List<FavoriteMedicationDose> getFavoriteMedicationDoseByReferenceId(String referenceId);

  FavoriteMedicationDose getFavoriteMedicationDoseByFavoriteMedicationId(String favoriteMedicationId);

  FavoriteMedicationDose getFavoriteMedicationDoseByFavoriteDoseId(String favoriteDoseId);
}
