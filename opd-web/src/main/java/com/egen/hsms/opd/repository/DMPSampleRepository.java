package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.DMPSample;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DMPSampleRepository extends JpaRepository<DMPSample, Long> {
}
