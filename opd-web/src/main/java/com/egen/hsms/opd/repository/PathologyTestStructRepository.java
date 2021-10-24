package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.PathologyTestStruct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PathologyTestStructRepository extends JpaRepository<PathologyTestStruct, Long> {
    List<PathologyTestStruct> findByPathologyItem(PathologyItem pathologyItem);
}
