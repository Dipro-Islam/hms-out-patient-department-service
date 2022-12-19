package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionFileUploadDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionFileUpload;
import co.egen.somch.opd.entity.PrescriptionProcedure;
import co.egen.somch.opd.repository.PrescriptionFileUploadRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionProcedureTransform.mapPrescriptionProcedureList;

@Service
@AllArgsConstructor
public class PrescriptionFileUploadService {

  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final EntityManager entityManager;

  public void saveFileUpload(Prescription prescription, List<PrescriptionFileUploadDto> prescriptionFileUploadDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionFileUploadDtoList)) {
      var prescriptionFileUploadList = prescriptionFileUploadDtoList.stream()
        .map(prescriptionFileUploadDto -> mapPrescriptionFileUpload(prescription, prescriptionFileUploadDto))
        .collect(Collectors.toList());
      prescriptionFileUploadRepository.saveAll(prescriptionFileUploadList);
    }
  }

  public static PrescriptionFileUpload mapPrescriptionFileUpload(Prescription prescription, PrescriptionFileUploadDto prescriptionFileUploadDto) {

    PrescriptionFileUpload prescriptionFileUpload = PrescriptionFileUpload.builder()
      .id(prescription.getId())
      .docId(prescriptionFileUploadDto.getDocId())
      .docName(prescriptionFileUploadDto.getDocName())
      .build();
    prescriptionFileUpload.setEnabled(prescriptionFileUploadDto.getEnabled());
    return prescriptionFileUpload;
  }

}
