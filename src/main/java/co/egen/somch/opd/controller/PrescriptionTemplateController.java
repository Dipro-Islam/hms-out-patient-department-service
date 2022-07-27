package co.egen.somch.opd.controller;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDto;
import co.egen.somch.common.exception.NotFoundException;
import co.egen.somch.common.model.ApiResponse;
import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.controller.request_dto.PrescriptionTemplateSearchDto;
import co.egen.somch.opd.service.PrescriptionTemplateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Objects;

@RestController
@RequestMapping(path = "/prescription-template", produces = {"application/json"})
@RequiredArgsConstructor
@Slf4j
public class PrescriptionTemplateController {
  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionTemplateService prescriptionTemplateService;

  @PostMapping()
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionTemplateDto>> save(@Valid @RequestBody PrescriptionTemplateDto prescriptionTemplateDto) {
    try {
      return responseFactory.saveResponse(
          "prescription template save success", prescriptionTemplateService.savePrescriptionTemplate(prescriptionTemplateDto));
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in save prescription template {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PutMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionTemplateDto>> update(@PathVariable("id") String id, @Valid @RequestBody PrescriptionTemplateDto prescriptionTemplateDto) {
    try {
      return responseFactory.updateResponse("Successfully Updated", prescriptionTemplateService.updatePrescriptionTemplateById(id, prescriptionTemplateDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      e.printStackTrace();
      log.error("Error in updating prescription template {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @DeleteMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Object>> delete(@PathVariable("id") String id) {
    try {
      prescriptionTemplateService.disablePrescriptionTemplate(id);
      return responseFactory.deleteResponse();
    } catch (NotFoundException e) {
      log.error("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in prescription template {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @GetMapping("/{id}")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionTemplateDto>> getById(@PathVariable("id") String id) {
    try {
      return responseFactory.getResponse(prescriptionTemplateService.getPrescriptionTemplateById(id));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription template by id {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/search")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<Page<PrescriptionTemplateDto>>> searchPrescriptionTemplate(@RequestBody PrescriptionTemplateSearchDto searchDto) {
    try {
      if (Objects.nonNull(searchDto.getPage())) {
        return responseFactory.getResponse(prescriptionTemplateService.searchPrescriptionTemplatePage(searchDto));
      } else {
        return responseFactory.getResponse(prescriptionTemplateService.searchPrescriptionTemplateList(searchDto));
      }

    } catch (Exception e) {
      log.error("Error in getting all prescription template {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }

  @PostMapping("/findOne")
  @PreAuthorize("hasAnyRole('system-admin')")
  public ResponseEntity<ApiResponse<PrescriptionTemplateDto>> getOnePrescriptionTemplate(@RequestBody PrescriptionTemplateSearchDto searchDto) {
    try {
      return responseFactory.getResponse(prescriptionTemplateService.getOnePrescriptionTemplate(searchDto));
    } catch (NotFoundException e) {
      log.warn("{}", e.getMessage());
      return responseFactory.notFound(e.getMessage());
    } catch (Exception e) {
      log.error("Error in getting prescription template {}", e.getMessage());
      return responseFactory.errorResponse("Error");
    }
  }
}
