package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.AdviceGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface AdviceGroupRepository  extends JpaRepository<AdviceGroup, Long>,
        QuerydslPredicateExecutor<AdviceGroup> {


}
