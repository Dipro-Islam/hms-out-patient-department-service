package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionFileUploadDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionFileUpload;
import co.egen.somch.opd.entity.QPrescriptionFileUpload;
import co.egen.somch.opd.repository.PrescriptionFileUploadRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PrescriptionFileUploadService {

  private final PrescriptionFileUploadRepository prescriptionFileUploadRepository;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionFileUpload> saveFileUpload(List<PrescriptionFileUpload> prescriptionFileUploadList) {
    prescriptionFileUploadList.forEach(e -> {
      if (Objects.isNull(e.getPrescription()) || Objects.isNull(e.getPrescription().getId())) {
        throw new UserInformException("Prescription id is not present in Prescription File upload");
      }
    });
    if (!CollectionUtils.isEmpty(prescriptionFileUploadList)) {
      return prescriptionFileUploadRepository.saveAll(prescriptionFileUploadList);
    } else {
      throw new UserInformException("Prescription File Upload List is empty");
    }
  }

  public static PrescriptionFileUpload mapPrescriptionFileUpload(Prescription prescription, PrescriptionFileUploadDto prescriptionFileUploadDto) {
    PrescriptionFileUpload prescriptionFileUpload = PrescriptionFileUpload.builder()
      .id(prescriptionFileUploadDto.getId())
      .docId(prescriptionFileUploadDto.getDocId())
      .docName(prescriptionFileUploadDto.getDocName())
      .prescription(new Prescription(prescription.getId()))
      .prescriptionId(prescription.getId())
      .patientRegId(prescription.getPatientRegId())
      .patientId(prescription.getPatientId())
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .build();
    prescriptionFileUpload.setEnabled(prescriptionFileUploadDto.getEnabled());
    return prescriptionFileUpload;
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionFileUploadByPrescriptionId(Prescription prescription, List<PrescriptionFileUploadDto> prescriptionFileUploadDtoList) {
    if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionFileUploadDtoList)) {
      List<PrescriptionFileUpload> prescriptionFileUploadList = prescriptionFileUploadDtoList.stream()
        .map(prescriptionFileUploadDto -> mapPrescriptionFileUpload(prescription, prescriptionFileUploadDto))
        .collect(Collectors.toList());
      prescriptionFileUploadRepository.saveAll(prescriptionFileUploadList);
    }
  }

  public List<PrescriptionFileUploadDto> prescriptionFileUploadDtoListByPrescriptionId(String prescriptionId) {
    List<PrescriptionFileUpload> prescriptionFileUploadList = getPrescriptionFileUploadList(prescriptionId);
    if (!CollectionUtils.isEmpty(prescriptionFileUploadList)) {
      return prescriptionFileUploadList.stream().map(e -> toPrescriptionFileUploadDto(e))
        .collect(Collectors.toList());
    }
    return Collections.EMPTY_LIST;
  }

  public static PrescriptionFileUploadDto toPrescriptionFileUploadDto(PrescriptionFileUpload prescriptionFileUpload) {
    PrescriptionFileUploadDto prescriptionFileUploadDto = PrescriptionFileUploadDto.builder()
      .id(prescriptionFileUpload.getId())
      .docId(prescriptionFileUpload.getDocId())
      .docName(prescriptionFileUpload.getDocName())
      .prescriptionId(prescriptionFileUpload.getDocName())
      .prescriptionNcId(prescriptionFileUpload.getDocName())
      .patientRegId(prescriptionFileUpload.getPatientRegId())
      .patientId(prescriptionFileUpload.getPatientId())
      .build();
    prescriptionFileUploadDto.setEnabled(prescriptionFileUpload.getEnabled());
    return prescriptionFileUploadDto;
  }

  private List<PrescriptionFileUpload> getPrescriptionFileUploadList(String prescriptionId) {
    final QPrescriptionFileUpload qPrescriptionFileUpload = QPrescriptionFileUpload.prescriptionFileUpload;
    final JPAQuery<PrescriptionFileUpload> query = new JPAQuery<>(entityManager);
    return query.from(qPrescriptionFileUpload)
      .where(qPrescriptionFileUpload.enabled.eq(true)
        .and(qPrescriptionFileUpload.prescriptionId.eq(prescriptionId)))
      .fetch();
  }

}
