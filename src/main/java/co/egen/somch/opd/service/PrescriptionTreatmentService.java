package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTreatmentDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.controller.request_dto.PrescriptionTreatmentSearchDto;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionTreatmentRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import co.egen.somch.opd.service.predicate.PrescriptionTreatmentPredicate;
import co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentDtoList;
import static co.egen.somch.opd.service.transform.PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList;

@Service
@AllArgsConstructor
public class PrescriptionTreatmentService {

    private final EntityValidationService entityValidationService;
    private final EntityManager entityManager;
    private final PrescriptionTreatmentRepository prescriptionTreatmentRepository;
    private final CurrentEmployeeProvider currentEmployeeProvider;

    public void savePrescriptionTreatment(Prescription prescription, List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {
        for (PrescriptionTreatmentDto prescriptionTreatmentDto : prescriptionTreatmentDtoList) {
            if (prescriptionTreatmentDto.getMedicationTypeKey().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
                prescriptionTreatmentDto.setGivenTotalMedicine(0.0);
                prescriptionTreatmentDto.setReplaceMedicineId(null);
                prescriptionTreatmentDto.setReplaceMedicineName(null);
                prescriptionTreatmentDto.setGivenTotalMedicineForReplace(0.0);
            } else if (prescriptionTreatmentDtoList.equals(MULTI_MEDICATION_SINGLE_DOSE)) {

            } else if (prescriptionTreatmentDtoList.equals(SINGLE_MEDICATION_MULTI_DOSE)) {

            }
        }
        //todo : where to set PatientRegId
        var prescriptionTreatmentList = PrescriptionTreatmentTransform.toPrescriptionTreatmentList(prescriptionTreatmentDtoList);
        var prescriptionTreatmentWithPrescriptionList = prescriptionTreatmentList.parallelStream()
                .map(pt -> pt
                        .setPrescription(prescription)
                        .setPatientRegId(prescription.getPatientRegId()))
                .collect(Collectors.toList());
        prescriptionTreatmentRepository.saveAll(prescriptionTreatmentWithPrescriptionList);
    }


    public List<PrescriptionTreatmentDto> saveList(List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList) {

        var prescriptionTreatmentList =
                PrescriptionTreatmentTransform.toPrescriptionTreatmentList(prescriptionTreatmentDtoList);

        //List<String> idList = ObjectUtil.getIdList(prescriptionTreatmentList);
        // get all treatment from db by precription id
        // delete un matched then  all treatment from db by precription id

        return PrescriptionTreatmentTransform.toPrescriptionTreatmentDtoList(prescriptionTreatmentRepository.saveAll(prescriptionTreatmentList));
    }


    public Page<PrescriptionTreatmentDto> search(PrescriptionTreatmentSearchDto prescriptionTreatmentSearchDto) {

        //todo use this in search
        //currentEmployeeProvider.getCurrentEmployee().getId();

        final QPrescriptionTreatment qPrescriptionTreatment = QPrescriptionTreatment.prescriptionTreatment;
        final JPAQuery<PrescriptionTreatment> query = new JPAQuery<>(entityManager);
        Pageable pageable = PageRequest.of(prescriptionTreatmentSearchDto.getPage(), prescriptionTreatmentSearchDto.getSize(),
                Sort.by("createdDate").descending());

        var prescriptionTreatmentList = query.from(qPrescriptionTreatment)
                .where(PrescriptionTreatmentPredicate.getPredicate(prescriptionTreatmentSearchDto))
                .limit(pageable.getPageSize())
                .offset(pageable.getOffset())
                .orderBy(qPrescriptionTreatment.createdDate.desc())
                .fetch();

        List<PrescriptionTreatmentDto> prescriptionTreatmentDtoList =
                toPrescriptionTreatmentDtoList(prescriptionTreatmentList);

        return new PageImpl<>(prescriptionTreatmentDtoList, pageable, query.fetchCount());
    }

    public List<PrescriptionTreatmentDto> prescriptionTreatmentDtoListByPrescriptionId(String prescriptionId) {

        List<PrescriptionTreatment> prescriptionTreatmentList = getPrescriptionTreatmentList(prescriptionId);

        if (!CollectionUtils.isEmpty(prescriptionTreatmentList)) {
            return toPrescriptionTreatmentDtoList(prescriptionTreatmentList);
        }
        return Collections.EMPTY_LIST;
    }

    private List<PrescriptionTreatment> getPrescriptionTreatmentList(String prescriptionId) {
        final QPrescriptionTreatment ptt = QPrescriptionTreatment.prescriptionTreatment;
        final JPAQuery<PrescriptionTreatment> complaintQuery = new JPAQuery<>(entityManager);
        return complaintQuery.from(ptt)
                .where(ptt.enabled.eq(true)
                        .and(ptt.prescriptionId.eq(prescriptionId)))
                .fetch();
    }
}
