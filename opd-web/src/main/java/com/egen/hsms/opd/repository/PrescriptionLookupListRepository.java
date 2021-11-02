package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.entity.PrescriptionLookup;
import com.egen.hsms.opd.entity.PrescriptionLookupList;
import com.egen.hsms.opd.entity.QPrescriptionLookupList;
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
public interface PrescriptionLookupListRepository extends JpaRepository<PrescriptionLookupList, Long>,
        QuerydslPredicateExecutor<PrescriptionLookupList>, QuerydslBinderCustomizer<QPrescriptionLookupList> {

    @Override
    default void customize(QuerydslBindings bindings, QPrescriptionLookupList root) {
        bindings.bind(String.class).first((StringPath path, String value) -> path.containsIgnoreCase(value));
    }

    @Query(value = "select ls.* from prs_s_lookuplist ls\n" +
            "join prs_s_lookup l on l.pres_lookup_pk_no=ls.pres_lookup_pk_no\n" +
            "where l.lookup_uid=:uid", nativeQuery = true)
    List<PrescriptionLookupList> getListByUid(@Param("uid") String uid);

    List<PrescriptionLookupList> findAllByStatus(Integer status);

    List<PrescriptionLookupList> findAllByLookupListParentId(Long parentId);

    List<PrescriptionLookupList> findAllByLookupListParentIdAndStatus(Long parentId, Integer status);

   List<PrescriptionLookupList> findByPrescriptionLookup(PrescriptionLookup prescriptionLookup);
}
