package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionAllergy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionAllergyRepository extends JpaRepository<PrescriptionAllergy, String>, QuerydslPredicateExecutor<PrescriptionAllergy> {
}
