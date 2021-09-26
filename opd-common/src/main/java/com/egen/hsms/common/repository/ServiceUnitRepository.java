package com.egen.hsms.common.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.egen.hsms.common.entity.ServiceUnit;

import java.util.List;

@Repository
public interface ServiceUnitRepository extends JpaRepository<ServiceUnit, Long> {

    List<ServiceUnit> findAllByStatus(Integer status);

    Page<ServiceUnit> findAllByStatus(Integer status, Pageable pageable);
   
}
