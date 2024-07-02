package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDentalFindingDto;
import co.egen.somch.common.exception.UserInformException;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFinding;
import co.egen.somch.opd.entity.PrescriptionTemplateDentalFindingDetail;
import co.egen.somch.opd.entity.QPrescriptionTemplateDentalFinding;
import co.egen.somch.opd.repository.PrescriptionTemplateDentalFindingRepository;
import co.egen.somch.opd.service.transform.PrescriptionTemplateDentalFindingTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateDentalFindingDetailTransform.mapPrescriptionTemplateDentalFindingDetailDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDentalFindingTransform.mapPrescriptionTemplateDentalFindingDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDentalFindingService {

  private final PrescriptionTemplateDentalFindingRepository prescriptionTemplateDentalFindingRepository;
  private final PrescriptionTemplateDentalFindingDetailService prescriptionTemplateDentalFindingDetailService;
  private final EntityManager entityManager;

  @org.springframework.transaction.annotation.Transactional
  public List<PrescriptionTemplateDentalFinding> savePrescriptionTemplateDentalFinding(List<PrescriptionTemplateDentalFinding> prescriptionTemplateDentalFindingList) {
    if (!CollectionUtils.isEmpty(prescriptionTemplateDentalFindingList)) {
      prescriptionTemplateDentalFindingList.forEach(prescriptionTemplateDentalFinding -> {
        if (Objects.isNull(prescriptionTemplateDentalFinding.getPrescriptionTemplate()) ||
          Objects.isNull(prescriptionTemplateDentalFinding.getPrescriptionTemplate().getId())) {
          throw new UserInformException("Prescription Template id is not present in Prescription Dental Finding");
        }
        PrescriptionTemplateDentalFinding prescriptionTemplateDentalFindingSaved = prescriptionTemplateDentalFindingRepository.save(prescriptionTemplateDentalFinding);
        //todo empty check
        if (!CollectionUtils.isEmpty(prescriptionTemplateDentalFinding.getPrescriptionTemplateDentalFindingDetailList())) {
          List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailListSaved = prescriptionTemplateDentalFindingDetailService.savePrescriptionTemplateDentalFindingDetail(
            prescriptionTemplateDentalFindingSaved, prescriptionTemplateDentalFinding.getPrescriptionTemplateDentalFindingDetailList());
          prescriptionTemplateDentalFinding.setPrescriptionTemplateDentalFindingDetailList(prescriptionTemplateDentalFindingDetailListSaved);
        }
      });
    } else {
      throw new UserInformException("Prescription Template Dental Finding List is empty");
    }
    return prescriptionTemplateDentalFindingList;
  }

  /*    public void updatePrescriptionDentalFinding(Prescription prescription, List<PrescriptionDentalFindingDto> prescriptionDentalFindingDtoList) {
          if (Objects.nonNull(prescription) && !CollectionUtils.isEmpty(prescriptionDentalFindingDtoList)) {
              List<PrescriptionDentalFinding> prescriptionDentalFindingList = prescriptionDentalFindingDtoList.stream()
                      .map(prescriptionDentalFindingDto -> mapPrescriptionDentalFinding(prescription, prescriptionDentalFindingDto))
                      .collect(Collectors.toList());
              prescriptionTemplateDentalFindingRepository.saveAll(prescriptionDentalFindingList);
          }
      }*/
  @org.springframework.transaction.annotation.Transactional
  public void updatePrescriptionTemplateDentalFinding(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoList) {
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(prescriptionTemplateDentalFindingDtoList)) {
      prescriptionTemplateDentalFindingDtoList.forEach(e -> {
        PrescriptionTemplateDentalFinding prescriptionTemplateDentalFinding = PrescriptionTemplateDentalFindingTransform.toPrescriptionTemplateDentalFinding(e);
        prescriptionTemplateDentalFinding.setPrescriptionTemplate(prescriptionTemplate);
        prescriptionTemplateDentalFinding.setPrescriptionTemplateId(prescriptionTemplate.getId());

        PrescriptionTemplateDentalFinding prescriptionTemplateDentalFindingFromDb = prescriptionTemplateDentalFindingRepository.save(prescriptionTemplateDentalFinding);
        prescriptionTemplateDentalFindingDetailService.updatePrescriptionTemplateDentalFindingDetail(
          prescriptionTemplateDentalFindingFromDb, e.getPrescriptionTemplateDentalFindingDetailDtoList());
      });
    }
  }

  public List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoListByPrescriptionId(String prescriptionTemplateId) {
    final QPrescriptionTemplateDentalFinding qPrescriptionTemplateDentalFinding = QPrescriptionTemplateDentalFinding.prescriptionTemplateDentalFinding;
    final JPAQuery<PrescriptionTemplateDentalFinding> query = new JPAQuery<>(entityManager);
    var prescriptionTemplateDentalFindingList = query.from(qPrescriptionTemplateDentalFinding)
      .where(qPrescriptionTemplateDentalFinding.enabled.eq(true)
        .and(qPrescriptionTemplateDentalFinding.prescriptionTemplateId.eq(prescriptionTemplateId)))
      .fetch();
    if (!CollectionUtils.isEmpty(prescriptionTemplateDentalFindingList)) {
      List<PrescriptionTemplateDentalFindingDto> prescriptionTemplateDentalFindingDtoList = mapPrescriptionTemplateDentalFindingDtoList(prescriptionTemplateDentalFindingList);
      for (PrescriptionTemplateDentalFindingDto prescriptionTemplateDentalFindingDto : prescriptionTemplateDentalFindingDtoList) {
        List<PrescriptionTemplateDentalFindingDetail> prescriptionTemplateDentalFindingDetailList = prescriptionTemplateDentalFindingDetailService
          .prescriptionTemplateDentalFindingDetailListByPrescriptionTemplateDentalFindingId(prescriptionTemplateDentalFindingDto.getId());
        prescriptionTemplateDentalFindingDto.setPrescriptionTemplateDentalFindingDetailDtoList(mapPrescriptionTemplateDentalFindingDetailDtoList(prescriptionTemplateDentalFindingDetailList));
      }
      return prescriptionTemplateDentalFindingDtoList;
    }
    return Collections.EMPTY_LIST;
  }
}
