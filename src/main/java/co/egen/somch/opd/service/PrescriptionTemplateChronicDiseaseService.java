package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChronicDiseaseDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAllergy;
import co.egen.somch.opd.entity.PrescriptionTemplateChronicDisease;
import co.egen.somch.opd.entity.QPrescriptionTemplateChronicDisease;
import co.egen.somch.opd.repository.PrescriptionTemplateChronicDiseaseRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateAllergyTransform.mapPrescriptionTemplateAllergyList;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateChronicDiseaseTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateChronicDiseaseService {
    private final PrescriptionTemplateChronicDiseaseRepository prescriptionTemplateChronicDiseaseRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateChronicDisease(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChronicDiseaseDto> prescriptionTemplateChronicDiseaseDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateChronicDiseaseDtoList)) {
            List<PrescriptionTemplateChronicDisease> prescriptionTemplateChronicDiseaseList =
                    mapPrescriptionTemplateChronicDiseaseList(prescriptionTemplate, prescriptionTemplateChronicDiseaseDtoList);
            var prescriptionTemplateChronicDiseaseList1 =
                    prescriptionTemplateChronicDiseaseList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateChronicDiseaseRepository.saveAll(prescriptionTemplateChronicDiseaseList1);
        }
    }

    public List<PrescriptionTemplateChronicDiseaseDto> prescriptionTemplateChronicDiseaseDtoListByPrescriptionId(String prescriptionTemplateId) {
        List<PrescriptionTemplateChronicDisease> prescriptionTemplateChronicDiseaseList = getPrescriptionTemplateChronicDiseaseList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionTemplateChronicDiseaseList)) {
            return mapPrescriptionTemplateChronicDiseaseDtoList(prescriptionTemplateChronicDiseaseList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateChronicDisease(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChronicDiseaseDto> requestedPrescriptionTemplateChronicDiseaseDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateChronicDiseaseDtoList)) {
            List<PrescriptionTemplateChronicDisease> requestedPrescriptionTemplateChronicDiseaseList = requestedPrescriptionTemplateChronicDiseaseDtoList.stream()
                    .map(prescriptionTemplateChronicDiseaseDto -> mapPrescriptionTemplateChronicDisease(prescriptionTemplate, prescriptionTemplateChronicDiseaseDto))
                    .collect(Collectors.toList());
            prescriptionTemplateChronicDiseaseRepository.saveAll(requestedPrescriptionTemplateChronicDiseaseList);
        }
    }

    private List<PrescriptionTemplateChronicDisease> getPrescriptionTemplateChronicDiseaseList(String prescriptionTemplateId) {
        final QPrescriptionTemplateChronicDisease pcom = QPrescriptionTemplateChronicDisease.prescriptionTemplateChronicDisease;
        final JPAQuery<PrescriptionTemplateChronicDisease> complaintQuery = new JPAQuery<>(entityManager);
        return complaintQuery.from(pcom)
                .where(pcom.enabled.eq(true)
                        .and(pcom.prescriptionTemplateId.eq(prescriptionTemplateId)))
                .fetch();
    }
}
