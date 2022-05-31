package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TemplateSetupMedicineSearchDto;
import co.egen.somch.opd.dto.TemplateSetupMedicineDto;
import co.egen.somch.opd.service.TemplateSetupMedicineService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/template-setup-medicine", produces = {"application/json"})
@Slf4j
public class TemplateSetupMedicineController {
  private final ApiResponseEntityFactory responseFactory;
  private final TemplateSetupMedicineService templateSetupMedicineService;

  public TemplateSetupMedicineController(ApiResponseEntityFactory responseFactory, TemplateSetupMedicineService templateSetupMedicineService) {
    this.responseFactory = responseFactory;
    this.templateSetupMedicineService = templateSetupMedicineService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupMedicineDto>> save(@Valid @RequestBody TemplateSetupMedicineDto templateSetupMedicineDto) {
    try {
      return responseFactory.saveResponse(
          "template setup medicine save success", templateSetupMedicineService.saveTemplateSetupMedicine(templateSetupMedicineDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save template setup medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupMedicineDto>> update(@PathVariable("id") String id, @Valid @RequestBody TemplateSetupMedicineDto templateSetupMedicineDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", templateSetupMedicineService.updateTemplateSetupMedicineById(id, templateSetupMedicineDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating template setup medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      templateSetupMedicineService.disableTemplateSetupMedicine(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in template setup medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupMedicineDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(templateSetupMedicineService.getTemplateSetupMedicineById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting template setup medicine by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<TemplateSetupMedicineDto>>> searchTemplateSetupMedicine(@RequestBody TemplateSetupMedicineSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(templateSetupMedicineService.searchTemplateSetupMedicinePage(searchDto));
      } else {
        return responseFactory.getResponse(templateSetupMedicineService.searchTemplateSetupMedicineList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all template setup medicine {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
