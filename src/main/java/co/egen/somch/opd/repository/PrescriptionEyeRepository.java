package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionEye;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionEyeRepository extends JpaRepository<PrescriptionEye, String>, QuerydslPredicateExecutor<PrescriptionEye> {
}
