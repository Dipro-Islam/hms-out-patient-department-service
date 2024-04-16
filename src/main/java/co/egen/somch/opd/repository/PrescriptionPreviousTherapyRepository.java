package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionPreviousTherapy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionPreviousTherapyRepository extends JpaRepository<PrescriptionPreviousTherapy, String>,
  QuerydslPredicateExecutor<PrescriptionPreviousTherapy> {

}
