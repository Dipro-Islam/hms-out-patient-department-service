package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PackTypeMapWithDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PackTypeMapWithDoseRepository extends JpaRepository<PackTypeMapWithDose, String>, QuerydslPredicateExecutor<PackTypeMapWithDose> {
}
