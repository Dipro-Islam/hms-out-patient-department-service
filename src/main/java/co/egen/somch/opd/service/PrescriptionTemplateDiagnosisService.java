package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDiagnosisDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAdvice;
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

import static co.egen.somch.opd.service.transform.PrescriptionTemplateAdviceTransform.mapPrescriptionTemplateAdviceList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDiagnosisTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateDiagnosisService {
    private final PrescriptionTemplateDiagnosisRepository prescriptionTemplateDiagnosisRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisDtoList)) {
            List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList =
                    mapPrescriptionTemplateDiagnosisList(prescriptionTemplate, prescriptionTemplateDiagnosisDtoList);
            var prescriptionTemplateDiagnosisList2 =
                    prescriptionTemplateDiagnosisList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateDiagnosisRepository.saveAll(prescriptionTemplateDiagnosisList2);
        }
    }

    public List<PrescriptionTemplateDiagnosisDto> prescriptionTemplateDiagnosisDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
        List<PrescriptionTemplateDiagnosis> prescriptionTemplateDiagnosisList = getPrescriptionTemplateDiagnosisList(prescriptionTemplateId);
        if (!CollectionUtils.isEmpty(prescriptionTemplateDiagnosisList)) {
            return mapPrescriptionTemplateDiagnosisDtoList(prescriptionTemplateDiagnosisList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateDiagnosis(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateDiagnosisDto> requestedPrescriptionTemplateDiagnosisDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateDiagnosisDtoList)) {
            List<PrescriptionTemplateDiagnosis> requestedPrescriptionTemplateDiagnosisList = requestedPrescriptionTemplateDiagnosisDtoList.stream()
                    .map(prescriptionTemplateDiagnosisDto -> mapPrescriptionTemplateDiagnosis(prescriptionTemplate, prescriptionTemplateDiagnosisDto))
                    .collect(Collectors.toList());
            prescriptionTemplateDiagnosisRepository.saveAll(requestedPrescriptionTemplateDiagnosisList);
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
