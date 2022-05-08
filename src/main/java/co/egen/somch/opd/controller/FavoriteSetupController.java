package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteSetupSearchDto;
import co.egen.somch.opd.dto.FavoriteSetupDto;
import co.egen.somch.opd.service.FavoriteSetupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/favorite-setup", produces = {"application/json"})
@Slf4j
public class FavoriteSetupController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteSetupService favoriteSetupService;

  public FavoriteSetupController(ApiResponseEntityFactory responseFactory, FavoriteSetupService favoriteSetupService) {
    this.responseFactory = responseFactory;
    this.favoriteSetupService = favoriteSetupService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteSetupDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(favoriteSetupService.getFavoriteSetupById(id));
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
  public ResponseEntity<ApiResponse<Page<FavoriteSetupDto>>> searchFavoriteSetup(@RequestBody FavoriteSetupSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(favoriteSetupService.searchFavoriteSetupPage(searchDto));
      } else {
        return responseFactory.getResponse(favoriteSetupService.searchFavoriteSetupList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all allergy setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
