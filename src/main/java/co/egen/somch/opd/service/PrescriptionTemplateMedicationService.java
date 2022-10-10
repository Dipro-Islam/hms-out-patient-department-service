package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicationDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionTemplateMedicationRequestResponseDto;
import co.egen.somch.common.security_config.CurrentEmployeeProvider;
import co.egen.somch.opd.entity.*;
import co.egen.somch.opd.repository.PrescriptionTemplateDoseRepository;
import co.egen.somch.opd.repository.PrescriptionTemplateMedicationDoseRepository;
import co.egen.somch.opd.repository.PrescriptionTemplateMedicationRepository;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDoseTransform.mapPrescriptionTemplateDose;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDoseTransform.mapPrescriptionTemplateDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicationDoseTransform.mapPrescriptionTemplateMedicationDose;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicationTransform.mapPrescriptionTemplateMedication;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicationTransform.mapPrescriptionTemplateMedicationDto;

@Service
@AllArgsConstructor
public class PrescriptionTemplateMedicationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;
  private final CurrentEmployeeProvider currentEmployeeProvider;
  private final PrescriptionTemplateDoseRepository prescriptionTemplateDoseRepository;
  private final PrescriptionTemplateMedicationRepository prescriptionTemplateMedicationRepository;
  private final PrescriptionTemplateMedicationDoseRepository prescriptionTemplateMedicationDoseRepository;

  public void savePrescriptionTemplateMedication(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicationRequestResponseDto> prescriptionTemplateMedicationRequestResponseDtoList) {
    for (PrescriptionTemplateMedicationRequestResponseDto prescriptionTemplateMedicationRequestResponseDto : prescriptionTemplateMedicationRequestResponseDtoList) {
      List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList = prescriptionTemplateMedicationRequestResponseDto.getPrescriptionTemplateMedicationDtoList();
      List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList = prescriptionTemplateMedicationRequestResponseDto.getPrescriptionTemplateDoseDtoList();
      if (prescriptionTemplateMedicationRequestResponseDto.getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        preparePrescriptionTemplateMedicationRequestResponseDtoWithSingleMedicationAndDose(prescriptionTemplate, prescriptionTemplateMedicationDtoList, prescriptionTemplateDoseDtoList);
      } else if (prescriptionTemplateMedicationRequestResponseDto.getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        preparePrescriptionTemplateMedicationRequestResponseDtoWithMultipleMedication(prescriptionTemplate, prescriptionTemplateMedicationDtoList, prescriptionTemplateDoseDtoList);
      } else if (prescriptionTemplateMedicationRequestResponseDto.getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        preparePrescriptionTemplateMedicationRequestResponseDtoWithMultipleDose(prescriptionTemplate, prescriptionTemplateMedicationDtoList, prescriptionTemplateDoseDtoList);
      }
    }
  }

  public List<PrescriptionTemplateMedicationRequestResponseDto> prescriptionTemplateMedicationDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationList = getPrescriptionTemplateMedicationDoseList(prescriptionTemplateId);
    return getPrescriptionMedicationRequestResponseDtoList(prescriptionTemplateMedicationList);
  }

  private List<PrescriptionTemplateMedicationDose> getPrescriptionTemplateMedicationDoseList(String prescriptionTemplateId) {
    final QPrescriptionTemplateMedication m = QPrescriptionTemplateMedication.prescriptionTemplateMedication;
    final QPrescriptionTemplateMedicationDose md = QPrescriptionTemplateMedicationDose.prescriptionTemplateMedicationDose;
    final QPrescriptionTemplateDose d = QPrescriptionTemplateDose.prescriptionTemplateDose;
    final JPAQuery<PrescriptionTemplateMedicationDose> query = new JPAQuery<>(entityManager);
    return query.from(md)
        .leftJoin(md.prescriptionTemplateMedication, m).fetchJoin()
        .leftJoin(md.prescriptionTemplateDose, d).fetchJoin()
        .where(m.prescriptionTemplateId.eq(prescriptionTemplateId)
            .and(md.enabled.eq(true))
            .and(m.enabled.eq(true))
            .and(d.enabled.eq(true)))
        .fetch();
  }

  private PrescriptionTemplateMedicationRequestResponseDto preparePrescriptionTemplateMedicationRequestResponseDtoWithMultipleMedication(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList, List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionTemplateDoseDto prescriptionTemplateDoseDto = prescriptionTemplateDoseDtoList.get(0);
    prescriptionTemplateDoseDto.setReferenceId(referenceId);
    PrescriptionTemplateDose prescriptionTemplateDose = prescriptionTemplateDoseRepository.save(mapPrescriptionTemplateDose(prescriptionTemplate, prescriptionTemplateDoseDto));
    prescriptionTemplateDoseDto.setId(prescriptionTemplateDose.getId());
    prescriptionTemplateDoseDto.setCreatedDate(prescriptionTemplateDose.getCreatedDate());
    prescriptionTemplateDoseDto.setLastModifiedDate(prescriptionTemplateDose.getLastModifiedDate());

    for (PrescriptionTemplateMedicationDto prescriptionTemplateMedicationDto : prescriptionTemplateMedicationDtoList) {
      prescriptionTemplateMedicationDto.setReferenceId(referenceId);
    }

    List<PrescriptionTemplateMedication> prescriptionTemplateMedicationList = prescriptionTemplateMedicationRepository.saveAll(prescriptionTemplateMedicationDtoList.stream()
        .map(prescriptionTemplateMedicationDto -> mapPrescriptionTemplateMedication(prescriptionTemplate, prescriptionTemplateMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionTemplateMedicationDto> savedPrescriptionTemplateMedicationDtoList = prescriptionTemplateMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionTemplateMedicationDto(prescriptionMedication)).collect(Collectors.toList());

    List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList = prescriptionTemplateMedicationList.stream()
        .map(prescriptionTemplateMedication -> mapPrescriptionTemplateMedicationDose(prescriptionTemplateMedication, prescriptionTemplateDose, MULTI_MEDICATION_SINGLE_DOSE)).collect(Collectors.toList());
    prescriptionTemplateMedicationDoseRepository.saveAll(prescriptionTemplateMedicationDoseList);

    return PrescriptionTemplateMedicationRequestResponseDto.builder()
        .prescriptionTemplateMedicationDtoList(savedPrescriptionTemplateMedicationDtoList)
        .prescriptionTemplateDoseDtoList(prescriptionTemplateDoseDtoList)
        .build();
  }

  private PrescriptionTemplateMedicationRequestResponseDto preparePrescriptionTemplateMedicationRequestResponseDtoWithMultipleDose(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList, List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionTemplateMedicationDto prescriptionTemplateMedicationDto = prescriptionTemplateMedicationDtoList.get(0);
    prescriptionTemplateMedicationDto.setReferenceId(referenceId);
    PrescriptionTemplateMedication prescriptionTemplateMedication = prescriptionTemplateMedicationRepository.save(mapPrescriptionTemplateMedication(prescriptionTemplate, prescriptionTemplateMedicationDto));
    prescriptionTemplateMedicationDto.setId(prescriptionTemplateMedication.getId());
    prescriptionTemplateMedicationDto.setCreatedDate(prescriptionTemplateMedication.getCreatedDate());
    prescriptionTemplateMedicationDto.setLastModifiedDate(prescriptionTemplateMedication.getLastModifiedDate());

    for (PrescriptionTemplateDoseDto prescriptionTemplateDoseDto : prescriptionTemplateDoseDtoList) {
      prescriptionTemplateDoseDto.setReferenceId(referenceId);
    }
    List<PrescriptionTemplateDose> prescriptionTemplateDoseList = prescriptionTemplateDoseRepository.saveAll(prescriptionTemplateDoseDtoList.stream()
        .map(templateDoseDto -> mapPrescriptionTemplateDose(prescriptionTemplate, templateDoseDto)).collect(Collectors.toList()));
    List<PrescriptionTemplateDoseDto> savedPrescriptionTemplateDoseDtoList = prescriptionTemplateDoseList.stream()
        .map(prescriptionTemplateDose -> mapPrescriptionTemplateDoseDto(prescriptionTemplateDose)).collect(Collectors.toList());

    List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList = prescriptionTemplateDoseList.stream()
        .map(prescriptionTemplateDose -> mapPrescriptionTemplateMedicationDose(prescriptionTemplateMedication, prescriptionTemplateDose, SINGLE_MEDICATION_MULTI_DOSE)).collect(Collectors.toList());
    prescriptionTemplateMedicationDoseRepository.saveAll(prescriptionTemplateMedicationDoseList);

    return PrescriptionTemplateMedicationRequestResponseDto.builder()
        .prescriptionTemplateMedicationDtoList(prescriptionTemplateMedicationDtoList)
        .prescriptionTemplateDoseDtoList(savedPrescriptionTemplateDoseDtoList)
        .build();
  }

  private PrescriptionTemplateMedicationRequestResponseDto preparePrescriptionTemplateMedicationRequestResponseDtoWithSingleMedicationAndDose(PrescriptionTemplate prescriptionTemplate, List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList, List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionTemplateDoseDto prescriptionTemplateDoseDto = prescriptionTemplateDoseDtoList.get(0);
    prescriptionTemplateDoseDto.setReferenceId(referenceId);
    PrescriptionTemplateDose prescriptionTemplateDose = prescriptionTemplateDoseRepository.save(mapPrescriptionTemplateDose(prescriptionTemplate, prescriptionTemplateDoseDto));
    prescriptionTemplateDoseDto.setId(prescriptionTemplateDose.getId());
    prescriptionTemplateDoseDto.setCreatedDate(prescriptionTemplateDose.getCreatedDate());
    prescriptionTemplateDoseDto.setLastModifiedDate(prescriptionTemplateDose.getLastModifiedDate());

    PrescriptionTemplateMedicationDto prescriptionTemplateMedicationDto = prescriptionTemplateMedicationDtoList.get(0);
    prescriptionTemplateMedicationDto.setReferenceId(referenceId);
    PrescriptionTemplateMedication prescriptionTemplateMedication = prescriptionTemplateMedicationRepository.save(mapPrescriptionTemplateMedication(prescriptionTemplate, prescriptionTemplateMedicationDto));
    prescriptionTemplateMedicationDto.setId(prescriptionTemplateMedication.getId());
    prescriptionTemplateMedicationDto.setCreatedDate(prescriptionTemplateMedication.getCreatedDate());
    prescriptionTemplateMedicationDto.setLastModifiedDate(prescriptionTemplateMedication.getLastModifiedDate());

    prescriptionTemplateMedicationDoseRepository.save(mapPrescriptionTemplateMedicationDose(prescriptionTemplateMedication, prescriptionTemplateDose, SINGLE_MEDICATION_SINGLE_DOSE));

    return PrescriptionTemplateMedicationRequestResponseDto.builder()
        .prescriptionTemplateMedicationDtoList(prescriptionTemplateMedicationDtoList)
        .prescriptionTemplateDoseDtoList(prescriptionTemplateDoseDtoList)
        .build();
  }

  private void sortMedicationDoseByDoseSequence(List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList) {
    Comparator<PrescriptionTemplateMedicationDose> compareByDoseSequence = (PrescriptionTemplateMedicationDose o1, PrescriptionTemplateMedicationDose o2) -> o1.getPrescriptionTemplateDose().getDoseSequence()
        .compareTo(o2.getPrescriptionTemplateDose().getDoseSequence());
    Collections.sort(prescriptionTemplateMedicationDoseList, compareByDoseSequence);
  }

  private void sortMedicationDoseByMedicationSequence(List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList) {
    Comparator<PrescriptionTemplateMedicationDose> compareByMedicationSequence = (PrescriptionTemplateMedicationDose o1, PrescriptionTemplateMedicationDose o2) -> o1.getPrescriptionTemplateMedication().getMedicationSequence()
        .compareTo(o2.getPrescriptionTemplateMedication().getMedicationSequence());
    Collections.sort(prescriptionTemplateMedicationDoseList, compareByMedicationSequence);
  }

  private List<String> extractReferenceIdList(List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList) {
    return prescriptionTemplateMedicationDoseList.stream()
        .map(prescriptionTemplateMedicationDose -> prescriptionTemplateMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());
  }

  private List<PrescriptionTemplateMedicationRequestResponseDto> getPrescriptionMedicationRequestResponseDtoList(List<PrescriptionTemplateMedicationDose> prescriptionTemplateMedicationDoseList) {
    sortMedicationDoseByMedicationSequence(prescriptionTemplateMedicationDoseList);
    sortMedicationDoseByDoseSequence(prescriptionTemplateMedicationDoseList);
    var referenceIdList = extractReferenceIdList(prescriptionTemplateMedicationDoseList);

    List<PrescriptionTemplateMedicationRequestResponseDto> prescriptionTemplateMedicationRequestResponseDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<PrescriptionTemplateMedicationDose> tempList = prescriptionTemplateMedicationDoseList.stream()
          .filter(prescriptionTemplateMedicationDose -> prescriptionTemplateMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      PrescriptionTemplateMedicationRequestResponseDto prescriptionTemplateMedicationRequestResponseDto = new PrescriptionTemplateMedicationRequestResponseDto();
      if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList = new ArrayList<>();
        prescriptionTemplateMedicationDtoList.add(mapPrescriptionTemplateMedicationDto(tempList.get(0).getPrescriptionTemplateMedication()));
        prescriptionTemplateDoseDtoList.add(mapPrescriptionTemplateDoseDto(tempList.get(0).getPrescriptionTemplateDose()));
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateMedicationDtoList(prescriptionTemplateMedicationDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateDoseDtoList(prescriptionTemplateDoseDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionTemplateMedicationRequestResponseDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList = new ArrayList<>();
        prescriptionTemplateMedicationDtoList.add(mapPrescriptionTemplateMedicationDto(tempList.get(0).getPrescriptionTemplateMedication()));
        prescriptionTemplateDoseDtoList.addAll(tempList.stream()
            .map(favoriteMedicationDose -> mapPrescriptionTemplateDoseDto(favoriteMedicationDose.getPrescriptionTemplateDose()))
            .collect(Collectors.toList()));
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateMedicationDtoList(prescriptionTemplateMedicationDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateDoseDtoList(prescriptionTemplateDoseDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionTemplateMedicationRequestResponseDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionTemplateMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionTemplateDoseDtoList = new ArrayList<>();
        prescriptionTemplateDoseDtoList.add(mapPrescriptionTemplateDoseDto(tempList.get(0).getPrescriptionTemplateDose()));
        prescriptionTemplateMedicationDtoList.addAll(tempList.stream()
            .map(prescriptionMedicationDose -> mapPrescriptionTemplateMedicationDto(prescriptionMedicationDose.getPrescriptionTemplateMedication()))
            .collect(Collectors.toList()));
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateMedicationDtoList(prescriptionTemplateMedicationDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setPrescriptionTemplateDoseDtoList(prescriptionTemplateDoseDtoList);
        prescriptionTemplateMedicationRequestResponseDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionTemplateMedicationRequestResponseDto.setReferenceId(tempList.get(0).getReferenceId());
      }
      prescriptionTemplateMedicationRequestResponseDtoList.add(prescriptionTemplateMedicationRequestResponseDto);
    }
    return prescriptionTemplateMedicationRequestResponseDtoList;
  }
}
