package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.PackDose;
import com.egen.hsms.common.entity.PackTypeEntry;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PackDoseRepository extends JpaRepository<PackDose, Long> {

    Page<PackDose> findPackDoseByPackTypeEntry(PackTypeEntry packTypeEntry, Pageable pageable);

}
