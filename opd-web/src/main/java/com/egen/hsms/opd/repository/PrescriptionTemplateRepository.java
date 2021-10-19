package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PrescriptionTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionTemplateRepository extends JpaRepository<PrescriptionTemplate,Long> {
}
