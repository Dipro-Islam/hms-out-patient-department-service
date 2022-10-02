package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.ReferredPatient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferredPatientRepository
  extends JpaRepository<ReferredPatient, String> , QuerydslPredicateExecutor<ReferredPatient> {

}
