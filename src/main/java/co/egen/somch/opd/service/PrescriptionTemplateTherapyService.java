package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateTherapyDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChronicDisease;
import co.egen.somch.opd.entity.PrescriptionTemplateTherapy;
import co.egen.somch.opd.entity.QPrescriptionTemplateTherapy;
import co.egen.somch.opd.repository.PrescriptionTemplateTherapyRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateChronicDiseaseTransform.mapPrescriptionTemplateChronicDiseaseList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTherapyTransform.*;


@Service
@AllArgsConstructor
public class PrescriptionTemplateTherapyService {
    private final PrescriptionTemplateTherapyRepository prescriptionTemplateTherapyRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateTherapy(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTherapyDto> prescriptionTemplateTherapyDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateTherapyDtoList)) {
            List<PrescriptionTemplateTherapy> prescriptionTemplateTherapyList =
                    toPrescriptionTemplateTherapyList(prescriptionTemplate, prescriptionTemplateTherapyDtoList);
            var prescriptionTemplateTherapyList1 =
                    prescriptionTemplateTherapyList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateTherapyRepository.saveAll(prescriptionTemplateTherapyList1);
        }
    }

    public List<PrescriptionTemplateTherapyDto> prescriptionTemplateTherapyDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
        List<PrescriptionTemplateTherapy> prescriptionTemplateTherapyList = getPrescriptionTemplateTherapyList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionTemplateTherapyList)) {
            return toPrescriptionTemplateTherapyDtoList(prescriptionTemplateTherapyList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateTherapy(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTherapyDto> requestedPrescriptionTemplateTherapyDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateTherapyDtoList)) {
            List<PrescriptionTemplateTherapy> requestedPrescriptionTemplateTherapyList = requestedPrescriptionTemplateTherapyDtoList.stream()
                    .map(prescriptionTemplateTherapyDto -> toPrescriptionTemplateTherapy(prescriptionTemplate, prescriptionTemplateTherapyDto))
                    .collect(Collectors.toList());
            prescriptionTemplateTherapyRepository.saveAll(requestedPrescriptionTemplateTherapyList);
        }
    }

    private List<PrescriptionTemplateTherapy> getPrescriptionTemplateTherapyList(String prescriptionTemplateId) {
        final QPrescriptionTemplateTherapy ppro = QPrescriptionTemplateTherapy.prescriptionTemplateTherapy;
        final JPAQuery<PrescriptionTemplateTherapy> procedureQuery = new JPAQuery<>(entityManager);
        return procedureQuery.from(ppro)
                .where(ppro.enabled.eq(true)
                        .and(ppro.prescriptionTemplateId.eq(prescriptionTemplateId)))
                .fetch();
    }
}
