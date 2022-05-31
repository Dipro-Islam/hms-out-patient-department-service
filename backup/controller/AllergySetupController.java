package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.AllergySetupSearchDto;
import co.egen.somch.opd.dto.AllergySetupDto;
import co.egen.somch.opd.service.AllergySetupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/allergy-setup", produces = {"application/json"})
@Slf4j
public class AllergySetupController {
  private final ApiResponseEntityFactory responseFactory;
  private final AllergySetupService allergySetupService;

  @Autowired
  public AllergySetupController(ApiResponseEntityFactory responseFactory, AllergySetupService allergySetupService) {
    this.responseFactory = responseFactory;
    this.allergySetupService = allergySetupService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<AllergySetupDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(allergySetupService.getAllergySetupById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting allergy setup info by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<AllergySetupDto>>> searchAllergySetup(@RequestBody AllergySetupSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(allergySetupService.searchAllergySetupPage(searchDto));
      } else {
        return responseFactory.getResponse(allergySetupService.searchAllergySetupList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all allergy setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
