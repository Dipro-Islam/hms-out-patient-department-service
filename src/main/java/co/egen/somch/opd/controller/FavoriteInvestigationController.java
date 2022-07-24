package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.FavoriteInvestigationDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteInvestigationSearchDto;
import co.egen.somch.opd.service.FavoriteInvestigationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/favorite-investigation", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class FavoriteInvestigationController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteInvestigationService favoriteInvestigationService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteInvestigationDto>> save(@Valid @RequestBody FavoriteInvestigationDto favoriteInvestigationDto) {
    try {
      return responseFactory.saveResponse("favorite investigation save success", favoriteInvestigationService.saveFavoriteInvestigation(favoriteInvestigationDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite investigation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<FavoriteInvestigationDto>>> searchFavorite(@RequestBody FavoriteInvestigationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(favoriteInvestigationService.searchFavoriteInvestigationPage(searchDto));
      } else {
        return responseFactory.getResponse(favoriteInvestigationService.searchFavoriteInvestigationList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all favorite investigation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      favoriteInvestigationService.disableFavoriteInvestigation(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in favorite investigation {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
