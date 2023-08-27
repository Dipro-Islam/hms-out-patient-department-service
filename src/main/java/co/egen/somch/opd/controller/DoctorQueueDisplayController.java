package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.DoctorQueueDisplayDto;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.DoctorQueueDisplaySearchDto;
import co.egen.somch.opd.service.DoctorQueueDisplayService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/doctor-queue-display")
@Slf4j
@AllArgsConstructor
public class DoctorQueueDisplayController {

  private final ApiResponseEntityFactory responseFactory;

  private final DoctorQueueDisplayService doctorQueueDisplayService;

  @PostMapping()
  public ResponseEntity<ApiResponse<DoctorQueueDisplayDto>> save(@RequestBody DoctorQueueDisplayDto doctorQueueDisplayDto) {
    return responseFactory.saveResponse(doctorQueueDisplayService.save(doctorQueueDisplayDto));
  }

  @PutMapping()
  public ResponseEntity<ApiResponse<DoctorQueueDisplayDto>>
  update(@RequestBody DoctorQueueDisplayDto doctorQueueDisplayDto) {
    return responseFactory.updateResponse("Success",
      doctorQueueDisplayService.update(doctorQueueDisplayDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<List<DoctorQueueDisplayDto>>> search(@RequestBody DoctorQueueDisplaySearchDto doctorQueueDisplaySearchDto) {
    return responseFactory.getResponse(doctorQueueDisplayService.search(doctorQueueDisplaySearchDto));
  }

  @PostMapping("/search-by-doctor-computer-ip")
  public ResponseEntity<ApiResponse<DoctorQueueDisplayDto>> searchByComputerIp(@RequestBody DoctorQueueDisplaySearchDto doctorQueueDisplaySearchDto) {
    return responseFactory.getResponse(doctorQueueDisplayService.searchByDoctorComputerIp(doctorQueueDisplaySearchDto));
  }

}
