package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.GrantedUserServiceUnitView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GrantedUserServiceUnitViewRepository
        extends JpaRepository<GrantedUserServiceUnitView, Long> {
}
