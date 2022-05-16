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

import javax.validation.Valid;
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

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteSetupDto>> save(@Valid @RequestBody FavoriteSetupDto favoriteSetupDto) {
    try {
      return responseFactory.saveResponse(
          "favorite setup save success", favoriteSetupService.saveFavoriteSetup(favoriteSetupDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteSetupDto>> update(@PathVariable("id") String id, @Valid @RequestBody FavoriteSetupDto favoriteSetupDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", favoriteSetupService.updateFavoriteSetupById(id, favoriteSetupDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating favorite setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      favoriteSetupService.disableFavoriteSetup(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in favorite setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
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
      log.error("Error in getting favorite setup info by id {}", e.getMessage());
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
      log.error("Error in getting all favorite setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
