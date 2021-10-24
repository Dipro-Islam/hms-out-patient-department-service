package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PathologyTestReferenceValue;
import com.egen.hsms.opd.entity.PathologyTestStruct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PathologyTestReferenceValueRepository extends JpaRepository<PathologyTestReferenceValue, Long> {
    List<PathologyTestReferenceValue>  findByPathologyTestStruct(PathologyTestStruct pathologyTestStruct);
}
