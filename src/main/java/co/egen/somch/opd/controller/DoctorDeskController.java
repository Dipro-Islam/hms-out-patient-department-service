package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.response_dto.DoctorDeskDepartmentResponse;
import co.egen.somch.opd.service.DoctorDeskService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping(path = "/doctor-desk", produces = {"application/json"})
@Slf4j
@AllArgsConstructor
public class DoctorDeskController {
    
    private final DoctorDeskService doctorDeskService;
    private final ApiResponseEntityFactory responseFactory;
    
    @GetMapping
    @PreAuthorize("hasAnyRole('system-admin')")
    public ResponseEntity<ApiResponse<List<DoctorDeskDepartmentResponse>>> getDoctorDeskStatus(
        @RequestParam String departmentName,
        Principal principal) {
        
        try {
            //todo: configure doctor as user
            System.out.println(principal.getName());
            var doctorId = "5f76532a-01ef-4e6c-af2f-413e95b1018d";
            
            return responseFactory.getResponse(doctorDeskService.getDoctorDeskStatus(doctorId,departmentName));
            
        } catch (NotFoundException e) {
            log.warn("{}", e.getMessage());
            return responseFactory.notFound(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error in getting doctor desk status {}", e.getMessage());
            return responseFactory.errorResponse("Error");
        }
    }
    
}
