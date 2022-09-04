package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateChiefComplaintDto;
import co.egen.somch.opd.entity.PrescriptionTemplate;
import co.egen.somch.opd.entity.PrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.entity.QPrescriptionTemplateChiefComplaint;
import co.egen.somch.opd.repository.PrescriptionTemplateChiefComplaintRepository;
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

import static co.egen.somch.opd.service.transform.PrescriptionTemplateChiefComplaintTransform.*;

@Service
@AllArgsConstructor
public class PrescriptionTemplateChiefComplaintService {
  private final PrescriptionTemplateChiefComplaintRepository prescriptionTemplateChiefComplaintRepository;
  private final EntityManager entityManager;

  public void savePrescriptionTemplateChiefComplaint(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChiefComplaintDto> prescriptionTemplateChiefComplaintDtoList){
    if (!CollectionUtils.isEmpty(prescriptionTemplateChiefComplaintDtoList)) {
      prescriptionTemplateChiefComplaintRepository.saveAll(mapPrescriptionTemplateChiefComplaintList(prescriptionTemplate, prescriptionTemplateChiefComplaintDtoList));
    }
  }

  public List<PrescriptionTemplateChiefComplaintDto> prescriptionTemplateChiefComplaintDtoListByPrescriptionId(String prescriptionTemplateId) {
    List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList = getPrescriptionTemplateChiefComplaintList(prescriptionTemplateId);

    if (!CollectionUtils.isEmpty(prescriptionTemplateChiefComplaintList)) {
      return mapPrescriptionTemplateChiefComplaintDtoList(prescriptionTemplateChiefComplaintList);
    }
    return Collections.EMPTY_LIST;
  }

  public void updatePrescriptionTemplateChiefComplaint(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateChiefComplaintDto> requestedPrescriptionTemplateChiefComplaintDtoList){
    if (Objects.nonNull(prescriptionTemplate) && !CollectionUtils.isEmpty(requestedPrescriptionTemplateChiefComplaintDtoList)) {
      List<PrescriptionTemplateChiefComplaintDto> fetchedPrescriptionTemplateChiefComplaintDtoList = prescriptionTemplateChiefComplaintDtoListByPrescriptionId(prescriptionTemplate.getId());
      List<PrescriptionTemplateChiefComplaintDto> deletedPrescriptionTemplateChiefComplaintDtoList = fetchedPrescriptionTemplateChiefComplaintDtoList.stream()
              .filter(request -> !requestedPrescriptionTemplateChiefComplaintDtoList.stream().anyMatch(saved -> Objects.equals(request.getId(), saved.getId())))
              .collect(Collectors.toList());
      List<PrescriptionTemplateChiefComplaint> deletedPrescriptionTemplateChiefComplaintList = deletedPrescriptionTemplateChiefComplaintDtoList.stream().map(
              prescriptionTemplateChiefComplaintDto -> {
                PrescriptionTemplateChiefComplaint prescriptionTemplateChiefComplaint = mapPrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateChiefComplaintDto);
                prescriptionTemplateChiefComplaint.setEnabled(false);
                return prescriptionTemplateChiefComplaint;
              }).collect(Collectors.toList());

      List<PrescriptionTemplateChiefComplaint> requestedPrescriptionTemplateChiefComplaintList = requestedPrescriptionTemplateChiefComplaintDtoList.stream()
              .map(prescriptionTemplateChiefComplaintDto -> mapPrescriptionTemplateChiefComplaint(prescriptionTemplate, prescriptionTemplateChiefComplaintDto))
              .collect(Collectors.toList());
      List<PrescriptionTemplateChiefComplaint> prescriptionTemplateChiefComplaintList = Stream.concat(
              deletedPrescriptionTemplateChiefComplaintList.stream(),
              requestedPrescriptionTemplateChiefComplaintList.stream()).collect(Collectors.toList());

      prescriptionTemplateChiefComplaintRepository.saveAll(prescriptionTemplateChiefComplaintList);
    }
  }

  private List<PrescriptionTemplateChiefComplaint> getPrescriptionTemplateChiefComplaintList(String prescriptionTemplateId) {
    final QPrescriptionTemplateChiefComplaint pcom = QPrescriptionTemplateChiefComplaint.prescriptionTemplateChiefComplaint;
    final JPAQuery<PrescriptionTemplateChiefComplaint> complaintQuery = new JPAQuery<>(entityManager);
    return complaintQuery.from(pcom)
        .where(pcom.enabled.eq(true)
            .and(pcom.prescriptionTemplateId.eq(prescriptionTemplateId)))
        .fetch();
  }
}
