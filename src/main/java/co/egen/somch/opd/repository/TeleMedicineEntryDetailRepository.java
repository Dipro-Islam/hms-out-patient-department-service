package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.TeleMedicineEntryDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TeleMedicineEntryDetailRepository extends JpaRepository<TeleMedicineEntryDetail, String>,
  QuerydslPredicateExecutor<TeleMedicineEntryDetail> {
}
