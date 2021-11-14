package com.egen.hsms.opd.repository;


import com.egen.hsms.opd.entity.DiagnosticTestTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiagnosticTestTemplateRepository extends JpaRepository<DiagnosticTestTemplate, Long> {
}
