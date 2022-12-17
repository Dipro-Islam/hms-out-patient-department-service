package co.egen.somch.opd.service;

import co.egen.somch.opd.repository.PrescriptionFileUploadRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;

@Service
@AllArgsConstructor
public class PrescriptionFileUploadService {

  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final EntityManager entityManager;
 /* private final FileService fileService;

  public ResponseEntity<ApiResponse<FileInfoDto>> uploadPrescriptionFile(MultipartFile file) {
    return fileService.fileUpload(file, FileCategoryEnum.PatientPrescriptionRelatedFile.toString());
  }*/

}
