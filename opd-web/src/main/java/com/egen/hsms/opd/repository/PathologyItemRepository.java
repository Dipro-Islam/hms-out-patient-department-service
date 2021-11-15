package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.dto.RadiologyItemResponseDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.SGCItemType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PathologyItemRepository extends JpaRepository<PathologyItem, Long> {
    Page<PathologyItem> findBySgcItemType(SGCItemType sgcItemType, Pageable pageable);

    @Query(
            value = " select ss.item_pk_no as id, si.itemtype_uid as itemUid, ss.item_name as itemName,\n" +
                    "ss.sales_price as salesPrice, ss.normal_delivery_hour\n" +
                    "as normalDeliveryHour, ss.urgent_delivery_hour as urgentDeliveryHour,\n" +
                    "ss.status as status , ss.su_pk_no as serviceUnitPkNo, \n" +
                    "ss.test_short_name as testShortName, ssu.su_name as departmentName, \n" +
                    "ss.stat_delivery_hour as statDeliveryHour \n" +
                    "from sgc_serviceitem as ss \n" +
                    "INNER JOIN ssa_serviceunit AS ssu\n" +
                    "ON ssu.su_pk_no = ss.su_pk_no\n" +
                    "inner join sgc_itemtype as si on ss.itemtype_pk_no = si.itemtype_pk_no\n" +
                    "where si.itemtype_uid = :itemTypeUid ", nativeQuery = true
    )
    Page<RadiologyItemResponseDto> findRadiologyItem(Pageable pageable, @Param("itemTypeUid") String itemTypeUid);

    @Query(
            value = " select ss.item_pk_no as id, si.itemtype_uid as itemUid, ss.item_name as itemName, " +
                    " ss.sales_price as salesPrice, ss.normal_delivery_hour\n" +
                    " as normalDeliveryHour, ss.urgent_delivery_hour as urgentDeliveryHour,\n" +
                    " ss.status as status , ss.su_pk_no as serviceUnitPkNo, \n" +
                    " ss.test_short_name as testShortName, ss.su_name as departmentName, ss.stat_delivery_hour\n" +
                    " as statDeliveryHour  from sgc_serviceitem as ss \n" +
                    " inner join sgc_itemtype as si on ss.itemtype_pk_no = si.itemtype_pk_no\n" +
                    " where si.itemtype_uid = 'RAD' ", nativeQuery = true
    )
    List<RadiologyItemResponseDto> findRadiologyItemList();

}
