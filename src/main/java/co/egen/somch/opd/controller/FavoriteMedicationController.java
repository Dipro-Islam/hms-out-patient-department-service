package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.request_response.FavoriteMedicationRequestResponseDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationDeleteDto;
import co.egen.somch.opd.controller.request_dto.FavoriteMedicationSearchDto;
import co.egen.somch.opd.service.FavoriteMedicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/favorite-medication", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class FavoriteMedicationController {
  private final ApiResponseEntityFactory responseFactory;
  private final FavoriteMedicationService favoriteMedicationService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<FavoriteMedicationRequestResponseDto>> save(@Valid @RequestBody FavoriteMedicationRequestResponseDto favoriteMedicationRequestDto) {
    try {
      return responseFactory.saveResponse("favorite medication save success", favoriteMedicationService.saveFavoriteMedication(favoriteMedicationRequestDto));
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
  public ResponseEntity<ApiResponse<Page<FavoriteMedicationRequestResponseDto>>> searchFavoriteMedication(@RequestBody FavoriteMedicationSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(favoriteMedicationService.searchFavoriteMedicationPage(searchDto));
      } else {
        return responseFactory.getResponse(favoriteMedicationService.searchFavoriteMedicationList(searchDto));
      }
    } catch (Exception e) {
      log.error("Error in getting all favorite medication {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/delete")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@RequestBody FavoriteMedicationDeleteDto deleteDto) {
    try {
      if (Objects.nonNull(deleteDto.getMedicationId())) {
        favoriteMedicationService.deleteFavoriteMedication(deleteDto.getMedicationId());
      } else if (Objects.nonNull(deleteDto.getDoseId())) {
        favoriteMedicationService.deleteFavoriteDose(deleteDto.getDoseId());
      } else if (Objects.nonNull(deleteDto.getReferenceId())) {
        favoriteMedicationService.deleteFavoriteMedicationAndDose(deleteDto.getReferenceId());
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
}
