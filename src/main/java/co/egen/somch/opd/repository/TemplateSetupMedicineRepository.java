package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.TemplateSetupMedicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface TemplateSetupMedicineRepository extends JpaRepository<TemplateSetupMedicine, String>, QuerydslPredicateExecutor<TemplateSetupMedicine> {
}
