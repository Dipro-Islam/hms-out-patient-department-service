package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.ItemTypeSearchDto;
import co.egen.somch.opd.dto.ItemTypeDto;
import co.egen.somch.opd.service.ItemTypeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

@RestController
@RequestMapping(path = "/item-type", produces = {"application/json"})
@Slf4j
public class ItemTypeController {
  private final ApiResponseEntityFactory responseFactory;
  private final ItemTypeService itemTypeService;

  public ItemTypeController(ApiResponseEntityFactory responseFactory, ItemTypeService itemTypeService) {
    this.responseFactory = responseFactory;
    this.itemTypeService = itemTypeService;
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<ItemTypeDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(itemTypeService.getItemTypeById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting item type by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<ItemTypeDto>>> searchItemType(@RequestBody ItemTypeSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(itemTypeService.searchItemTypePage(searchDto));
      } else {
        return responseFactory.getResponse(itemTypeService.searchItemTypeList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all item type {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
