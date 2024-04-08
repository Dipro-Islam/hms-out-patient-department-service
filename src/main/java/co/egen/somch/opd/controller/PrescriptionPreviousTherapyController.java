package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionPreviousTherapyDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionPreviousTherapySearchDto;
import co.egen.somch.opd.service.PrescriptionPreviousTherapyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;


@RestController
@RequestMapping(path = "/prescription-previous-therapy")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionPreviousTherapyController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionPreviousTherapyService prescriptionPreviousTherapyService;



  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<PrescriptionPreviousTherapyDto>>> searchPrescriptionTherapy(
    @RequestBody PrescriptionPreviousTherapySearchDto prescriptionPreviousTherapySearchDto) {

    if (Objects.nonNull(prescriptionPreviousTherapySearchDto.getPage())) {
      return responseFactory.getResponse(prescriptionPreviousTherapyService.searchPrescriptionPreviousTherapyPage(prescriptionPreviousTherapySearchDto));
    }
    throw new UserInformException("no page number");
  }
}
