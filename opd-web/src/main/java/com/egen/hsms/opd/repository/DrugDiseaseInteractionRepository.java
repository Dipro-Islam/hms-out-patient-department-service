package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.DrugDiseaseInteraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DrugDiseaseInteractionRepository extends JpaRepository<DrugDiseaseInteraction, Long> {
}
