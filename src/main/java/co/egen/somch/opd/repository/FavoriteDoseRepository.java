package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

import java.util.List;

public interface FavoriteDoseRepository extends JpaRepository<FavoriteDose, String>, QuerydslPredicateExecutor<FavoriteDose> {
  List<FavoriteDose> getFavoriteDoseByReferenceId(String referenceId);
}
