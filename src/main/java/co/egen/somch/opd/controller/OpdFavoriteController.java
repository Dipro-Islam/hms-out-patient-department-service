package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.OpdFavoriteDto;
import co.egen.somch.common.exception.BadRequestHandler;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteSearchDto;
import co.egen.somch.opd.controller.response_dto.FavoriteByLookupEnumResponse;
import co.egen.somch.opd.service.OpdFavoriteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping(path = "/opd-favorite")
@RequiredArgsConstructor
@Slf4j
public class OpdFavoriteController extends BadRequestHandler {
  private final ApiResponseEntityFactory responseFactory;
  private final OpdFavoriteService opdFavoriteService;

  @PostMapping()
  public ResponseEntity<ApiResponse<OpdFavoriteDto>> save(@Valid @RequestBody OpdFavoriteDto favoriteDto) {
    try {
      return responseFactory.saveResponse("favorite save success", opdFavoriteService.saveFavorite(favoriteDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
  // ###use_pagination
  @PostMapping("/byEnumKeyList")
  public ResponseEntity<ApiResponse<List<FavoriteByLookupEnumResponse<OpdFavoriteDto>>>> searchLookupDetailByEnumKeyList(
      @RequestBody FavoriteSearchDto searchDto) {
    try {
      return responseFactory.getResponse(opdFavoriteService.getFavoriteListByEnumKeyListAndSearch(searchDto));
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in search favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
  // ###use_pagination
  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<OpdFavoriteDto>>> searchFavorite(@RequestBody FavoriteSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(opdFavoriteService.searchFavoritePage(searchDto));
      } else {
        return responseFactory.getResponse(opdFavoriteService.searchFavoriteList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all favorite {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      opdFavoriteService.disableFavorite(id);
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
