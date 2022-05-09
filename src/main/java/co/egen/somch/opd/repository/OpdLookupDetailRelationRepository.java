package co.egen.somch.opd.repository;

import co.egen.somch.opd.entity.OpdLookupDetailRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;

public interface OpdLookupDetailRelationRepository extends JpaRepository<OpdLookupDetailRelation, String>, QuerydslPredicateExecutor<OpdLookupDetailRelation> {
}
