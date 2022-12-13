package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.PrescriptionFileUpload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface PrescriptionFileUploadRepository extends JpaRepository<PrescriptionFileUpload, String>, QuerydslPredicateExecutor<PrescriptionFileUpload> {
}
