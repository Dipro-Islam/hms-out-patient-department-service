package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PathologyItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PathologyItemRepository extends JpaRepository<PathologyItem, Long> {
}
