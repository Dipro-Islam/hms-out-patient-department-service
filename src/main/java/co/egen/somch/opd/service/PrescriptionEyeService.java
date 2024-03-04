package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionEyeDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.entity.QPrescription;
import co.egen.somch.opd.entity.QPrescriptionEye;
import co.egen.somch.opd.repository.PrescriptionEyeRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionDentalFindingTransform.mapPrescriptionDentalFinding;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEye;
import static co.egen.somch.opd.service.transform.PrescriptionEyeTransform.mapPrescriptionEyeDto;

@Service
@AllArgsConstructor
public class PrescriptionEyeService {

  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final PrescriptionEyeRepository prescriptionEyeRepository;

  @org.springframework.transaction.annotation.Transactional
  public PrescriptionEye savePrescriptionEye(PrescriptionEye prescriptionEye) {
    if (Objects.isNull(prescriptionEye.getPrescription())) {
      throw new UserInformException("Prescription id is not present in Prescription Eye");
    }
    if (Objects.isNull(prescriptionEye)) {
      throw new UserInformException("Prescription Eye is empty");
    }
    return prescriptionEyeRepository.save(prescriptionEye);
  }

  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionEye(Prescription prescription, PrescriptionEyeDto prescriptionEyeDto) {
    if (Objects.nonNull(prescription) && (Objects.nonNull(prescriptionEyeDto))) {
      PrescriptionEye prescriptionEye = mapPrescriptionEye(prescriptionEyeDto);
      prescriptionEye.setPrescription(prescription);
      prescriptionEyeRepository.save(prescriptionEye);
    }
  }

  public PrescriptionEyeDto getPrescriptionEyeById(String prescriptionId) {
    final QPrescriptionEye pe = QPrescriptionEye.prescriptionEye;
    final QPrescription p = new QPrescription("p");
    final JPAQuery<PrescriptionEye> query = new JPAQuery<>(entityManager);
    var prescriptionEye = query.from(pe)
      .leftJoin(pe.prescription, p)
      .where(pe.enabled.eq(true)
        .and(pe.prescriptionId.eq(prescriptionId)))
      .fetchFirst();
    if (Objects.isNull(prescriptionEye)) {
      return null;
    }
    return mapPrescriptionEyeDto(prescriptionEye);
  }

}
