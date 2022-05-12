package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PhysicalFinding;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PhysicalFindingRepository extends JpaRepository<PhysicalFinding, String>, QuerydslPredicateExecutor<PhysicalFinding> {
}
