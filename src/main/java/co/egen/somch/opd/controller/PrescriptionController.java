package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.clinical_service.PatientAdmissionInfoDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.request_dto.PrescriptionSearchDto;
import co.egen.somch.common.dto.opd_service.response_dto.PrescriptionMinimalDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionWithTreatmentSearchDto;
import co.egen.somch.opd.service.PrescriptionCompositionServiceForAdmission;
import co.egen.somch.opd.service.PrescriptionService;
import co.egen.somch.opd.service.PrescriptionServiceForContinuePrescription;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionController extends BadRequestHandler {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionService prescriptionService;
  private final PrescriptionServiceForContinuePrescription prescriptionServiceForContinuePrescription;
  private final PrescriptionCompositionServiceForAdmission prescriptionCompositionServiceForAdmission;

  @PostMapping()
  public ResponseEntity<ApiResponse<PrescriptionDto>> save(
    @Valid @RequestBody PrescriptionDto prescriptionDto) {
    return responseFactory.saveResponse("prescription save success",
      prescriptionService.savePrescriptionMain(prescriptionDto));
  }

  @PutMapping("/update")
  public ResponseEntity<ApiResponse<PrescriptionDto>> update(
    @Valid @RequestBody PrescriptionDto prescriptionDto) {
    return responseFactory.updateResponse("Successfully Updated",
      prescriptionService.updatePrescription(prescriptionDto));
  }

  @PostMapping("update-prescription-with-composition-list-for-admissionInfo")
  public ResponseEntity<ApiResponse<PrescriptionDto>> updatePrescriptionWithCompositionListForAdmissionInfo(
    @RequestBody PatientAdmissionInfoDto patientAdmissionInfoDto) {
    return responseFactory.saveResponse("admission info update success",
      prescriptionCompositionServiceForAdmission.updatePrescriptionWithCompositionListForAdmissionInfo(patientAdmissionInfoDto));
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      prescriptionService.disablePrescription(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescription(
    @RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/findOne")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescription(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionService.getOnePrescription(searchDto));
  }

  @PostMapping("/findOne-for-referred")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescriptionForReferred(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionService.getOnePrescriptionForReferred(searchDto));
  }
  @PostMapping("/findOne-for-discharge")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescriptionForDischarge(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionService.getOnePrescriptionForDischarge(searchDto));
  }

  @PostMapping("/findOne/PrescribeByAnyone")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescriptionPrescribeByAnyone(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionService.getOnePrescriptionPrescribeByAnyone(searchDto));
  }

  @PostMapping("/findOne/by-patient")
  public ResponseEntity<ApiResponse<PrescriptionDto>> getOnePrescriptionByPatient(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(prescriptionService.getOnePrescriptionByPatient(searchDto));
  }

  // ###use_pagination
  @PostMapping("/search-with-eye")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionEye(
    @RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionEyePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionEyeList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription with eye {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  // ###use_pagination
  @PostMapping("/search-with-dental-clinical-finding")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalClinicalFinding(
    @RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalClinicalFindingPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalClinicalFindingList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription with dental {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  // ###use_pagination
  @PostMapping("/search-with-dental-treatment-plan")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> searchPrescriptionDentalTreatmentPlan(
    @RequestBody PrescriptionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalTreatmentPlanPage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionService.searchPrescriptionDentalTreatmentPlanList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all prescription with dental treatment plan {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search-with-prescription-treatment")
  public ResponseEntity<ApiResponse<Page<PrescriptionDto>>> prescriptionWithTreatment(
    @RequestBody PrescriptionWithTreatmentSearchDto prescriptionWithTreatmentSearchDto) {

    if (Objects.nonNull(prescriptionWithTreatmentSearchDto.getPage())) {
      return responseFactory.getResponse(prescriptionService.searchPrescriptionTreatmentPage(prescriptionWithTreatmentSearchDto));
    }
    throw new UserInformException("no page number");
  }

  @PostMapping("/continue-prescription")
  public ResponseEntity<ApiResponse<PrescriptionDto>> continuePrescription(
    @RequestBody String prescriptionId) {
    return responseFactory.saveResponse("prescription save success!",
      prescriptionServiceForContinuePrescription.continuePrescription(prescriptionId));
  }

  @PostMapping("/prescription-minimal-search")
  public ResponseEntity<ApiResponse<List<PrescriptionMinimalDto>>> prescriptionMinimalSearch(@RequestBody PrescriptionSearchDto searchDto) {
    return responseFactory.getResponse(
      prescriptionServiceForContinuePrescription.prescriptionMinimalSearch(searchDto), "prescription minimal search");
  }

}
