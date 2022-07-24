package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteInvestigation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteInvestigationRepository extends JpaRepository<FavoriteInvestigation, String>, QuerydslPredicateExecutor<FavoriteInvestigation> {
}
