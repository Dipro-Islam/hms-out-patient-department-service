package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.WardDTO;
import com.egen.hsms.opd.dto.WardRoomDepartmentDTO;
import com.egen.hsms.opd.dto.mapper.WardMapper;
import com.egen.hsms.opd.entity.QWard;
import com.egen.hsms.opd.entity.Ward;
import com.egen.hsms.opd.repository.WardRepository;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.jpa.impl.JPAQuery;
import org.apache.commons.lang3.StringUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import javax.ws.rs.BadRequestException;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.egen.hsms.opd.util.StaticData.*;

@Service
@Transactional
public class WardService {

    private static final Logger logger = LoggerFactory.getLogger(WardService.class);

    private final EntityManager entityManager;
    private final WardRepository wardRepository;
    private final WardMapper wardMapper;

    @Autowired

    public WardService(EntityManager entityManager,
                       WardRepository wardRepository,
                       WardMapper wardMapper) {
        this.entityManager = entityManager;
        this.wardRepository = wardRepository;
        this.wardMapper = wardMapper;
    }

    public void saveWard(WardDTO wardDTO) {

        if (Objects.isNull(wardDTO)) {

            throw new BadRequestException(WARD_EMPTY_VALUE_RECEIVED);
        }

        Ward newWard = new Ward();

        newWard.setWardUid(wardDTO.getWardUid());
        newWard.setWardName(wardDTO.getWardName());
        newWard.setGenderInd(wardDTO.getGenderInd());
        newWard.setWardTypeLookupPkNo(wardDTO.getWardTypeLookupPkNo());
        newWard.setCategoryLookupPkNo(wardDTO.getCategoryLookupPkNo());
        newWard.setCcuInd(wardDTO.getCcuInd());
        newWard.setIcuInd(wardDTO.getIcuInd());
        newWard.setNicuInd(wardDTO.getNicuInd());
        newWard.setHduInd(wardDTO.getHduInd());
        newWard.setEmrInd(wardDTO.getEmrInd());
        newWard.setVipInd(wardDTO.getVipInd());
        newWard.setGender(wardDTO.getGender());
        newWard.setStatus(wardDTO.getStatus());

        wardRepository.save(newWard);

    }


    public WardDTO getWardById(Long id) {
        if (Objects.isNull(id)) {
            throw new BadRequestException(WARD_EMPTY_ID_RECEIVED);
        }
        final Ward ward = wardRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(WARD_NOT_FOUND_MESSAGE));

        return wardMapper.response(ward);
    }

    public Page<Ward> getAllWard(String searchTerm, int page, int size) {


        final QWard ward = QWard.ward;
        BooleanBuilder whereCondition = new BooleanBuilder();

        if (!StringUtils.isEmpty(searchTerm)) {
            whereCondition.or(ward.wardUid.containsIgnoreCase(searchTerm));
            whereCondition.or(ward.wardName.containsIgnoreCase(searchTerm));
            whereCondition.or(ward.gender.containsIgnoreCase(searchTerm));
        }

        Pageable pageable = PageRequest.of(page, size);
        final JPAQuery<Ward> query = new JPAQuery<>(entityManager);
        query.from(ward)
                .orderBy(ward.wardName.asc())
                .where(whereCondition)
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset());

        return new PageImpl<>(query.fetch(), pageable, query.fetchCount()) ;
    }

    public void updateWard(WardDTO wardDTO) {

        Ward ward = wardRepository.findById(wardDTO.getId())
                .orElseThrow(() -> new EntityNotFoundException(WARD_NOT_FOUND_MESSAGE));

        ward.setWardUid(wardDTO.getWardUid());
        ward.setWardName(wardDTO.getWardName());
        ward.setGenderInd(wardDTO.getGenderInd());
        ward.setWardTypeLookupPkNo(wardDTO.getWardTypeLookupPkNo());
        ward.setCategoryLookupPkNo(wardDTO.getCategoryLookupPkNo());
        ward.setCcuInd(wardDTO.getCcuInd());
        ward.setIcuInd(wardDTO.getIcuInd());
        ward.setNicuInd(wardDTO.getNicuInd());
        ward.setHduInd(wardDTO.getHduInd());
        ward.setEmrInd(wardDTO.getEmrInd());
        ward.setVipInd(wardDTO.getVipInd());
        ward.setGender(wardDTO.getGender());
        ward.setStatus(wardDTO.getStatus());

        wardRepository.save(ward);

    }

    public void deleteWard(Long id) {
        if (Objects.isNull(id)) {
            throw new BadRequestException(WARD_EMPTY_ID_RECEIVED);
        }

        final Ward ward = wardRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(WARD_NOT_FOUND_MESSAGE));

        if (ward.getStatus() == 1) {
            ward.setStatus(0);
            wardRepository.save(ward);
        } else {
            throw new BadRequestException("Ward with this id already deleted");
        }

    }

    public List<WardDTO> searchWardByName(String name) {
        // List<Ward> wards = wardRepository.searchWardByName(name);
        List<Ward> wards = wardRepository.findWardNameByWardNameIgnoreCaseContaining(name);
        return wards.stream().map(a -> wardMapper.searchWardName(a)).collect(Collectors.toList());
    }

    public List<WardRoomDepartmentDTO> getWardRoomServiceUnitData() {
        System.out.println("==== Inside view service======");
        List<WardRoomDepartmentDTO> viewData = wardRepository.getWardRoomAndDepartmentDataForShow();
        System.out.println("====view data====: " + viewData);
        return viewData;
    }

   /* public void queryDslForWard() {
        QWard qWard = QWard.ward;
        QRoom qRoom = QRoom.room;

        JPAQuery<Ward> wardViewData = new JPAQuery<>(entityManager);
        wardViewData.from(qWard)
                .innerJoin(qWard.roomId, qRoom)
                .innerJoin()


                .fetch();
    }*/

}
