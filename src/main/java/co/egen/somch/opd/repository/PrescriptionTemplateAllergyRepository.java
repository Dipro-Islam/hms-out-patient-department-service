package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateAllergy;
import co.egen.somch.opd.entity.PrescriptionTemplateChronicDisease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateAllergyRepository extends JpaRepository<PrescriptionTemplateAllergy, String>, QuerydslPredicateExecutor<PrescriptionTemplateAllergy> {
}
