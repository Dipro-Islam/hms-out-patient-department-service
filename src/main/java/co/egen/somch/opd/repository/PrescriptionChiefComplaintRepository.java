package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionChiefComplaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionChiefComplaintRepository extends JpaRepository<PrescriptionChiefComplaint, String>, QuerydslPredicateExecutor<PrescriptionChiefComplaint> {
}
