package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.LookupMap;
import com.egen.hsms.common.entity.Room;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface LookupMapRepository extends JpaRepository<LookupMap, Long> {

    Page<LookupMap> findAllByStatus(Integer status, Pageable pageable);
    
    @Query("select distinct rom from LookupMap map join Room rom on map.mappingPk2=rom.id where map.mappingPk1=:id")
    List<Room> findAllByUser(@Param("id") Long id);

}
