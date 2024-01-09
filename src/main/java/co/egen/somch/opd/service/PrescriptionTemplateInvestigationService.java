package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateInvestigationDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplatePastHistoryDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateInvestigation;
import co.egen.somch.opd.entity.PrescriptionTemplatePastHistory;
import co.egen.somch.opd.entity.QPrescriptionTemplateInvestigation;
import co.egen.somch.opd.repository.PrescriptionTemplateInvestigationRepository;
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

import static co.egen.somch.opd.service.transform.PrescriptionTemplateInvestigationTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistory;
import static co.egen.somch.opd.service.transform.PrescriptionTemplatePastHistoryTransform.mapPrescriptionTemplatePastHistoryList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateInvestigationService {
    private final PrescriptionTemplateInvestigationRepository prescriptionTemplateInvestigationRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateInvestigation(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateInvestigationDto> prescriptionTemplateInvestigationDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateInvestigationDtoList)) {
            List<PrescriptionTemplateInvestigation> prescriptionTemplateInvestigationList =
                    mapPrescriptionTemplateInvestigationList(prescriptionTemplate, prescriptionTemplateInvestigationDtoList);
            var prescriptionTemplateInvestigationList1 =
                    prescriptionTemplateInvestigationList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateInvestigationRepository.saveAll(prescriptionTemplateInvestigationList1);
        }
    }

    public List<PrescriptionTemplateInvestigationDto> prescriptionTemplateInvestigationDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
        List<PrescriptionTemplateInvestigation> prescriptionInvestigationList = getPrescriptionTemplateInvestigationList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionInvestigationList)) {
            return mapPrescriptionTemplateInvestigationDtoList(prescriptionInvestigationList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateInvestigation(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateInvestigationDto> requestedPrescriptionTemplateInvestigationDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateInvestigationDtoList)) {
            List<PrescriptionTemplateInvestigation> requestedPrescriptionTemplateInvestigationList = requestedPrescriptionTemplateInvestigationDtoList.stream()
                    .map(prescriptionTemplateInvestigationDto -> mapPrescriptionTemplateInvestigation(prescriptionTemplate, prescriptionTemplateInvestigationDto))
                    .collect(Collectors.toList());
            prescriptionTemplateInvestigationRepository.saveAll(requestedPrescriptionTemplateInvestigationList);
        }
    }

    private List<PrescriptionTemplateInvestigation> getPrescriptionTemplateInvestigationList(String prescriptionTemplateId) {
        final QPrescriptionTemplateInvestigation pinv = QPrescriptionTemplateInvestigation.prescriptionTemplateInvestigation;
        final JPAQuery<PrescriptionTemplateInvestigation> investigationQuery = new JPAQuery<>(entityManager);
        return investigationQuery.from(pinv)
                .where(pinv.enabled.eq(true)
                        .and(pinv.prescriptionTemplateId.eq(prescriptionTemplateId)))
                .fetch();
    }
}
