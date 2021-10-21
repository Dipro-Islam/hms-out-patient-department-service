package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.Hospital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Long> {


    //Hospital findByHospitalNameI

    Hospital findByHospitalNameIgnoreCase(String hospitalName);
}
