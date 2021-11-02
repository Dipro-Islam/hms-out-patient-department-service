package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PrescriptionLookup;
import com.egen.hsms.opd.entity.QPrescriptionLookup;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionLookupRepository extends JpaRepository<PrescriptionLookup, Long>,
        QuerydslPredicateExecutor<PrescriptionLookup>, QuerydslBinderCustomizer<QPrescriptionLookup> {

    @Override
    default void customize(QuerydslBindings bindings, QPrescriptionLookup root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    PrescriptionLookup findByLookupUid(String lookupUid);
}
