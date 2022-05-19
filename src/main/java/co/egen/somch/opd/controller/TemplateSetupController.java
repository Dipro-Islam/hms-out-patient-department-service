package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TemplateSetupSearchDto;
import co.egen.somch.opd.dto.TemplateSetupDto;
import co.egen.somch.opd.service.TemplateSetupService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/template-setup", produces = {"application/json"})
@Slf4j
public class TemplateSetupController {
  private final ApiResponseEntityFactory responseFactory;
  private final TemplateSetupService templateSetupService;

  public TemplateSetupController(ApiResponseEntityFactory responseFactory, TemplateSetupService templateSetupService) {
    this.responseFactory = responseFactory;
    this.templateSetupService = templateSetupService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDto>> save(@Valid @RequestBody TemplateSetupDto templateSetupDto) {
    try {
      return responseFactory.saveResponse(
          "template setup save success", templateSetupService.saveTemplateSetup(templateSetupDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save template setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDto>> update(@PathVariable("id") String id, @Valid @RequestBody TemplateSetupDto templateSetupDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", templateSetupService.updateTemplateSetupById(id, templateSetupDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating template setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      templateSetupService.disableTemplateSetup(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in template setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(templateSetupService.getTemplateSetupById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting template setup by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<TemplateSetupDto>>> searchTemplateSetup(@RequestBody TemplateSetupSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(templateSetupService.searchTemplateSetupPage(searchDto));
      } else {
        return responseFactory.getResponse(templateSetupService.searchTemplateSetupList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all template setup {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
