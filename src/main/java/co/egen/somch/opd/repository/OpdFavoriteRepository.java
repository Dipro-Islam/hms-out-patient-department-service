package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.OpdFavorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface OpdFavoriteRepository extends JpaRepository<OpdFavorite, String>, QuerydslPredicateExecutor<OpdFavorite> {
}
