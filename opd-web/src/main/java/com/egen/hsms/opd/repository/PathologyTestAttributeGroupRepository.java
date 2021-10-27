package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PathologyTestAttributeGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PathologyTestAttributeGroupRepository extends JpaRepository<PathologyTestAttributeGroup,Long> {
}
