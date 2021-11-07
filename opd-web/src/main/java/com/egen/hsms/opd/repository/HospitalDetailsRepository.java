package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.HospitalDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalDetailsRepository extends JpaRepository<HospitalDetails, Long> {

    HospitalDetails findHospitalDetailsByHospitalId(Long id);
}
