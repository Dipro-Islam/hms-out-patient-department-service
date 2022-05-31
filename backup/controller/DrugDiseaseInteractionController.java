package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.DrugDiseaseInteractionSearchDto;
import co.egen.somch.opd.dto.DrugDiseaseInteractionDto;
import co.egen.somch.opd.service.DrugDiseaseInteractionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/drug-disease", produces = {"application/json"})
@Slf4j
public class DrugDiseaseInteractionController {
  private final ApiResponseEntityFactory responseFactory;
  private final DrugDiseaseInteractionService drugDiseaseInteractionService;

  public DrugDiseaseInteractionController(ApiResponseEntityFactory responseFactory, DrugDiseaseInteractionService drugDiseaseInteractionService) {
    this.responseFactory = responseFactory;
    this.drugDiseaseInteractionService = drugDiseaseInteractionService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<DrugDiseaseInteractionDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(drugDiseaseInteractionService.getDrugDiseaseInteractionById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting drug disease interaction by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<DrugDiseaseInteractionDto>>> searchDrugDiseaseInteraction(@RequestBody DrugDiseaseInteractionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(drugDiseaseInteractionService.searchDrugDiseaseInteractionPage(searchDto));
      } else {
        return responseFactory.getResponse(drugDiseaseInteractionService.searchDrugDiseaseInteractionList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all drug disease interaction {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
