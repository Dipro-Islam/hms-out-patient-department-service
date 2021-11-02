package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.SGCItemType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PathologyItemRepository extends JpaRepository<PathologyItem, Long> {
    Page<PathologyItem> findBySgcItemType(SGCItemType sgcItemType, Pageable pageable);
}
