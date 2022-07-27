package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateDose;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateDoseRepository extends JpaRepository<PrescriptionTemplateDose, String>, QuerydslPredicateExecutor<PrescriptionTemplateDose> {
}
