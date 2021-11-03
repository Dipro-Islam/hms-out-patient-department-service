package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.PackTypeEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackTypeEntryRepository extends JpaRepository<PackTypeEntry, Long> {

}
