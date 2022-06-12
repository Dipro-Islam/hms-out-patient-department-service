package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.dto.FavoriteMedicationDoseDto;
import co.egen.somch.opd.service.FavoriteMedicationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping(path = "/favorite-medication", produces = {"application/json"})
@Slf4j
public class FavoriteMedicationController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteMedicationService favoriteMedicationService;

  public FavoriteMedicationController(ApiResponseEntityFactory responseFactory, FavoriteMedicationService favoriteMedicationService) {
    this.responseFactory = responseFactory;
    this.favoriteMedicationService = favoriteMedicationService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteMedicationRequestResponseDto>> save(@Valid @RequestBody FavoriteMedicationRequestResponseDto favoriteMedicationRequestResponseDto) {
    try {
      return responseFactory.saveResponse("favorite medication save success", favoriteMedicationService.saveFavoriteMedication(favoriteMedicationRequestResponseDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<FavoriteMedicationDoseDto>>> searchFavorite(@RequestBody FavoriteMedicationSearchDto searchDto) {
    try {
      return responseFactory.getResponse(favoriteMedicationService.searchFavoriteMedicationList(searchDto));
    } catch (Exception e) {
      log.error("Error in getting all favorite medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
