package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.DoctorQueueDisplayDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.DoctorQueueDisplaySearchDto;
import co.egen.somch.opd.controller.response_dto.DoctorQueueDisplayResponseDto;
import co.egen.somch.opd.service.DoctorQueueDisplayService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/queue-display")
@Slf4j
@AllArgsConstructor
public class DoctorQueueDisplayForEslController {

  private final ApiResponseEntityFactory responseFactory;

  private final DoctorQueueDisplayService doctorQueueDisplayService;


  @PostMapping()
  public ResponseEntity<ApiResponse<DoctorQueueDisplayResponseDto>> searchByComputerIp(@RequestBody DoctorQueueDisplaySearchDto doctorQueueDisplaySearchDto) {
    return responseFactory.getResponse(doctorQueueDisplayService.searchByDoctorComputerIp(doctorQueueDisplaySearchDto));
  }

}
