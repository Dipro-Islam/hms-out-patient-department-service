package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDentalTreatmentPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionDentalTreatmentPlanRepository extends JpaRepository<PrescriptionDentalTreatmentPlan, String>, QuerydslPredicateExecutor<PrescriptionDentalTreatmentPlan> {
}
