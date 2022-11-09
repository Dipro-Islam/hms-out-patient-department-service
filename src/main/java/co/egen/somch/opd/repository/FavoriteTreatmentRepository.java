package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.FavoriteTreatment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface FavoriteTreatmentRepository extends JpaRepository<FavoriteTreatment, String>, QuerydslPredicateExecutor<FavoriteTreatment> {


}
