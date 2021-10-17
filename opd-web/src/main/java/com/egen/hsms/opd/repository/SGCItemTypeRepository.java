package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.SGCItemType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SGCItemTypeRepository extends JpaRepository<SGCItemType, Long> {

}
