package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateTreatmentDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.repository.PrescriptionTemplateTreatmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

import static co.egen.somch.opd.service.transform.PrescriptionTemplateTreatmentTransform.mapPrescriptionTemplateTreatmentList;

@Service
@AllArgsConstructor
public class PrescriptionTemplateTreatmentService {

private final PrescriptionTemplateTreatmentRepository prescriptionTemplateTreatmentRepository;

  public List<PrescriptionTemplateTreatmentDto> prescriptionTemplateTreatmentDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    return null;
  }

  public void savePrescriptionTemplateTreatment(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateTreatmentDto> prescriptionTemplateTreatmentDtoList) {
    if (!CollectionUtils.isEmpty(prescriptionTemplateTreatmentDtoList)) {
      prescriptionTemplateTreatmentRepository.saveAll(mapPrescriptionTemplateTreatmentList(prescriptionTemplate, prescriptionTemplateTreatmentDtoList));
    }
  }
}
