package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateDiagnosis;
import co.egen.somch.opd.entity.QPrescriptionTemplateDiagnosis;
import co.egen.somch.opd.repository.PrescriptionTemplateDiagnosisRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateDiagnosisTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDiagnosisService {
  private final PrescriptionTemplateDiagnosisRepository prescriptionTemplateDiagnosisRepository;
  private final EntityManager entityManager;

  public void savePrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoList){
    if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisDtoList)) {
      prescriptionTemplateDiagnosisRepository.saveAll(mapPrescriptionTemplateDiagnosisList(prescriptionTemplate, prescriptionTemplateDiagnosisDtoList));
    }
  }

  public List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList = getPrescriptionTemplateDiagnosisList(prescriptionTemplateId);
    if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisList)) {
      return mapPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisList);
    }
    return Collections.EMPTY_LIST;
  }

  public void updatePrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDiagnosisDto> requestedPrescriptionTemplateDiagnosisDtoList){
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateDiagnosisDtoList)) {
      List<PrescriptionTemplateDiagnosisDto> fetchedPrescriptionTemplateDiagnosisDtoList = prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(prescriptionTemplate.getId());
      List<PrescriptionTemplateDiagnosisDto> deletedPrescriptionTemplateDiagnosisDtoList = fetchedPrescriptionTemplateDiagnosisDtoList.stream()
              .filter(request -> !requestedPrescriptionTemplateDiagnosisDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionTemplateDiagnosis> deletedPrescriptionTemplateDiagnosisList = deletedPrescriptionTemplateDiagnosisDtoList.stream().map(
              prescriptionTemplateDiagnosisDto -> {
                PrescriptionTemplateDiagnosis prescriptionTemplateDiagnosis = mapPrescriptionTemplateDiagnosis(prescriptionTemplate, prescriptionTemplateDiagnosisDto);
                prescriptionTemplateDiagnosis.setEnabled(false);
                return prescriptionTemplateDiagnosis;
              }).collect(Collectors.toList());

      List<PrescriptionTemplateDiagnosis> requestedPrescriptionTemplateDiagnosisList = requestedPrescriptionTemplateDiagnosisDtoList.stream()
              .map(prescriptionTemplateDiagnosisDto -> mapPrescriptionTemplateDiagnosis(prescriptionTemplate, prescriptionTemplateDiagnosisDto))
              .collect(Collectors.toList());
      List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList = Stream.concat(
              deletedPrescriptionTemplateDiagnosisList.stream(),
              requestedPrescriptionTemplateDiagnosisList.stream()).collect(Collectors.toList());

      prescriptionTemplateDiagnosisRepository.saveAll(prescriptionTemplateDiagnosisList);
    }
  }

  private List<PrescriptionTemplateDiagnosis> getPrescriptionTemplateDiagnosisList(String prescriptionTemplateId) {
    final QPrescriptionTemplateDiagnosis pdia = QPrescriptionTemplateDiagnosis.prescriptionTemplateDiagnosis;
    final JPAQuery<PrescriptionTemplateDiagnosis> diagnosisQuery = new JPAQuery<>(entityManager);
    return diagnosisQuery.from(pdia)
        .where(pdia.enabled.eq(true)
            .and(pdia.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
