package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionMedicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionMedicineRepository extends JpaRepository<PrescriptionMedicine, String>, QuerydslPredicateExecutor<PrescriptionMedicine> {
}
