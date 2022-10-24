package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.ReferredPatientDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.ReferredPatientSearchDto;
import co.egen.somch.opd.service.ReferredPatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

@RestController
@RequestMapping(path = "/referred-patient", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class ReferredPatientController {
  private final ApiResponseEntityFactory responseFactory;
  private final ReferredPatientService referredPatientService;

  @PostMapping()
  public ResponseEntity<ApiResponse<ReferredPatientDto>> save(@Valid @RequestBody ReferredPatientDto referredPatientDto) {
    try {
      return responseFactory.saveResponse("referred patient save success",
        referredPatientService.saveReferredPatient(referredPatientDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in save referred patient {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<ReferredPatientDto>>> searchReferredPatient(@RequestBody ReferredPatientSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientPage(searchDto));
      } else {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all referred patient {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search/currentEmployee")
  public ResponseEntity<ApiResponse<Page<ReferredPatientDto>>> searchReferredPatientByCurrentEmployee(@RequestBody ReferredPatientSearchDto searchDto) {
    try {

      var departmentIdList = referredPatientService.getAllDepartmentForLoginEmployee(
        Arrays.asList(ResourceWiseAccessEnum.CAN_MAKE_APPOINTMENT_IN_OPD)
      );

      if(departmentIdList.size() == 0){
        return responseFactory.getResponse(new PageImpl<>(Collections.EMPTY_LIST));
      }else{
        if(!StringUtils.isEmpty(searchDto.getToDepartmentId()) && departmentIdList.contains(searchDto.getToDepartmentId())){
          searchDto.setToDepartmentId(searchDto.getToDepartmentId());
        }else{
          searchDto.setToDepartmentId(null);
          searchDto.setToDepartmentIdList(departmentIdList);
        }
      }

      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientPage(searchDto));
      } else {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all referred patient {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-with-detail")
  public ResponseEntity<ApiResponse<Page<ReferredPatientDto>>> searchReferredPatientWithDetail(@RequestBody ReferredPatientSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientWithDetailPage(searchDto));
      } else {
        return responseFactory.getResponse(referredPatientService.searchReferredPatientWithDetailList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all referred patient {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/update-appointment-status")
  public ResponseEntity<ApiResponse<ReferredPatientDto>> updateAppointmentStatus(@RequestBody ReferredPatientDto referredPatientDto) {
    try {
      return responseFactory.updateResponse("referred patient update successfully",
        referredPatientService.updateAppointmentStatus(referredPatientDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in update referred patient {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
