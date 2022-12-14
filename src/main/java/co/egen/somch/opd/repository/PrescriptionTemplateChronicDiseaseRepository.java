package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.PrescriptionTemplateChronicDisease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateChronicDiseaseRepository extends JpaRepository<PrescriptionTemplateChronicDisease, String>, QuerydslPredicateExecutor<PrescriptionTemplateChronicDisease> {
}
