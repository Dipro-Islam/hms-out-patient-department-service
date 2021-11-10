package com.egen.hsms.opd.repository;

import com.egen.hsms.opd.dto.RadiologyModalityTypeResponseDto;
import com.egen.hsms.opd.entity.RadiologyModalityType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface RadiologyModalityTypeRepository extends JpaRepository<RadiologyModalityType, Long> {


    @Query(value = "select mi.modality_pk_no as modalityPk, mi.modality_map_pk_no as id, mi.item_pk_no as itemPk, mi.status as status, \n" +
            " m.modality_name as modalityName, si.item_name as itemName from dmr_s_modality_item mi \n" +
            " inner join dmr_s_modality m on m.modality_pk_no = mi.modality_pk_no \n" +
            " inner join sgc_serviceitem si on si.item_pk_no = mi.item_pk_no \n" +
            " where  mi.item_pk_no = :id ", nativeQuery = true)
    RadiologyModalityTypeResponseDto findRadiologyModalityTypeById(@Param("id") Long id);

    @Query(value = "select mi.modality_pk_no as modalityPk, mi.modality_map_pk_no as id, mi.item_pk_no as itemPk, mi.status as status,\n" +
            "m.modality_name as modalityName, si.item_name as itemName from dmr_s_modality_item mi \n" +
            "inner join dmr_s_modality m on m.modality_pk_no = mi.modality_pk_no \n" +
            "inner join sgc_serviceitem si on si.item_pk_no = mi.item_pk_no \n" +
            "where  mi.item_pk_no = ", nativeQuery = true)
    Page<RadiologyModalityTypeResponseDto> findAllRadiologyModalityType(Pageable pageable);

}
