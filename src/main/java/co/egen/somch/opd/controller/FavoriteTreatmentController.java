package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.FavoriteTreatmentDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteTreatmentSearchDto;
import co.egen.somch.opd.service.FavoriteTreatmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/favorite-treatment", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class FavoriteTreatmentController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteTreatmentService favoriteTreatmentService;

  @PostMapping()
  public ResponseEntity<ApiResponse<FavoriteTreatmentDto>> save(
    @Valid @RequestBody FavoriteTreatmentDto favoriteTreatmentRequestDto) {
    try {
      return responseFactory.saveResponse("favorite medication save success",
        favoriteTreatmentService.save(favoriteTreatmentRequestDto));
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
        favoriteTreatmentService.delete(id);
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
  public ResponseEntity<ApiResponse<Page<FavoriteTreatmentDto>>> searchFavoriteMedication(
    @RequestBody FavoriteTreatmentSearchDto favoriteTreatmentSearchDto) {
    try {
      if (Objects.nonNull(favoriteTreatmentSearchDto.getPage())) {
        return responseFactory.getResponse(favoriteTreatmentService.searchFavoriteTreatmentPage(favoriteTreatmentSearchDto));
      } else {
        return responseFactory.getResponse(favoriteTreatmentService.searchFavoriteTreatmentPage(favoriteTreatmentSearchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all favorite medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }


}
