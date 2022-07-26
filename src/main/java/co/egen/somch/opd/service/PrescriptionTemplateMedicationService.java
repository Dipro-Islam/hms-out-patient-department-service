package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionTemplateDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicationDto;
import co.egen.somch.common.dto.opd_service.PrescriptionTemplateMedicationRequestResponseDto;
import co.egen.somch.opd.entity.PrescriptionTemplateMedicationDose;
import co.egen.somch.opd.entity.QPrescriptionTemplateDose;
import co.egen.somch.opd.entity.QPrescriptionTemplateMedication;
import co.egen.somch.opd.entity.QPrescriptionTemplateMedicationDose;
import co.egen.somch.opd.service.common.EntityValidationService;
import com.querydsl.jpa.impl.JPAQuery;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.*;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateDoseTransform.mapPrescriptionTemplateDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionTemplateMedicationTransform.mapPrescriptionTemplateMedicationDto;

@Service
@AllArgsConstructor
public class PrescriptionTemplateMedicationService {
  private final EntityValidationService entityValidationService;
  private final EntityManager entityManager;

  public List<PrescriptionTemplateMedicationRequestResponseDto> prescriptionTemplateMedicationDtoListByPrescriptionTemplateId(String prescriptionTemplateId) {
    final QPrescriptionTemplateMedication m = QPrescriptionTemplateMedication.prescriptionTemplateMedication;
    final QPrescriptionTemplateMedicationDose md = QPrescriptionTemplateMedicationDose.prescriptionTemplateMedicationDose;
    final QPrescriptionTemplateDose d = QPrescriptionTemplateDose.prescriptionTemplateDose;
    final JPAQuery<PrescriptionTemplateMedicationDose> query = new JPAQuery<>(entityManager);
    var prescriptionTemplateMedicationDtoList = query.from(md)
        .leftJoin(md.prescriptionTemplateMedication, m).fetchJoin()
        .leftJoin(md.prescriptionTemplateDose, d).fetchJoin()
        .where(m.prescriptionTemplateId.eq(prescriptionTemplateId))
        .fetch();
    return getPrescriptionMedicationRequestResponseDtoList(prescriptionTemplateMedicationDtoList);
  }

  private void sortMedicationDoseByDoseSequence(List<PrescriptionTemplateMedicationDose> prescriptionMedicationDoseList) {
    Comparator<PrescriptionTemplateMedicationDose> compareByDoseSequence = (PrescriptionTemplateMedicationDose o1, PrescriptionTemplateMedicationDose o2) -> o1.getPrescriptionTemplateDose().getDoseSequence()
        .compareTo(o2.getPrescriptionTemplateDose().getDoseSequence());
    Collections.sort(prescriptionMedicationDoseList, compareByDoseSequence);
  }

  private void sortMedicationDoseByMedicationSequence(List<PrescriptionTemplateMedicationDose> prescriptionMedicationDoseList) {
    Comparator<PrescriptionTemplateMedicationDose> compareByMedicationSequence = (PrescriptionTemplateMedicationDose o1, PrescriptionTemplateMedicationDose o2) -> o1.getPrescriptionTemplateMedication().getMedicationSequence()
        .compareTo(o2.getPrescriptionTemplateMedication().getMedicationSequence());
    Collections.sort(prescriptionMedicationDoseList, compareByMedicationSequence);
  }

  private List<String> extractReferenceIdList(List<PrescriptionTemplateMedicationDose> prescriptionMedicationDoseList) {
    return prescriptionMedicationDoseList.stream()
        .map(prescriptionTemplateMedicationDose -> prescriptionTemplateMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());
  }

