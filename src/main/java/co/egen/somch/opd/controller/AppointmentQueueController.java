package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.response_dto.AppointmentQueueResponseDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.service.AppointmentQueueService;
import co.egen.somch.opd.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/appointment-queue", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class AppointmentQueueController {
    
    private final ApiResponseEntityFactory responseFactory;
    private final AppointmentQueueService appointmentQueueService;
    
    @PostMapping("/search")
    public ResponseEntity<ApiResponse<List<AppointmentQueueResponseDto>>> searchAppointmentQueue(
        @RequestBody List<String> roomIdList) {
        try {
            return responseFactory.getResponse(appointmentQueueService.getAllAppointmentQueueList(roomIdList));
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting appointments info {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
    
}
