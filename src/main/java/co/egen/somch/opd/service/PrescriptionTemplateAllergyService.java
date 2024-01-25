package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateAllergyDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateAllergy;
import co.egen.somch.opd.entity.PrescriptionTemplateProcedure;
import co.egen.somch.opd.entity.QPrescriptionTemplateAllergy;
import co.egen.somch.opd.repository.PrescriptionTemplateAllergyRepository;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateAllergyTransform.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateProcedureTransform.mapPrescriptionTemplateProcedureList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateAllergyService {
    private final PrescriptionTemplateAllergyRepository prescriptionTemplateAllergyRepository;
    private final EntityManager entityManager;

    public void savePrescriptionTemplateAllergy(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAllergyDto> prescriptionTemplateAllergyDtoList) {
        if (!CollectionUtils.isEmpty(prescriptionTemplateAllergyDtoList)) {
            List<PrescriptionTemplateAllergy> prescriptionTemplateAllergyList =
                    mapPrescriptionTemplateAllergyList(prescriptionTemplate, prescriptionTemplateAllergyDtoList);
            var prescriptionTemplateAllergyList1 =
                    prescriptionTemplateAllergyList.stream().filter(e -> Objects.equals(e.getEnabled(), true)).collect(Collectors.toList());
            prescriptionTemplateAllergyRepository.saveAll(prescriptionTemplateAllergyList1);
        }
    }

    public List<PrescriptionTemplateAllergyDto> prescriptionTemplateAllergyDtoListByPrescriptionId(String prescriptionTemplateId) {
        List<PrescriptionTemplateAllergy> prescriptionTemplateAllergyList = getPrescriptionTemplateAllergyList(prescriptionTemplateId);

        if (!CollectionUtils.isEmpty(prescriptionTemplateAllergyList)) {
            return mapPrescriptionTemplateAllergyDtoList(prescriptionTemplateAllergyList);
        }
        return Collections.EMPTY_LIST;
    }

    public void updatePrescriptionTemplateAllergy(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateAllergyDto> requestedPrescriptionTemplateAllergyDtoList) {
        if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateAllergyDtoList)) {
            List<PrescriptionTemplateAllergy> requestedPrescriptionTemplateAllergyList = requestedPrescriptionTemplateAllergyDtoList.stream()
                    .map(prescriptionTemplateAllergyDto -> mapPrescriptionTemplateAllergy(prescriptionTemplate, prescriptionTemplateAllergyDto))
                    .collect(Collectors.toList());
            prescriptionTemplateAllergyRepository.saveAll(requestedPrescriptionTemplateAllergyList);
        }
    }

    private List<PrescriptionTemplateAllergy> getPrescriptionTemplateAllergyList(String prescriptionTemplateId) {
        final QPrescriptionTemplateAllergy pcom = QPrescriptionTemplateAllergy.prescriptionTemplateAllergy;
        final JPAQuery<PrescriptionTemplateAllergy> complaintQuery = new JPAQuery<>(entityManager);
        return complaintQuery.from(pcom)
                .where(pcom.enabled.eq(true)
                        .and(pcom.prescriptionTemplateId.eq(prescriptionTemplateId)))
                .fetch();
    }
}
