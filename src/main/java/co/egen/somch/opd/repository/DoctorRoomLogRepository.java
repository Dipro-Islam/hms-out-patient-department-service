package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.DoctorRoomLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface DoctorRoomLogRepository extends JpaRepository<DoctorRoomLog, String>, QuerydslPredicateExecutor<DoctorRoomLog> {
}
