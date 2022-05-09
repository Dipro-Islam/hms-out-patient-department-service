package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteSetupRepository extends JpaRepository<FavoriteSetup, String>, QuerydslPredicateExecutor<FavoriteSetup> {
}
