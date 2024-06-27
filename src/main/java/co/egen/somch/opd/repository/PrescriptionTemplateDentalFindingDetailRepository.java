package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionTemplateDentalFindingDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionTemplateDentalFindingDetailRepository extends JpaRepository<PrescriptionTemplateDentalFindingDetail, String>, QuerydslPredicateExecutor<PrescriptionTemplateDentalFindingDetail> {
}
