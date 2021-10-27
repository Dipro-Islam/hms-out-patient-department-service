package com.egen.hsms.opd.service;

import com.egen.hsms.opd.dto.WardDTO;
import com.egen.hsms.opd.dto.mapper.WardMapper;
import com.egen.hsms.opd.entity.Ward;
import com.egen.hsms.opd.repository.WardRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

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

    private final WardRepository wardRepository;
    private final WardMapper wardMapper;

    @Autowired
    public WardService(WardRepository wardRepository,
                       WardMapper wardMapper) {
        this.wardRepository = wardRepository;
        this.wardMapper = wardMapper;
    }

    public void saveWard(WardDTO ward) {

        if (Objects.isNull(ward.getAuUpdateSession())) {

            throw new BadRequestException(WARD_EMPTY_VALUE_RECEIVED);
        }

        Ward newWard = new Ward(ward.getWardUid(), ward.getWardName(), ward.getGenderInd(),
                ward.getWardTypeLookupPkNo(), ward.getCategoryLookupPkNo(), ward.getCcuInd(), ward.getIcuInd(),
                ward.getNicuInd(), ward.getHduInd(), ward.getEmrInd(), ward.getVipInd(), ward.getServiceUnitPkNo(),
                ward.getRoomPkNo(), ward.getAuEntrySession(), ward.getAuEntryHospitalPkNo(), ward.getAuUpdateSession(),
                ward.getAuUpdateHospitalPkNo(), ward.getAuSyncHospitalPkNo(), new Date(), ward.getGender());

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

    public Page<WardDTO> getAllWard(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Ward> allWard = wardRepository.findAll(pageable);
        return allWard.map(wardMapper::response);
    }

    public void updateWard(WardDTO wardDTO) {
        if (Objects.isNull(wardDTO.getId())) {
            throw new BadRequestException(WARD_EMPTY_ID_RECEIVED);
        }

        final Ward ward = wardRepository.findById(wardDTO.getId())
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
        ward.setServiceUnitPkNo(wardDTO.getServiceUnitPkNo());
        ward.setRoomPkNo(wardDTO.getRoomPkNo());
        ward.setAuEntrySession(wardDTO.getAuEntrySession());
        ward.setAuEntryHospitalPkNo(wardDTO.getAuEntryHospitalPkNo());
        ward.setAuUpdateSession(wardDTO.getAuUpdateSession());
        ward.setAuUpdateHospitalPkNo(wardDTO.getAuUpdateHospitalPkNo());
        ward.setAuSyncHospitalPkNo(wardDTO.getAuSyncHospitalPkNo());
        ward.setGender(wardDTO.getGender());

        wardRepository.save(ward);

    }

    public List<WardDTO> searchWardByName(String name) {
       // List<Ward> wards = wardRepository.searchWardByName(name);
        List<Ward> wards = wardRepository.findWardNameByWardNameIgnoreCaseContaining(name);
        return wards.stream().map(a -> wardMapper.searchWardName(a)).collect(Collectors.toList());
    }

}
