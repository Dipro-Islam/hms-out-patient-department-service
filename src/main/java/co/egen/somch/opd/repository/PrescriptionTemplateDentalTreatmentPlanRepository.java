package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateDentalTreatmentPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateDentalTreatmentPlanRepository extends JpaRepository<PrescriptionTemplateDentalTreatmentPlan, String>, QuerydslPredicateExecutor<PrescriptionTemplateDentalTreatmentPlan> {
}
