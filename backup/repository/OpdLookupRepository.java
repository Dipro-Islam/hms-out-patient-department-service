package co.egen.somch.opd.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface OpdLookupRepository extends JpaRepository<OpdLookup, String>, QuerydslPredicateExecutor<OpdLookup> {
}
