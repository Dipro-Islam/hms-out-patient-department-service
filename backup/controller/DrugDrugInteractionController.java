package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.DrugDrugInteractionSearchDto;
import co.egen.somch.opd.dto.DrugDrugInteractionDto;
import co.egen.somch.opd.service.DrugDrugInteractionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/drug-drug", produces = {"application/json"})
@Slf4j
public class DrugDrugInteractionController {
  private final ApiResponseEntityFactory responseFactory;
  private final DrugDrugInteractionService drugDrugInteractionService;

  public DrugDrugInteractionController(ApiResponseEntityFactory responseFactory, DrugDrugInteractionService drugDrugInteractionService) {
    this.responseFactory = responseFactory;
    this.drugDrugInteractionService = drugDrugInteractionService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<DrugDrugInteractionDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(drugDrugInteractionService.getDrugDrugInteractionById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting drug drug interaction by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<DrugDrugInteractionDto>>> searchDrugDrugInteraction(@RequestBody DrugDrugInteractionSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(drugDrugInteractionService.searchDrugDrugInteractionPage(searchDto));
      } else {
        return responseFactory.getResponse(drugDrugInteractionService.searchDrugDrugInteractionList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all drug drug interaction {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
