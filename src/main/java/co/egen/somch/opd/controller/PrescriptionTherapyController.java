package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionTherapySearchDto;
import co.egen.somch.opd.service.PrescriptionTherapyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;



@RestController
@RequestMapping(path = "/prescription-therapy")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionTherapyController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionTherapyService prescriptionTherapyService;

  @PostMapping()
  public ResponseEntity<ApiResponse<List<PrescriptionTherapyDto>>> save(
    @RequestBody List<PrescriptionTherapyDto> prescriptionTherapyDtoList) {
    try {
      return responseFactory.getResponse(prescriptionTherapyService.saveList( prescriptionTherapyDtoList));
    } catch (Exception e) {
      log.error("Error in getting all prescription vital {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionTherapyDto>>> searchPrescriptionTherapy(
    @RequestBody PrescriptionTherapySearchDto prescriptionTherapySearchDto) {

    if (Objects.nonNull(prescriptionTherapySearchDto.getPage())) {
      return responseFactory.getResponse(prescriptionTherapyService.searchPrescriptionTherapyPage(prescriptionTherapySearchDto));
    }
    throw new UserInformException("no page number");
  }
}
