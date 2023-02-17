package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionDentalTreatmentPlanDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionDentalTreatmentPlanSearchDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionSearchDto;
import co.egen.somch.opd.service.PrescriptionDentalTreatmentPlanService;
import co.egen.somch.opd.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-dental-treatment-plan")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionDentalTreatmentPlanController extends BadRequestHandler {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionDentalTreatmentPlanService prescriptionDentalTreatmentPlanService;


  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionDentalTreatmentPlanDto>>> searchDentalTreatmentPlan(
          @RequestBody PrescriptionDentalTreatmentPlanSearchDto searchDto) {

    if (Objects.nonNull(searchDto.getPage())) {
      return responseFactory.getResponse(prescriptionDentalTreatmentPlanService
              .getPrescriptionDentalTreatmentPlanDtoPageByPatientId(searchDto));
    } else {
      throw new UserInformException("no page number");
    }

  }
}