package com.egen.hsms.opd.repository;


import com.egen.hsms.opd.dto.WardRoomDepartmentDTO;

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

    @Query(value = "select ward.ward_uid wardUid, ward.ward_name wardName, ward.ccu_ind ccuInd, ward.icu_ind icuInd, ward.nicu_ind nicuInd,\n" +
            " ward.hdu_ind hduInd, ward.emr_ind emrInd, ward.vip_ind vipInd, ward.gender_text gender, room.room_name roomName, room.room_capacity roomCapacity, serviceunit.su_name departmentName \n" +
            " from emrip_s_ward ward \n" +
            " inner join ssa_room room on ward.room_pk_no = room.room_pk_no\n" +
            " inner join ssa_serviceunit serviceunit on ward.service_unit_pk_no = serviceunit.su_pk_no", nativeQuery = true)
    List<WardRoomDepartmentDTO> getWardRoomAndDepartmentDataForShow();

}
