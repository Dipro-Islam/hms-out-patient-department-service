package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateChiefComplaintRepository extends JpaRepository<PrescriptionTemplateChiefComplaint, String>, QuerydslPredicateExecutor<PrescriptionTemplateChiefComplaint> {
}
