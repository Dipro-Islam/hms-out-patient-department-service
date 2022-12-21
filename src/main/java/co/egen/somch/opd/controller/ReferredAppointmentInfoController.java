package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.ReferredAppointmentInfoDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.ReferredAppointmentInfoSearchDto;
import co.egen.somch.opd.service.ReferredAppointmentInfoService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Arrays;
import java.util.Objects;

@RestController
@RequestMapping(path = "/referred-patient")
@RequiredArgsConstructor
@Slf4j
public class ReferredAppointmentInfoController {

  private final ApiResponseEntityFactory responseFactory;
  private final ReferredAppointmentInfoService referredAppointmentInfoService;

  @PostMapping()
  public ResponseEntity<ApiResponse<ReferredAppointmentInfoDto>> saveReferredAppointmentInfo(
    @Valid @RequestBody ReferredAppointmentInfoDto referredPatientDto) {
    return responseFactory.saveResponse("referred patient save success",
      referredAppointmentInfoService.saveReferredAppointmentInfo(referredPatientDto));
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<ReferredAppointmentInfoDto>>> searchReferredAppointmentInfo(
    @RequestBody ReferredAppointmentInfoSearchDto searchDto) {
    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(referredAppointmentInfoService.searchReferredAppointmentInfo(searchDto));
    }
    throw new UserInformException("no page number");
  }

  @PostMapping("/search/currentEmployee")
  public ResponseEntity<ApiResponse<Page<ReferredAppointmentInfoDto>>> searchReferredPatientByCurrentEmployee(
    @RequestBody ReferredAppointmentInfoSearchDto searchDto) {

    var departmentIdListByRwa = referredAppointmentInfoService.getAllDepartmentForLoginEmployee(
      Arrays.asList(ResourceWiseAccessEnum.CAN_MAKE_APPOINTMENT_IN_OPD)
    );

    if(departmentIdListByRwa.size() == 0){
      throw new UserInformException("Have no department where you can give appointment");
    }else{
      if(!StringUtils.isEmpty(searchDto.getToDepartmentId()) && departmentIdListByRwa.contains(searchDto.getToDepartmentId())){
        searchDto.setToDepartmentId(searchDto.getToDepartmentId());
      }else{
        searchDto.setToDepartmentId(null);
        searchDto.setToDepartmentIdList(departmentIdListByRwa);
      }
    }
    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(referredAppointmentInfoService.searchReferredAppointmentInfo(searchDto));
    }
    throw new UserInformException("no page number");

  }

  @PostMapping("/search-with-detail")
  public ResponseEntity<ApiResponse<Page<ReferredAppointmentInfoDto>>> searchReferredPatientWithDetail(
    @RequestBody ReferredAppointmentInfoSearchDto searchDto) {

    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(referredAppointmentInfoService.searchReferredPatientWithDetailPage(searchDto));
    } else {
      return responseFactory.getResponse(referredAppointmentInfoService.searchReferredPatientWithDetailList(searchDto));
    }

  }

  @PutMapping("/update-appointment-status")
  public ResponseEntity<ApiResponse<ReferredAppointmentInfoDto>> updateAppointmentStatus(
    @RequestBody ReferredAppointmentInfoDto referredPatientDto) {

    return responseFactory.updateResponse("referred patient update successfully",
      referredAppointmentInfoService.updateAppointmentStatus(referredPatientDto));

  }

}
