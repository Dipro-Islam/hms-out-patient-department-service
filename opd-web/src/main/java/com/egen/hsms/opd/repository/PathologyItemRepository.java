package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.dto.RadiologyItemResponseDto;
import com.egen.hsms.opd.entity.PathologyItem;
import com.egen.hsms.opd.entity.SGCItemType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PathologyItemRepository extends JpaRepository<PathologyItem, Long> {
    Page<PathologyItem> findBySgcItemType(SGCItemType sgcItemType, Pageable pageable);

    @Query(
            value = " select si.itemtype_uid, ss.item_name, si.item_type_name, ss.sales_price, ss.normal_delivery_hour, ss.urgent_delivery_hour,\n" +
                    "ss.status from sgc_serviceitem as ss \n" +
                    "inner join sgc_itemtype as si on ss.itemtype_pk_no = si.itemtype_pk_no\n" +
                    "where si.itemtype_uid = 'RAD'", nativeQuery = true
    )
    Page<RadiologyItemResponseDto> findRadiologyItem(Pageable pageable);

}
