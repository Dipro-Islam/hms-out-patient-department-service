package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAdviceDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAdvice;
import co.egen.somch.opd.entity.PrescriptionTemplateTreatment;
import co.egen.somch.opd.entity.QPrescriptionTemplateAdvice;
import co.egen.somch.opd.repository.PrescriptionTemplateAdviceRepository;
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

import static co.egen.somch.opd.service.transform.PrescriptionTemplateAdviceTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateAdviceService {
    private final PrescriptionTemplateAdviceRepository prescriptionTemplateAdviceRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateAdvice(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAdviceDto> prescriptionTemplateAdviceDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateAdviceDtoList)) {
            List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList =
                    mapPrescriptionTemplateAdviceList(prescriptionTemplate, prescriptionTemplateAdviceDtoList);
            var prescriptionTemplateAdviceList2 =
                    prescriptionTemplateAdviceList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateAdviceRepository.saveAll(prescriptionTemplateAdviceList2);
        }
    }

    public List<PrescriptionTemplateAdviceDto> prescriptionTemplateAdviceDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
        List<PrescriptionTemplateAdvice> prescriptionTemplateAdviceList = getPrescriptionTemplateAdviceList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionTemplateAdviceList)) {
            return mapPrescriptionTemplateAdviceDtoList(prescriptionTemplateAdviceList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateAdvice(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAdviceDto> requestedPrescriptionTemplateAdviceDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateAdviceDtoList)) {
            List<PrescriptionTemplateAdvice> requestedPrescriptionTemplateAdviceList = requestedPrescriptionTemplateAdviceDtoList.stream()
                    .map(prescriptionTemplateAdviceDto -> mapPrescriptionTemplateAdvice(prescriptionTemplate, prescriptionTemplateAdviceDto))
                    .collect(Collectors.toList());
            prescriptionTemplateAdviceRepository.saveAll(requestedPrescriptionTemplateAdviceList);
        }
    }

    private List<PrescriptionTemplateAdvice> getPrescriptionTemplateAdviceList(String prescriptionTemplateId) {
        final QPrescriptionTemplateAdvice pad = QPrescriptionTemplateAdvice.prescriptionTemplateAdvice;
        final JPAQuery<PrescriptionTemplateAdvice> adviceQuery = new JPAQuery<>(entityManager);
        return adviceQuery.from(pad)
                .where(pad.enabled.eq(true)
                        .and(pad.prescriptionTemplateId.eq(prescriptionTemplateId)))
                .fetch();
    }
}
