package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.LookupSetupView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LookupSetupViewRepository extends JpaRepository<LookupSetupView, Long> {
}
