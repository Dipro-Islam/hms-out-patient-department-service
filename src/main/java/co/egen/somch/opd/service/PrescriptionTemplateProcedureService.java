package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateProcedureDto;
import co.egen.somch.opd.entity.*;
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
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistoryList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateProcedureService {
    private final PrescriptionTemplateProcedureRepository prescriptionTemplateProcedureRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateProcedure(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureDtoList)) {
            List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList =
                    mapPrescriptionTemplateProcedureList(prescriptionTemplate, prescriptionTemplateProcedureDtoList);
            var prescriptionTemplateProcedureList1 =
                    prescriptionTemplateProcedureList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateProcedureRepository.saveAll(prescriptionTemplateProcedureList1);
        }
    }

    public List<PrescriptionTemplateProcedureDto> prescriptionTemplateProcedureDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
        List<PrescriptionTemplateProcedure> prescriptionTemplateProcedureList = getPrescriptionTemplateProcedureList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionTemplateProcedureList)) {
            return mapPrescriptionTemplateProcedureDtoList(prescriptionTemplateProcedureList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateProcedure(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateProcedureDto> requestedPrescriptionTemplateProcedureDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateProcedureDtoList)) {
            List<PrescriptionTemplateProcedure> requestedPrescriptionTemplateProcedureList = requestedPrescriptionTemplateProcedureDtoList.stream()
                    .map(prescriptionTemplateProcedureDto -> mapPrescriptionTemplateProcedure(prescriptionTemplate, prescriptionTemplateProcedureDto))
                    .collect(Collectors.toList());
            prescriptionTemplateProcedureRepository.saveAll(requestedPrescriptionTemplateProcedureList);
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
