package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.FavoriteTherapyDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteTherapySearchDto;
import co.egen.somch.opd.service.FavoriteTherapyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;


@RestController
@RequestMapping(path = "/favorite-therapy", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class FavoriteTherapyController {

  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteTherapyService favoriteTherapyService;

  @PostMapping()
  public ResponseEntity<ApiResponse<FavoriteTherapyDto>> save(
    @Valid @RequestBody FavoriteTherapyDto favoriteTherapyRequestDto) {
    try {
      return responseFactory.saveResponse("favorite medication save success",
        favoriteTherapyService.save(favoriteTherapyRequestDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save favorite medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping()
  public ResponseEntity<ApiResponse<Object>> delete(@RequestParam("id") String id) {
    try {
      if (Objects.nonNull(id)) {
        favoriteTherapyService.delete(id);
      }
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  public ResponseEntity<ApiResponse<Page<FavoriteTherapyDto>>> searchFavoriteMedication(
    @RequestBody FavoriteTherapySearchDto favoriteTherapySearchDto) {

      if (Objects.nonNull(favoriteTherapySearchDto.getPage())) {
        return responseFactory.getResponse(favoriteTherapyService.searchFavoriteTherapyPage(favoriteTherapySearchDto));
      } else {
        throw new UserInformException("no page number");
      }
  }

}
