package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.QLookup;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LookupRepository extends JpaRepository<Lookup, Long>,
        QuerydslPredicateExecutor<Lookup>, QuerydslBinderCustomizer<QLookup> {

    @Override
    default void customize(QuerydslBindings bindings, QLookup root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    Optional<Lookup> findByLookupName(String lookupName);

}