  private List<PrescriptionTemplateMedicationRequestResponseDto> getPrescriptionMedicationRequestResponseDtoList(List<PrescriptionTemplateMedicationDose> prescriptionMedicationDoseList) {
    sortMedicationDoseByMedicationSequence(prescriptionMedicationDoseList);
    sortMedicationDoseByDoseSequence(prescriptionMedicationDoseList);
    var referenceIdList = extractReferenceIdList(prescriptionMedicationDoseList);

    List<PrescriptionTemplateMedicationRequestResponseDto> prescriptionMedicationRequestDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<PrescriptionTemplateMedicationDose> tempList = prescriptionMedicationDoseList.stream()
          .filter(prescriptionMedicationDose -> prescriptionMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      PrescriptionTemplateMedicationRequestResponseDto prescriptionMedicationRequestDto = new PrescriptionTemplateMedicationRequestResponseDto();
      if (tempList.get(0).getPrescriptionTemplateMedication().getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionMedicationDtoList.add(mapPrescriptionTemplateMedicationDto(tempList.get(0).getPrescriptionTemplateMedication()));
        prescriptionDoseDtoList.add(mapPrescriptionTemplateDoseDto(tempList.get(0).getPrescriptionTemplateDose()));
        prescriptionMedicationRequestDto.setPrescriptionTemplateMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionTemplateDoseDtoList(prescriptionDoseDtoList);
      } else if (tempList.get(0).getPrescriptionTemplateMedication().getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionMedicationDtoList.add(mapPrescriptionTemplateMedicationDto(tempList.get(0).getPrescriptionTemplateMedication()));
        prescriptionDoseDtoList.addAll(tempList.stream()
            .map(favoriteMedicationDose -> mapPrescriptionTemplateDoseDto(favoriteMedicationDose.getPrescriptionTemplateDose()))
            .collect(Collectors.toList()));
        prescriptionMedicationRequestDto.setPrescriptionTemplateMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionTemplateDoseDtoList(prescriptionDoseDtoList);
      } else if (tempList.get(0).getPrescriptionTemplateMedication().getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionTemplateMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionTemplateDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionDoseDtoList.add(mapPrescriptionTemplateDoseDto(tempList.get(0).getPrescriptionTemplateDose()));
        prescriptionMedicationDtoList.addAll(tempList.stream()
            .map(prescriptionMedicationDose -> mapPrescriptionTemplateMedicationDto(prescriptionMedicationDose.getPrescriptionTemplateMedication()))
            .collect(Collectors.toList()));
        prescriptionMedicationRequestDto.setPrescriptionTemplateMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionTemplateDoseDtoList(prescriptionDoseDtoList);
      }
      prescriptionMedicationRequestDtoList.add(prescriptionMedicationRequestDto);
    }
    return prescriptionMedicationRequestDtoList;
  }

//  public Page<PrescriptionAdviceDto> searchPrescriptionAdviceList(PrescriptionAdviceSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);
//
//    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
//    var prescriptionAdviceList = query.from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
//        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList);
//  }
//
//  public Page<PrescriptionAdviceDto> searchPrescriptionAdvicePage(PrescriptionAdviceSearchDto searchDto) {
//    entityValidationService.validatePrescription(searchDto.getPrescriptionId());
//    Predicate predicate = getPrescriptionAdvicePredicate(searchDto);
//    Pageable pageable = getPageable(searchDto, PrescriptionAdviceSortKey.sortKeyMap);
//
//    final QPrescriptionAdvice pad = QPrescriptionAdvice.prescriptionAdvice;
//    final QPrescription p = new QPrescription("p");
//    final JPAQuery<PrescriptionAdvice> query = new JPAQuery<>(entityManager);
//    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionAdvice.class));
//    var prescriptionAdviceList = querydsl.applySorting(pageable.getSort(), query).from(pad)
//        .leftJoin(pad.prescription, p)
//        .where(predicate)
//        .fetch();
//
//    List<PrescriptionAdviceDto> resultList = prescriptionAdviceList.stream()
//        .map(prescriptionAdvice -> mapPrescriptionAdviceDto(prescriptionAdvice))
//        .collect(Collectors.toList());
//
//    return new PageImpl<>(resultList, pageable, query.fetchCount());
//  }
}
