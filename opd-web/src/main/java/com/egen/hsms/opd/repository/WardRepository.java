package com.egen.hsms.opd.repository;

import com.egen.hsms.common.entity.Lookup;
import com.egen.hsms.common.entity.QLookup;
import com.egen.hsms.opd.entity.QWard;
import com.egen.hsms.opd.entity.Ward;
import com.querydsl.core.types.dsl.StringPath;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.querydsl.binding.QuerydslBinderCustomizer;
import org.springframework.data.querydsl.binding.QuerydslBindings;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WardRepository extends JpaRepository<Ward, Long>,
        QuerydslPredicateExecutor<Ward>, QuerydslBinderCustomizer<QWard> {

    @Override
    default void customize(QuerydslBindings bindings, QWard root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }


    // this Query method not working as expected, test by @Tuhin
    @Query(value = "select ew.ward_name from emrip_s_ward ew where ew.ward_name LIKE '%:name%'", nativeQuery = true)
    List<Ward> searchWardByName(@Param("name") String name);

    List<Ward> findWardNameByWardNameIgnoreCaseContaining(String ward_name);

}
