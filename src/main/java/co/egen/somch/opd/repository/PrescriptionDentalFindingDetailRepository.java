package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionDentalFindingDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionDentalFindingDetailRepository extends JpaRepository<PrescriptionDentalFindingDetail, String>, QuerydslPredicateExecutor<PrescriptionDentalFindingDetail> {
}
