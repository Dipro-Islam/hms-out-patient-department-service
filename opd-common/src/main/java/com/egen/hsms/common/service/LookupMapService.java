package com.egen.hsms.common.service;

import com.egen.hsms.common.dto.LookupMapDto;
import com.egen.hsms.common.entity.*;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiConstants;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.model.UserAttribute;
import com.egen.hsms.common.proxy.AdminServiceProxy;
import com.egen.hsms.common.repository.*;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class LookupMapService {

    private static final Logger logger = LoggerFactory.getLogger(LookupMapService.class);

    private final LookupRepository lookupRepository;
    private final LookupMapRepository lookupMapRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final LookupListRepository lookupListRepository;
    private final AdminServiceProxy adminServiceProxy;
    private final GrantedUserRoomViewRepository grantedUserRoomViewRepository;

    @Autowired
    public LookupMapService(LookupRepository lookupRepository,
                            LookupMapRepository lookupMapRepository,
                            UserRepository userRepository,
                            RoomRepository roomRepository,
                            LookupListRepository lookupListRepository,
                            AdminServiceProxy adminServiceProxy,
                            GrantedUserRoomViewRepository grantedUserRoomViewRepository) {
        this.lookupRepository = lookupRepository;
        this.lookupMapRepository = lookupMapRepository;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.lookupListRepository = lookupListRepository;
        this.adminServiceProxy = adminServiceProxy;
        this.grantedUserRoomViewRepository = grantedUserRoomViewRepository;
    }


    public void createLookupMap(LookupMapDto lookupMapDto) {

        LookupMap lookupMap = new ModelMapper().map(lookupMapDto, LookupMap.class);

        User user = validateUser(lookupMapDto);
        Room room = validateRoom(lookupMapDto);

        lookupMap.setMappingPk1(user.getId());
        lookupMap.setMappingPk2(room.getId());
        lookupRepository.findByLookupName(ApiConstants.ROOM).ifPresent(lookup -> {
            lookupMap.setLookupId(lookup.getId());
        });

        lookupMap.setStatus(1);
        lookupMapRepository.save(lookupMap);
        updateUserAttribute(user);

    }

    public User validateUser(LookupMapDto lookupMapDto) {
        Long userId = lookupMapDto.getUserId();
        return userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup Map pk1 not found with id [%s]", userId)));
    }

    public Room validateRoom(LookupMapDto lookupMapDto) {
        Long roomId = lookupMapDto.getRoomId();
        return roomRepository.findById(roomId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup Map pk2 not found with id [%s]", roomId)));
    }

    public LookupList validateLookupList(Room room) {
        Long lookupListId = room.getFloorLookupListId();
        return lookupListRepository.findById(lookupListId)
                .orElseThrow(() -> new NotFoundException(String
                        .format("Lookup List not found with id [%s]", lookupListId)));
    }

    public LookupMapDto getLookupMapById(Long id) {

        GrantedUserRoomView grantedUserRoomView = grantedUserRoomViewRepository
                .findById(id).orElseThrow(() -> new NotFoundException(String
                        .format("Lookup Map not found with id [%s]", id)));

        LookupMapDto lookupMapDto = new ModelMapper().map(grantedUserRoomView, LookupMapDto.class);
        lookupMapDto.setUserId(grantedUserRoomView.getMappingPkNo1());
        lookupMapDto.setRoomId(grantedUserRoomView.getMappingPkNo2());

        return lookupMapDto;

    }

    public void updateLookupMap(Long id, LookupMapDto lookupMapDto) {

        Optional<LookupMap> lookupMapOptional = lookupMapRepository.findById(id);

        if (!lookupMapOptional.isPresent()) {
            throw new NotFoundException(String
                    .format("Lookup Map not found with id [%s]", id));
        }

        User user = validateUser(lookupMapDto);
        Room room = validateRoom(lookupMapDto);

        lookupMapOptional.ifPresent(lookupMap -> {
            lookupMap.setMappingPk1(user.getId());
            lookupMap.setMappingPk2(room.getId());
            lookupMapRepository.save(lookupMap);
        });

        updateUserAttribute(user);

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

    @SuppressWarnings({"rawtypes", "unchecked"})
    private void updateUserAttribute(User user) {

        List<Room> rooms = lookupMapRepository.findAllByUser(user.getId());
        Set<String> roomstr = rooms.stream().map(o -> o.getRoomUid())
                .collect(Collectors.toSet());

        UserAttribute attr = new UserAttribute();
        attr.setEmailAddress(user.getEmail());
        attr.setKeycloakUserId(user.getKeycloakUserId());
        attr.setRooms((List<String>) roomstr); // change by tamim // bcz of error
        ResponseEntity<Object> response = adminServiceProxy.updateUserInof(attr);
        LinkedHashMap<String, Object> apires = (LinkedHashMap) response.getBody();
        logger.info("User information update for id {}", apires.get(ApiResponseEntityFactory.MESSAGE));

    }

}
