package com.egen.hsms.common.service;

import com.egen.hsms.common.controller.LookupMapController;
import com.egen.hsms.common.dto.LookupMapDto;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.GrantedUserRoomView;
import com.egen.hsms.common.entity.LookupMap;
import com.egen.hsms.common.entity.User;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.SharedResponse;
import com.egen.hsms.common.model.UserAttribute;
import com.egen.hsms.common.proxy.AdminServiceProxy;
import com.egen.hsms.common.repository.*;
import com.egen.hsms.common.utill.common.ObjectUtils;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.support.PagedListHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LookupMapService {

    private static final Logger logger = LoggerFactory.getLogger(LookupMapService.class);

    private final LookupMapRepository lookupMapRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final LookupRepository lookupRepository;
    private final AdminServiceProxy adminServiceProxy;
    private final JdbcTemplate jdbcTemplate;
    private final GrantedUserRoomViewRepository grantedUserRoomViewRepository;

    @Autowired
    public LookupMapService(LookupMapRepository lookupMapRepository,
                            UserRepository userRepository,
                            RoomRepository roomRepository,
                            LookupRepository lookupRepository,
                            AdminServiceProxy adminServiceProxy,
                            JdbcTemplate jdbcTemplate,
                            GrantedUserRoomViewRepository grantedUserRoomViewRepository) {
        this.lookupMapRepository = lookupMapRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.lookupRepository = lookupRepository;
        this.adminServiceProxy = adminServiceProxy;
        this.jdbcTemplate = jdbcTemplate;
        this.grantedUserRoomViewRepository = grantedUserRoomViewRepository;
    }


    public void createLookupMap(LookupMapDto lookupMapDto) {

        LookupMap lookupMap = new ModelMapper().map(lookupMapDto, LookupMap.class);

        Long userId = lookupMapDto.getUserId();
        User user = userRepository.findById(userId)
                        .orElseThrow(()-> new NotFoundException(String
                                .format("User not found with id [%s]", userId)));

        validate(lookupMapDto);
        lookupMap.setMappingPk1(userId);
        lookupMap.setMappingPk2(lookupMapDto.getRoomId());
        lookupMap.setStatus(ObjectUtils.requireNonNullElse(lookupMapDto.getStatus(), 1));

        lookupMapRepository.save(lookupMap);
        updateUserAttribute(user);

    }

    private void validate(LookupMapDto lookupMapDto) {
        if (Objects.nonNull(lookupMapDto.getUserId())) {
            Long userId = lookupMapDto.getUserId();
            userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Lookup Map pk1 not found with id [%s]", userId)));
        }


        if (Objects.nonNull(lookupMapDto.getRoomId())) {
            Long roomId = lookupMapDto.getRoomId();
            roomRepository.findById(roomId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Lookup Map pk2 not found with id [%s]", roomId)));
        }


        if (Objects.nonNull(lookupMapDto.getLookupId())) {
            Long lookupId = lookupMapDto.getLookupId();
            lookupRepository.findById(lookupId)
                    .orElseThrow(() -> new NotFoundException(String
                            .format("Lookup not found with id [%s]", lookupId)));
        }
    }

    public LookupMapDto getLookupMapById(Long id) {

        LookupMap lookupMap = lookupMapRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup Map not found with id [%s]", id)));
        LookupMapDto lookupMapDto = new ModelMapper().map(lookupMap, LookupMapDto.class);
        lookupMapDto.setUserId(lookupMap.getMappingPk1());
        lookupMapDto.setRoomId(lookupMap.getMappingPk2());
        lookupMapDto.setRoomDto(roomRepository
                .findById(lookupMapDto.getRoomId())
                .map(room -> new ModelMapper().map(room, RoomDto.class))
                .orElseThrow(() -> new NotFoundException(String
                        .format("Room not found with id[%s]", lookupMapDto.getRoomId()))));

        return lookupMapDto;
    }

    public void updateLookupMap(Long id, LookupMapDto lookupMapDto) {

        Optional<LookupMap> lookupMapOptional = lookupMapRepository.findById(id);

        if (!lookupMapOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup Map not found with id [%s]", id));
        }

        validate(lookupMapDto);

        lookupMapOptional.ifPresent(lookupMap -> {
            lookupMap.setMappingPk1(ObjectUtils.defaultIfNull(lookupMapDto.getUserId()));
            lookupMap.setMappingPk2(ObjectUtils.defaultIfNull(lookupMapDto.getRoomId()));
            lookupMap.setLookupMapDescription(ObjectUtils
                    .defaultIfNull(lookupMapDto.getLookupMapDescription()));
            lookupMap.setSerialNo(ObjectUtils.defaultIfNull(lookupMapDto.getSerialNo()));
            lookupMap.setLookupId(ObjectUtils.defaultIfNull(lookupMapDto.getLookupId()));
            lookupMap.setStatus(ObjectUtils.requireNonNullElse(lookupMapDto.getStatus(), 1));

            lookupMapRepository.save(lookupMap);
        });

    }

    public void changeLookupMapStatus(Long id) {

        Optional<LookupMap> lookupMapOptional = lookupMapRepository.findById(id);

        if (!lookupMapOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup Map not found with id [%s]", id));
        }

        lookupMapOptional.ifPresent(lookupMap -> {
            lookupMap.setStatus(0);
            lookupMapRepository.save(lookupMap);
        });
    }


    public Page<GrantedUserRoomView> getLookupMapList(int page, int size) {
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<GrantedUserRoomView> lookupMaps = grantedUserRoomViewRepository.findAll(pageRequest);

        return lookupMaps;
    }

    private void updateUserAttribute(User user) {

        List<String> units = getUserRoomList(user.getId());
        UserAttribute attr = new UserAttribute();
        attr.setEmailAddress(user.getEmail());
        attr.setKeycloakUserId(user.getKeycloakUserId());
        attr.setRooms(units);
        SharedResponse response = adminServiceProxy.updateUserInof(attr);
        String useruid = (String) response.getResponse();
        logger.info("User information update on IDP for id {}", useruid);
    }

    public List<String> getUserRoomList(Long userId) {
        String sql = "select distinct rom.room_uid from ssa_lookupmap map\n" +
                "join ssa_room rom on map.mapping_pk_no1=rom.room_pk_no\n" +
                "where rom.room_pk_no=?";
        return jdbcTemplate.queryForList(sql, new Object[]{userId}).stream()
                .map(o -> o.get("room_uid").toString())
                .collect(Collectors.toList());
    }
}
