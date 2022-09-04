package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateInvestigation;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.QPrescriptionTemplateProcedure;
import co.egen.somch.opd.repository.PrescriptionTemplateProcedureRepository;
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

import static co.egen.somch.opd.service.transform.PrescriptionTemplateInvestigationTransform.mapPrescriptionTemplateInvestigation;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateProcedureService {
  private final PrescriptionTemplateProcedureRepository prescriptionTemplateProcedureRepository;
  private final EntityManager entityManager;

  public void savePrescriptionTemplateProcedure(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoList){
    if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureDtoList)) {
      prescriptionTemplateProcedureRepository.saveAll(mapPrescriptionTemplateProcedureList(prescriptionTemplate, prescriptionTemplateProcedureDtoList));
    }
  }

  public List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList = getPrescriptionTemplateProcedureList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureList)) {
      return mapPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureList);
    }
    return Collections.EMPTY_LIST;
  }

  public void updatePrescriptionTemplateProcedure(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateProcedureDto> requestedPrescriptionTemplateProcedureDtoList){
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateProcedureDtoList)) {
      List<PrescriptionTemplateProcedureDto> fetchedPrescriptionTemplateProcedureDtoList = prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(prescriptionTemplate.getId());
      List<PrescriptionTemplateProcedureDto> deletedPrescriptionTemplateProcedureDtoList = fetchedPrescriptionTemplateProcedureDtoList.stream()
              .filter(request -> !requestedPrescriptionTemplateProcedureDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionTemplateProcedure> deletedPrescriptionTemplateProcedureList = deletedPrescriptionTemplateProcedureDtoList.stream().map(
              prescriptionTemplateProcedureDto -> {
                PrescriptionTemplateProcedure prescriptionTemplateProcedure = mapPrescriptionTemplateProcedure(prescriptionTemplate, prescriptionTemplateProcedureDto);
                prescriptionTemplateProcedure.setEnabled(false);
                return prescriptionTemplateProcedure;
              }).collect(Collectors.toList());

      List<PrescriptionTemplateProcedure> requestedPrescriptionTemplateProcedureList = requestedPrescriptionTemplateProcedureDtoList.stream()
              .map(prescriptionTemplateProcedureDto -> mapPrescriptionTemplateProcedure(prescriptionTemplate, prescriptionTemplateProcedureDto))
              .collect(Collectors.toList());
      List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList = Stream.concat(
              deletedPrescriptionTemplateProcedureList.stream(),
              requestedPrescriptionTemplateProcedureList.stream()).collect(Collectors.toList());

      prescriptionTemplateProcedureRepository.saveAll(prescriptionTemplateProcedureList);
    }
  }

  private List<PrescriptionTemplateProcedure> getPrescriptionTemplateProcedureList(String prescriptionTemplateId) {
    final QPrescriptionTemplateProcedure ppro = QPrescriptionTemplateProcedure.prescriptionTemplateProcedure;
    final JPAQuery<PrescriptionTemplateProcedure> procedureQuery = new JPAQuery<>(entityManager);
    return procedureQuery.from(ppro)
        .where(ppro.enabled.eq(true)
            .and(ppro.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
