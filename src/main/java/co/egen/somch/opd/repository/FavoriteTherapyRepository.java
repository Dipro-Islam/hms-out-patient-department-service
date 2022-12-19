package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteTherapy;
import co.egen.somch.opd.entity.PrescriptionTemplateTherapy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteTherapyRepository extends JpaRepository<FavoriteTherapy, String>,
  QuerydslPredicateExecutor<FavoriteTherapyRepository> {
}
