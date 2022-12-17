package co.egen.somch.opd.controller;

import co.egen.somch.common.model.ApiResponseEntityFactory;
import co.egen.somch.opd.service.PrescriptionFileUploadService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/prescription-file-upload")
@RequiredArgsConstructor
@Slf4j
public class PrescriptionFileUploadController {

  private final ApiResponseEntityFactory responseFactory;
  private final PrescriptionFileUploadService prescriptionFileUploadService;


  /*@PostMapping("/profile-image")
  public ResponseEntity<ApiResponse<FileInfoDto>> savePatientProfileImage(@RequestPart(value = "file") MultipartFile file) {
    try {
      ResponseEntity<ApiResponse<FileInfoDto>> t= prescriptionFileUploadService.uploadPrescriptionFile(file);
      t.getBody().getData().setFileRootPath(null);
      t.getBody().getData().setFileRelativePath(null);
      return t;
    } catch (Exception e) {
      log.error("Error in patient registration {}", e.getMessage());
      return responseFactory.errorResponse();
    }
  }*/

}
