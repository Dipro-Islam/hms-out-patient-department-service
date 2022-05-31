package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.TemplateSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface TemplateSetupRepository extends JpaRepository<TemplateSetup, String>, QuerydslPredicateExecutor<TemplateSetup> {
}
