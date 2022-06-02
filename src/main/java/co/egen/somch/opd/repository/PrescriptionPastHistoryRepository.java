package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionPastHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionPastHistoryRepository extends JpaRepository<PrescriptionPastHistory, String>, QuerydslPredicateExecutor<PrescriptionPastHistory> {
}
