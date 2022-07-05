package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.common.dto.opd_service.FavoriteDto;
import co.egen.somch.opd.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/favorite", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class FavoriteController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteService favoriteService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteDto>> save(@Valid @RequestBody FavoriteDto favoriteDto) {
    try {
      return responseFactory.saveResponse("favorite save success", favoriteService.saveFavorite(favoriteDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/byEnumKeyList")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<List<FavoriteByLookupEnumResponse<FavoriteDto>>>> searchLookupDetailByEnumKeyList(
      @RequestBody FavoriteSearchDto searchDto) {
    try {
      return responseFactory.getResponse(favoriteService.getFavoriteListByEnumKeyListAndSearch(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in search favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<FavoriteDto>>> searchFavorite(@RequestBody FavoriteSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(favoriteService.searchFavoritePage(searchDto));
      } else {
        return responseFactory.getResponse(favoriteService.searchFavoriteList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      favoriteService.disableFavorite(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
