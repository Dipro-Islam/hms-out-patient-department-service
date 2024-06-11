package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.AppointmentDto;
import co.egen.somch.common.enums.registration_service.ResourceWiseAccessEnum;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.common.utill.ReportUtil;
import co.egen.somch.opd.controller.request_dto.AppointmentSearchDto;
import co.egen.somch.opd.controller.request_dto.AppointmentStatusUpdateDto;
import co.egen.somch.opd.controller.response_dto.AppointmentResponse;
import co.egen.somch.opd.controller.response_dto.AppointmentRoomSummeryResponse;
import co.egen.somch.opd.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.*;

@RestController
@RequestMapping(path = "/appointment")
@RequiredArgsConstructor
@Slf4j
public class AppointmentController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final AppointmentService appointmentService;

  @PostMapping()
  public ResponseEntity<ApiResponse<AppointmentResponse>> save(@Valid @RequestBody AppointmentDto appointmentDto) {
    return responseFactory.saveResponse(
      "appointment save success", appointmentService.saveAppointment(appointmentDto));
  }

  @PostMapping("/save/referredPatient")
  public ResponseEntity<ApiResponse<AppointmentResponse>> saveForReferredPatient(@Valid @RequestBody AppointmentDto appointmentDto) {
    return responseFactory.saveResponse(
      "appointment save success", appointmentService.saveAppointmentForReferredPatient(appointmentDto));
  }

  @PutMapping("/updateAppointment")
  public ResponseEntity<ApiResponse<AppointmentResponse>> updateAppointment(
    @Valid @RequestBody AppointmentDto appointmentDto) {
    appointmentService.updateAppointment(appointmentDto);
    return responseFactory.updateResponse("Successfully Updated");
  }

  @PutMapping("/updateStatus")
  public ResponseEntity<ApiResponse<Object>> appointmentStatusUpdate(
    @Valid @RequestBody AppointmentStatusUpdateDto appointmentStatusUpdateDto) {
    appointmentService.appointmentStatusUpdate(appointmentStatusUpdateDto);
    return responseFactory.updateResponse("Successfully Updated");
  }

  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<AppointmentResponse>>> searchAppointment(@RequestBody AppointmentSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(appointmentService.searchAppointment(searchDto));
      } else {
        return responseFactory.getResponse(appointmentService.getAllAppointmentList(searchDto));
      }
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting appointments info {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-for-referred")
  public ResponseEntity<ApiResponse<Page<AppointmentResponse>>> searchAppointmentForReferred(@RequestBody AppointmentSearchDto appointmentSearchDto) {
        return responseFactory.getResponse(appointmentService.searchAppointmentForReferred(appointmentSearchDto));
  }

  // ###use_pagination
  @PostMapping("/patient/search")
  public ResponseEntity<ApiResponse<Page<AppointmentResponse>>> searchAppointmentForPatient(
    @RequestBody AppointmentSearchDto searchDto) {
    try {
      return responseFactory.getResponse(appointmentService.searchAppointmentForPatient(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting appointments info {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  // ###use_pagination
  @PostMapping("/search/currentEmployee")
  public ResponseEntity<ApiResponse<Page<AppointmentResponse>>> searchAppointmentByCurrentEmployee(@RequestBody AppointmentSearchDto searchDto) {
    var departmentIdList = appointmentService.getAllDepartmentForLoginEmployee(
      Arrays.asList(ResourceWiseAccessEnum.CAN_MAKE_APPOINTMENT_IN_OPD)
    );
    if (departmentIdList.size() == 0) {
      return responseFactory.getResponse(new PageImpl<>(Collections.EMPTY_LIST));
    }
    searchDto.setDepartmentIdList(departmentIdList);
    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(appointmentService.searchAppointment(searchDto));
    } else {
      return responseFactory.getResponse(appointmentService.getAllAppointmentList(searchDto));
    }
  }

  // ###use_pagination
  @GetMapping("/appointmentRoomSummery/department")
  public ResponseEntity<ApiResponse<List<AppointmentRoomSummeryResponse>>> appointmentRoomSummery(
    @RequestParam String departmentId) {
    try {
      return responseFactory.getResponse(
        appointmentService.appointmentRoomSummery(departmentId)
      );
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in getting appointmentRoomSummery by departmentId {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/download-department-serial-slip")
  public ResponseEntity<?> getDepartmentSerialSlip(@RequestBody AppointmentSearchDto searchDto) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
        .body(appointmentService.generateDepartmentSerialSlip(searchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::getDepartmentSerialSlip [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/download-ticket-appointment-slip")
  public ResponseEntity<?> downloadTicketAppointmentSlip(@RequestBody AppointmentSearchDto searchDto) {
    try {
      return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
        .body(appointmentService.generateTicketAppointmentSlip(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::downloadTicketAppointmentSlip {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/download-opd-ticket-appointment-slip")
  public ResponseEntity<?> generateOpdTicketAppointmentSlip(@RequestBody AppointmentSearchDto searchDto) {
    try {
      return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
        .body(appointmentService.generateOpdTicketAppointmentSlip(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::generateOpdTicketAppointmentSlip {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


  @PostMapping("/download-emergency-department-serial-slip")
  public ResponseEntity<?> getEmergencyDepartmentSerialSlip(@RequestBody AppointmentSearchDto searchDto) {
    try {
      String fileName = UUID.randomUUID().toString().concat(".pdf");
      HttpHeaders headers = new HttpHeaders();
      headers.setContentType(MediaType.APPLICATION_PDF);
      headers.setContentDispositionFormData("filename", fileName);
      return ResponseEntity.status(HttpStatus.OK).headers(headers)
        .body(appointmentService.generateEmergencyDepartmentSerialSlip(searchDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound();
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::getDepartmentSerialSlip [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/download-ticket-appointment-slip-privileged")
  public ResponseEntity<?> downloadTicketAppointmentSlipForPrivileged(@RequestBody AppointmentSearchDto searchDto) {
    try {
      return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
        .body(appointmentService.downloadTicketAppointmentSlipForPrivileged(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::downloadTicketAppointmentSlipForPrivileged [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/download-opd-ticket-appointment-slip-privileged")
  public ResponseEntity<?> downloadOpdTicketAppointmentSlipForPrivileged(@RequestBody AppointmentSearchDto searchDto) {
    try {
      return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
        .body(appointmentService.downloadOpdTicketAppointmentSlipForPrivileged(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in AppointmentController::downloadOpdTicketAppointmentSlipForPrivileged [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/download-daily-patient-list")
  public ResponseEntity<?> downloadDailyAppointmentPatientList(@RequestBody AppointmentSearchDto searchDto) {
    try {
      return ResponseEntity.status(HttpStatus.OK).headers(ReportUtil.getDefaultReportHeader())
        .body(appointmentService.downloadDailyAppointmentPatientList(searchDto));
    } catch (Exception e) {
      log.error("Error in AppointmentController::downloadDailyAppointmentPatientList [{}]", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

}
