package com.egen.hsms.common.controller;

import com.egen.hsms.annotation.ApiController;
import com.egen.hsms.common.dto.RoomDto;
import com.egen.hsms.common.entity.Room;
import com.egen.hsms.common.entity.RoomView;
import com.egen.hsms.common.exception.NotFoundException;
import com.egen.hsms.common.model.ApiResponseEntityFactory;
import com.egen.hsms.common.service.RoomService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@ApiController
public class RoomController {

    private static final Logger logger = LoggerFactory.getLogger(RoomController.class);


    private final RoomService roomService;
    private final ApiResponseEntityFactory responseFactory;

    @Autowired
    public RoomController(RoomService roomService,
                          ApiResponseEntityFactory responseFactory) {
        this.roomService = roomService;
        this.responseFactory = responseFactory;
    }


    @PostMapping("/setup/room")
    public ResponseEntity<?> save(@Valid @RequestBody RoomDto roomDto) {

        try {
            roomService.createNewRoom(roomDto);
            return responseFactory.saveResponse("room save success");
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id) {

        try {
            RoomDto roomDto = roomService.getRoomById(id);
            return responseFactory.getResponse(roomDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting room info by id {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room/uid/{uid}")
    public ResponseEntity<?> getByUid(@PathVariable("uid") String uid) {

        try {
            RoomDto roomDto = roomService.getRoomByUid(uid);
            return responseFactory.getResponse(roomDto);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in getting room info by uid {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @PutMapping("/setup/room/{id}")
    public ResponseEntity<?> updateRoom(@PathVariable("id") Long id,
                                        @Valid @RequestBody RoomDto roomDto) {

        try {
            roomService.updateRoom(id, roomDto);
            return responseFactory.success("Successfully Updated", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in Lookup {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @DeleteMapping("/setup/room/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {

        try {
            roomService.changeRoomStatus(id);
            return responseFactory.success("Successfully Deleted", HttpStatus.OK);
        } catch (NotFoundException e) {
            logger.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            logger.error("Error in room delete {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room/service-unit/{unitId}")
    public ResponseEntity<?> getRoomListByServiceUnitId(@PathVariable Long unitId) {

        try {
            List<RoomDto> roomDtoList = roomService
                    .getAllRoomsByServiceUnitId(unitId);
            return responseFactory.getResponse(roomDtoList);
        } catch (Exception e) {
            logger.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }


    @GetMapping("/setup/room-active")
    public ResponseEntity<?> getActiveList(@RequestParam(required = false) Integer page,
                                           @RequestParam(required = false) Integer size) {

        try {

            if(Objects.nonNull(page)) {
                Page<RoomView> roomList = roomService.getAllActiveRooms(page, size);
                return responseFactory.getResponse(roomList);
            } else {
                List<RoomDto> roomDtoList = roomService.getAllActiveRooms();
                return responseFactory.getResponse(roomDtoList);
            }

        } catch (Exception e) {
            logger.error("Error in getting active room list {}", e.getMessage());
            return responseFactory.errorResponse("Error", e);
        }

    }
}
