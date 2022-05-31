package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteRepository extends JpaRepository<Favorite, String>, QuerydslPredicateExecutor<Favorite> {
}
