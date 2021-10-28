package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.AdviceSetup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface AdviceSetupRepository extends JpaRepository<AdviceSetup, Long>,
        QuerydslPredicateExecutor<AdviceSetup> {
}
