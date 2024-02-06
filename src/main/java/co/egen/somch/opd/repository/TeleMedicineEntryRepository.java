package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.TeleMedicineEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TeleMedicineEntryRepository extends JpaRepository<TeleMedicineEntry, String>,
  QuerydslPredicateExecutor<TeleMedicineEntry> {
}
