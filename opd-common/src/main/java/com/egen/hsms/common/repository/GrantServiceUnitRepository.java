package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.GrantServiceUnit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GrantServiceUnitRepository extends JpaRepository<GrantServiceUnit, Long> {

    List<GrantServiceUnit> findAllByStatus(Integer status);
    Page<GrantServiceUnit> findAllByStatus(Integer status, Pageable pageable);
    List<GrantServiceUnit> findAllByUserIdAndStatus(Long userId, Integer status);

}
