package com.egen.hsms.common.repository;

import com.egen.hsms.common.entity.LookupList;
import com.egen.hsms.common.entity.QLookupList;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LookupListRepository extends JpaRepository<LookupList, Long>,
        QuerydslPredicateExecutor<LookupList>, QuerydslBinderCustomizer<QLookupList> {

    @Override
    default void customize(QuerydslBindings bindings, QLookupList root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    @Query(value = "select ls.* from ssa_lookuplist ls\n" +
            "join ssa_lookup l on l.lookup_pk_no=ls.lookup_pk_no\n" +
            "where l.lookup_uid=:uid", nativeQuery = true)
    List<LookupList> getListByUid(@Param("uid") String uid);

    List<LookupList> findAllByStatus(Integer status);

    List<LookupList> findAllByLookupListParentId(Long parentId);

    List<LookupList> findAllByLookupListParentIdAndStatus(Long parentId, Integer status);


}
