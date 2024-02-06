package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.response_dto.TeleMedicineEntryDto;
import co.egen.somch.opd.service.TeleMedicineEntryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/telemedicine", produces = {"application/json"})
@Slf4j
@RequiredArgsConstructor
public class TelemedicineEntryController {

  private final ApiResponseEntityFactory apiResponseEntityFactory;
  private final TeleMedicineEntryService teleMedicineService;

  @PostMapping("/save-telemedicine-entry")
  public ResponseEntity<ApiResponse<TeleMedicineEntryDto>> saveDoctorPatient(
    @RequestBody TeleMedicineEntryDto teleMedicineEntryDto) {
    try {
      return apiResponseEntityFactory.saveResponse("Telemedicine entry success",
        teleMedicineService.saveTelemedicineEntry(teleMedicineEntryDto));
    } catch (RuntimeException e) {
      log.error("Error in telemedicine entry save " , e.getMessage());
      return apiResponseEntityFactory.errorResponse("Error Occurred !!!");
    }
  }

}
