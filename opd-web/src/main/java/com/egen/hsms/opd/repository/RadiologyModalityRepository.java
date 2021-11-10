package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.RadiologyModality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RadiologyModalityRepository extends JpaRepository<RadiologyModality, Long> {

}
