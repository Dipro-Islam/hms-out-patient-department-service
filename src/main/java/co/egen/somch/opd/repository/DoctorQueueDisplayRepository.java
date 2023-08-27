package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.DoctorQueueDisplay;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface DoctorQueueDisplayRepository extends JpaRepository<DoctorQueueDisplay, String>, QuerydslPredicateExecutor<DoctorQueueDisplay> {
}
