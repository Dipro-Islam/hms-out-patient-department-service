package co.egen.somch.opd.controller;

import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.TemplateSetupDetailSearchDto;
import co.egen.somch.opd.dto.TemplateSetupDetailDto;
import co.egen.somch.opd.service.TemplateSetupDetailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/template-setup-detail", produces = {"application/json"})
@Slf4j
public class TemplateSetupDetailController {
  private final ApiResponseEntityFactory responseFactory;
  private final TemplateSetupDetailService templateSetupDetailService;


  public TemplateSetupDetailController(ApiResponseEntityFactory responseFactory, TemplateSetupDetailService templateSetupDetailService) {
    this.responseFactory = responseFactory;
    this.templateSetupDetailService = templateSetupDetailService;
  }

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDetailDto>> save(@Valid @RequestBody TemplateSetupDetailDto templateSetupDetailDto) {
    try {
      return responseFactory.saveResponse(
          "template setup detail save success", templateSetupDetailService.saveTemplateSetupDetail(templateSetupDetailDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save template setup detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDetailDto>> update(@PathVariable("id") String id, @Valid @RequestBody TemplateSetupDetailDto templateSetupDetailDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", templateSetupDetailService.updateTemplateSetupDetailById(id, templateSetupDetailDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating template setup detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      templateSetupDetailService.disableTemplateSetupDetail(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in template setup detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<TemplateSetupDetailDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(templateSetupDetailService.getTemplateSetupDetailById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting template setup detail by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<TemplateSetupDetailDto>>> searchTemplateSetup(@RequestBody TemplateSetupDetailSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(templateSetupDetailService.searchTemplateSetupDetailPage(searchDto));
      } else {
        return responseFactory.getResponse(templateSetupDetailService.searchTemplateSetupDetailList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all template setup detail {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
