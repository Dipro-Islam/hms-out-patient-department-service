package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.DoctorRoomLogSearchDto;
import co.egen.somch.opd.dto.DoctorRoomLogDto;
import co.egen.somch.opd.service.DoctorRoomLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/doctor-room-log", produces = {"application/json"})
@Slf4j
public class DoctorRoomLogController {
  private final ApiResponseEntityFactory responseFactory;
  private final DoctorRoomLogService doctorRoomLogService;

  @Autowired
  public DoctorRoomLogController(ApiResponseEntityFactory responseFactory, DoctorRoomLogService doctorRoomLogService) {
    this.responseFactory = responseFactory;
    this.doctorRoomLogService = doctorRoomLogService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<DoctorRoomLogDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(doctorRoomLogService.getDoctorRoomLogById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting doctor room log info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<DoctorRoomLogDto>>> searchDoctorRoomLog(@RequestBody DoctorRoomLogSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(doctorRoomLogService.searchDoctorRoomLogPage(searchDto));
      } else {
        return responseFactory.getResponse(doctorRoomLogService.searchDoctorRoomLogList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all doctor room log {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
