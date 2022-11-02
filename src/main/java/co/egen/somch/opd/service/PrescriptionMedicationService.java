package co.egen.somch.opd.service;

import co.egen.somch.common.dto.opd_service.PrescriptionDoseDto;
import co.egen.somch.common.dto.opd_service.PrescriptionMedicationDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationReplaceRequestResponseDto;
import co.egen.somch.common.dto.opd_service.request_response.PrescriptionMedicationRequestResponseDto;
import co.egen.somch.opd.controller.request_dto.PrescriptionMedicationSearchDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionDose;
import co.egen.somch.opd.entity.PrescriptionMedication;
import co.egen.somch.opd.entity.PrescriptionMedicationDose;
import co.egen.somch.opd.entity.QPrescriptionDose;
import co.egen.somch.opd.entity.QPrescriptionMedication;
import co.egen.somch.opd.entity.QPrescriptionMedicationDose;
import co.egen.somch.opd.repository.PrescriptionDoseRepository;
import co.egen.somch.opd.repository.PrescriptionMedicationDoseRepository;
import co.egen.somch.opd.repository.PrescriptionMedicationRepository;
import co.egen.somch.opd.service.enums.PrescriptionMedicationSortKey;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.PathBuilderFactory;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.AllArgsConstructor;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.support.Querydsl;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import java.util.*;
import java.util.stream.Collectors;

import static co.egen.somch.common.enums.opd_service.MedicationType.MULTI_MEDICATION_SINGLE_DOSE;
import static co.egen.somch.common.enums.opd_service.MedicationType.SINGLE_MEDICATION_MULTI_DOSE;
import static co.egen.somch.common.enums.opd_service.MedicationType.SINGLE_MEDICATION_SINGLE_DOSE;
import static co.egen.somch.common.utill.PageSortUtil.getPageable;
import static co.egen.somch.common.utill.PageSortUtil.getSort;
import static co.egen.somch.opd.service.predicate.PrescriptionMedicationPredicateService.getPrescriptionMedicationPredicate;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDose;
import static co.egen.somch.opd.service.transform.PrescriptionDoseTransform.mapPrescriptionDoseDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationDoseTransform.mapPrescriptionMedicationDose;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedication;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationDto;
import static co.egen.somch.opd.service.transform.PrescriptionMedicationTransform.mapPrescriptionMedicationReplaceRequestResponseDto;

@Service
@AllArgsConstructor
public class PrescriptionMedicationService {
  private final EntityManager entityManager;
  private final PrescriptionDoseRepository prescriptionDoseRepository;
  private final PrescriptionMedicationRepository prescriptionMedicationRepository;
  private final PrescriptionMedicationDoseRepository prescriptionMedicationDoseRepository;

  public void savePrescriptionMedication(Prescription prescription, List<PrescriptionMedicationRequestResponseDto> prescriptionMedicationRequestResponseDtoList) {
    for (PrescriptionMedicationRequestResponseDto prescriptionMedicationRequestDto : prescriptionMedicationRequestResponseDtoList) {
      List<PrescriptionMedicationDto> prescriptionMedicationDtoList = prescriptionMedicationRequestDto.getPrescriptionMedicationDtoList();
      for (PrescriptionMedicationDto prescriptionMedicationDto : prescriptionMedicationDtoList) {
        prescriptionMedicationDto.setGivenMedicineQuantity(0.0);
        prescriptionMedicationDto.setReplaceMedicineId(null);
        prescriptionMedicationDto.setReplaceMedicineName(null);
        prescriptionMedicationDto.setGivenReplaceMedicineQuantity(0.0);
      }
      List<PrescriptionDoseDto> prescriptionDoseDtoList = prescriptionMedicationRequestDto.getPrescriptionDoseDtoList();
      if (prescriptionMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        preparePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      } else if (prescriptionMedicationRequestDto.getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        preparePrescriptionMedicationRequestResponseDtoWithMultipleMedication(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      } else if (prescriptionMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        preparePrescriptionMedicationRequestResponseDtoWithMultipleDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      }
    }
  }

  public Page<PrescriptionMedicationRequestResponseDto> searchPrescriptionMedicationList(PrescriptionMedicationSearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicationPredicate(searchDto);
    Sort sort = getSort(searchDto, PrescriptionMedicationSortKey.sortKeyMap);
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedicationDose.class));
    var prescriptionMedicationDtoList = querydsl.applySorting(sort, query).from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(md.prescriptionDose, d).fetchJoin()
        .where(predicate)
        .fetch();
    return new PageImpl<>(getPrescriptionMedicationRequestResponseDtoList(prescriptionMedicationDtoList));
  }

  public Page<PrescriptionMedicationRequestResponseDto> searchPrescriptionMedicationPage(PrescriptionMedicationSearchDto searchDto) {
    Predicate predicate = getPrescriptionMedicationPredicate(searchDto);
    Pageable pageable = getPageable(searchDto, PrescriptionMedicationSortKey.sortKeyMap);

    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);
    Querydsl querydsl = new Querydsl(entityManager, (new PathBuilderFactory()).create(PrescriptionMedicationDose.class));
    var prescriptionMedicationDtoList = querydsl.applySorting(pageable.getSort(), query).from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(md.prescriptionDose, d).fetchJoin()
        .where(predicate)
        .limit(pageable.getPageSize())
        .offset(pageable.getOffset())
        .fetch();
    return new PageImpl<>(getPrescriptionMedicationRequestResponseDtoList(prescriptionMedicationDtoList), pageable, query.fetchCount());
  }

  public List<PrescriptionMedicationRequestResponseDto> prescriptionMedicationDoseDtoByPrescriptionId(String prescriptionId) {
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);
    var prescriptionMedicationDtoList = query.from(md)
        .leftJoin(md.prescriptionMedication, m).fetchJoin()
        .leftJoin(md.prescriptionDose, d).fetchJoin()
        .where(m.prescriptionId.eq(prescriptionId))
        .fetch();
    return getPrescriptionMedicationRequestResponseDtoList(prescriptionMedicationDtoList);
  }

//  public List<PrescriptionMedicationQuantityDto> getPrescriptionMedicationQuantityByPrescriptionId(String id) {
//    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
//    final QPrescriptionMedicationDose md = QPrescriptionMedicationDose.prescriptionMedicationDose;
//    final QPrescriptionDose d = QPrescriptionDose.prescriptionDose;
//    final JPAQuery<PrescriptionMedicationDose> query = new JPAQuery<>(entityManager);
//    var prescriptionMedicationDoseDtoList = query.from(md)
//            .leftJoin(md.prescriptionMedication, m).fetchJoin()
//            .leftJoin(md.prescriptionDose, d).fetchJoin()
//            .where(m.prescriptionId.eq(id))
//            .fetch();
//    return getPrescriptionMedicationQuantityDtoList(prescriptionMedicationDoseDtoList);
//  }

  public PrescriptionMedicationReplaceRequestResponseDto updatePrescriptionMedicationReplaceData(PrescriptionMedicationReplaceRequestResponseDto prescriptionMedicationReplaceRequestResponseDto) {
    final QPrescriptionMedication m = QPrescriptionMedication.prescriptionMedication;
    JPAQueryFactory jpaQueryFactory = new JPAQueryFactory(entityManager);
    for (PrescriptionMedicationReplaceDto prescriptionMedicationReplaceDto : prescriptionMedicationReplaceRequestResponseDto.getPrescriptionMedicationReplaceDtoList()) {
      jpaQueryFactory.update(m)
              .set(m.givenMedicineQuantity, prescriptionMedicationReplaceDto.getGivenMedicineQuantity())
              .set(m.givenReplaceMedicineQuantity, prescriptionMedicationReplaceDto.getGivenReplaceMedicineQuantity())
              .set(m.replaceMedicineId, prescriptionMedicationReplaceDto.getReplaceMedicineId())
              .set(m.replaceMedicineName, prescriptionMedicationReplaceDto.getReplaceMedicineName())
              .set(m.replaceMedicineGivenBy, prescriptionMedicationReplaceDto.getReplaceMedicineGivenBy())
              .where(m.prescriptionId.eq(prescriptionMedicationReplaceDto.getMedicationId())
                      .and(m.prescriptionId.eq(prescriptionMedicationReplaceDto.getPrescriptionId()))
                      .and(m.enabled.eq(true)))
              .execute();
    }
    List<String> medicationIdList = prescriptionMedicationReplaceRequestResponseDto.getPrescriptionMedicationReplaceDtoList().stream()
            .map(prescriptionMedicationReplaceDto -> prescriptionMedicationReplaceDto.getMedicationId())
            .collect(Collectors.toList());
    final JPAQuery<PrescriptionMedication> query = new JPAQuery<>(entityManager);
    var prescriptionMedicationDtoList = query.from(m)
            .where(m.prescriptionId.eq(prescriptionMedicationReplaceRequestResponseDto.getPrescriptionMedicationReplaceDtoList().get(0).getPrescriptionId())
                    .and(m.id.in(medicationIdList)))
            .fetch();

    List<PrescriptionMedicationReplaceDto> prescriptionMedicationReplaceDtoList = prescriptionMedicationDtoList.stream()
            .map(prescriptionMedication -> mapPrescriptionMedicationReplaceRequestResponseDto(prescriptionMedication)).collect(Collectors.toList());

    return PrescriptionMedicationReplaceRequestResponseDto.builder()
            .prescriptionMedicationReplaceDtoList(prescriptionMedicationReplaceDtoList)
            .build();
  }

//  private List<PrescriptionMedicationQuantityDto> getPrescriptionMedicationQuantityDtoList(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
//    sortMedicationDoseByMedicationSequence(prescriptionMedicationDoseList);
//    sortMedicationDoseByDoseSequence(prescriptionMedicationDoseList);
//    var referenceIdList = extractReferenceIdList(prescriptionMedicationDoseList);
//
//    List<PrescriptionMedicationQuantityDto> prescriptionMedicationQuantityDtoList = new ArrayList<>();
//    for (String referenceId : referenceIdList) {
//      List<PrescriptionMedicationDose> tempList = prescriptionMedicationDoseList.stream()
//              .filter(prescriptionMedicationDose -> prescriptionMedicationDose.getReferenceId().equals(referenceId))
//              .collect(Collectors.toList());
//      if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
//        PrescriptionMedicationQuantityDto prescriptionMedicationQuantityDto = new PrescriptionMedicationQuantityDto();
//        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
//        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(tempList.get(0).getPrescriptionDose()));
//        mapPrescriptionMedicationQuantityDto(tempList.get(0).getPrescriptionMedication(), prescriptionMedicationQuantityDto, prescriptionDoseDtoList);
//        prescriptionMedicationQuantityDtoList.add(prescriptionMedicationQuantityDto);
//      } else if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
//        PrescriptionMedicationQuantityDto prescriptionMedicationQuantityDto = new PrescriptionMedicationQuantityDto();
//        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
//        prescriptionDoseDtoList.addAll(tempList.stream()
//                .map(favoriteMedicationDose -> mapPrescriptionDoseDto(favoriteMedicationDose.getPrescriptionDose()))
//                .collect(Collectors.toList()));
//        mapPrescriptionMedicationQuantityDto(tempList.get(0).getPrescriptionMedication(), prescriptionMedicationQuantityDto, prescriptionDoseDtoList);
//        prescriptionMedicationQuantityDtoList.add(prescriptionMedicationQuantityDto);
//      } else if (tempList.get(0).getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
//        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
//        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(tempList.get(0).getPrescriptionDose()));
//        List<PrescriptionMedicationQuantityDto> tempResponseList = tempList.stream()
//                .map(prescriptionMedicationDose -> {
//                  PrescriptionMedicationQuantityDto prescriptionMedicationRequestDto = new PrescriptionMedicationQuantityDto();
//                  mapPrescriptionMedicationQuantityDto(prescriptionMedicationDose.getPrescriptionMedication(), prescriptionMedicationRequestDto, prescriptionDoseDtoList);
//                  return prescriptionMedicationRequestDto;
//                        })
//                .collect(Collectors.toList());
//        prescriptionMedicationQuantityDtoList.addAll(tempResponseList);
//      }
//    }
//    return prescriptionMedicationQuantityDtoList;
//  }

  public void updatePrescriptionMedication(Prescription prescription, List<PrescriptionMedicationRequestResponseDto> prescriptionMedicationRequestResponseDtoList) {
    for (PrescriptionMedicationRequestResponseDto prescriptionMedicationRequestDto : prescriptionMedicationRequestResponseDtoList) {
      List<PrescriptionMedicationDto> prescriptionMedicationDtoList = prescriptionMedicationRequestDto.getPrescriptionMedicationDtoList();
      List<PrescriptionDoseDto> prescriptionDoseDtoList = prescriptionMedicationRequestDto.getPrescriptionDoseDtoList();
      if (prescriptionMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        updatePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      } else if (prescriptionMedicationRequestDto.getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        updatePrescriptionMedicationRequestResponseDtoWithMultipleMedication(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      } else if (prescriptionMedicationRequestDto.getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        updatePrescriptionMedicationRequestResponseDtoWithMultipleDose(prescription, prescriptionMedicationDtoList, prescriptionDoseDtoList);
      }
    }
  }

  private PrescriptionMedicationRequestResponseDto updatePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    String referenceId = UUID.randomUUID().toString();
    if(Objects.isNull(prescriptionMedicationDto.getId()) && Objects.isNull(prescriptionDoseDto.getId())) {
      prescriptionDoseDto.setReferenceId(referenceId);
      prescriptionMedicationDto.setReferenceId(referenceId);
    } else if(Objects.isNull(prescriptionMedicationDto.getId())) {
        prescriptionMedicationDto.setReferenceId(prescriptionDoseDto.getReferenceId());
    } else if(Objects.isNull(prescriptionDoseDto.getId())) {
        prescriptionDoseDto.setReferenceId(prescriptionMedicationDto.getReferenceId());
    } else {
      referenceId = prescriptionMedicationDto.getReferenceId();
    }

    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationDoseRepository.getMedicationDoseListByReferenceId(referenceId);
    if(CollectionUtils.isEmpty(prescriptionMedicationDoseList)) {
      prescriptionMedicationDoseRepository.save(mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, SINGLE_MEDICATION_SINGLE_DOSE));
    }

    return PrescriptionMedicationRequestResponseDto.builder()
            .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
            .prescriptionDoseDtoList(prescriptionDoseDtoList)
            .build();
  }

  private PrescriptionMedicationRequestResponseDto updatePrescriptionMedicationRequestResponseDtoWithMultipleMedication(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    if(Objects.isNull(prescriptionDoseDto.getId())) {
      prescriptionDoseDto.setReferenceId(referenceId);
    } else {
        referenceId = prescriptionDoseDto.getReferenceId();
    }
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    for (PrescriptionMedicationDto prescriptionMedicationDto : prescriptionMedicationDtoList) {
      if(Objects.isNull(prescriptionMedicationDto.getId())) {
        prescriptionMedicationDto.setReferenceId(referenceId);
      }
    }

    List<PrescriptionMedication> prescriptionMedicationList = prescriptionMedicationRepository.saveAll(prescriptionMedicationDtoList.stream()
            .map(prescriptionMedicationDto -> mapPrescriptionMedication(prescription, prescriptionMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDto> savedFavoriteMedicationDtoList = prescriptionMedicationList.stream()
            .map(prescriptionMedication -> mapPrescriptionMedicationDto(prescriptionMedication)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> savedPrescriptionMedicationDoseList = prescriptionMedicationDoseRepository.getMedicationDoseListByReferenceId(referenceId);
    Map<String, PrescriptionMedicationDose> prescriptionMedicationDoseMap = savedPrescriptionMedicationDoseList.stream()
            .collect(Collectors.toMap(prescriptionMedicationDose -> prescriptionMedicationDose.getPrescriptionMedicationId(), prescriptionMedicationDose -> prescriptionMedicationDose));

    if (prescriptionDose.getEnabled().equals(false)) {
      List<PrescriptionMedicationDose> prescriptionMedicationDoseList = savedPrescriptionMedicationDoseList.stream()
              .map(prescriptionMedicationDose -> {
                prescriptionMedicationDose.setEnabled(false);
                return prescriptionMedicationDose;
              }).collect(Collectors.toList());
      prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
    } else {
      List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationList.stream()
              .map(prescriptionMedication -> {
                PrescriptionMedicationDose prescriptionMedicationDose = prescriptionMedicationDoseMap.get(prescriptionMedication.getId());
                if (prescriptionMedication.getEnabled().equals(false)) {
                  prescriptionMedicationDose.setEnabled(false);
                }
                return prescriptionMedicationDose;
              }).collect(Collectors.toList());
      prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
    }

    List<PrescriptionMedicationDose> newPrescriptionMedicationDoseList = prescriptionMedicationList.stream()
            .filter(prescriptionMedication -> Objects.isNull(prescriptionMedicationDoseMap.get(prescriptionMedication.getId())))
            .map(prescriptionMedication -> mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, MULTI_MEDICATION_SINGLE_DOSE)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(newPrescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
            .prescriptionMedicationDtoList(savedFavoriteMedicationDtoList)
            .prescriptionDoseDtoList(prescriptionDoseDtoList)
            .build();
  }

  private PrescriptionMedicationRequestResponseDto updatePrescriptionMedicationRequestResponseDtoWithMultipleDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    if(Objects.isNull(prescriptionMedicationDto.getId())) {
        prescriptionMedicationDto.setReferenceId(referenceId);
    } else {
        referenceId = prescriptionMedicationDto.getReferenceId();
    }
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    for (PrescriptionDoseDto prescriptionDoseDto : prescriptionDoseDtoList) {
        if(Objects.isNull(prescriptionDoseDto.getId())) {
            prescriptionDoseDto.setReferenceId(referenceId);
        }
    }

    List<PrescriptionDose> prescriptionDoseList = prescriptionDoseRepository.saveAll(prescriptionDoseDtoList.stream()
            .map(doseDto -> mapPrescriptionDose(prescription, doseDto)).collect(Collectors.toList()));
    List<PrescriptionDoseDto> savedPrescriptionDoseDtoList = prescriptionDoseList.stream()
            .map(prescriptionDose -> mapPrescriptionDoseDto(prescriptionDose)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> savedPrescriptionMedicationDoseList = prescriptionMedicationDoseRepository.getMedicationDoseListByReferenceId(referenceId);
    Map<String, PrescriptionMedicationDose> prescriptionMedicationDoseMap = savedPrescriptionMedicationDoseList.stream()
            .collect(Collectors.toMap(prescriptionMedicationDose -> prescriptionMedicationDose.getPrescriptionDoseId(), prescriptionMedicationDose -> prescriptionMedicationDose));

    if (prescriptionMedication.getEnabled().equals(false)) {
      List<PrescriptionMedicationDose> prescriptionMedicationDoseList = savedPrescriptionMedicationDoseList.stream()
              .map(prescriptionMedicationDose -> {
                prescriptionMedicationDose.setEnabled(false);
                return prescriptionMedicationDose;
              }).collect(Collectors.toList());
      prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
    } else {
      List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionDoseList.stream()
              .map(prescriptionDose -> {
                PrescriptionMedicationDose prescriptionMedicationDose = prescriptionMedicationDoseMap.get(prescriptionDose.getId());
                if (prescriptionDose.getEnabled().equals(false)) {
                  prescriptionMedicationDose.setEnabled(false);
                }
                return prescriptionMedicationDose;
              }).collect(Collectors.toList());
      prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);
    }

    List<PrescriptionMedicationDose> newPrescriptionMedicationDoseList = prescriptionDoseList.stream()
            .filter(prescriptionDose -> Objects.isNull(prescriptionMedicationDoseMap.get(prescriptionDose.getId())))
            .map(prescriptionDose -> mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, SINGLE_MEDICATION_MULTI_DOSE)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(newPrescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
            .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
            .prescriptionDoseDtoList(savedPrescriptionDoseDtoList)
            .build();
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithMultipleMedication(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    prescriptionDoseDto.setReferenceId(referenceId);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    for (PrescriptionMedicationDto prescriptionMedicationDto : prescriptionMedicationDtoList) {
      prescriptionMedicationDto.setReferenceId(referenceId);
    }

    List<PrescriptionMedication> prescriptionMedicationList = prescriptionMedicationRepository.saveAll(prescriptionMedicationDtoList.stream()
        .map(prescriptionMedicationDto -> mapPrescriptionMedication(prescription, prescriptionMedicationDto)).collect(Collectors.toList()));
    List<PrescriptionMedicationDto> savedFavoriteMedicationDtoList = prescriptionMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionMedicationDto(prescriptionMedication)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionMedicationList.stream()
        .map(prescriptionMedication -> mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, MULTI_MEDICATION_SINGLE_DOSE)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(savedFavoriteMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithMultipleDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    prescriptionMedicationDto.setReferenceId(referenceId);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    for (PrescriptionDoseDto prescriptionDoseDto : prescriptionDoseDtoList) {
      prescriptionDoseDto.setReferenceId(referenceId);
    }
    List<PrescriptionDose> prescriptionDoseList = prescriptionDoseRepository.saveAll(prescriptionDoseDtoList.stream()
        .map(doseDto -> mapPrescriptionDose(prescription, doseDto)).collect(Collectors.toList()));
    List<PrescriptionDoseDto> savedPrescriptionDoseDtoList = prescriptionDoseList.stream()
        .map(prescriptionDose -> mapPrescriptionDoseDto(prescriptionDose)).collect(Collectors.toList());

    List<PrescriptionMedicationDose> prescriptionMedicationDoseList = prescriptionDoseList.stream()
        .map(prescriptionDose -> mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, SINGLE_MEDICATION_MULTI_DOSE)).collect(Collectors.toList());
    prescriptionMedicationDoseRepository.saveAll(prescriptionMedicationDoseList);

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(savedPrescriptionDoseDtoList)
        .build();
  }

  private PrescriptionMedicationRequestResponseDto preparePrescriptionMedicationRequestResponseDtoWithSingleMedicationAndDose(Prescription prescription, List<PrescriptionMedicationDto> prescriptionMedicationDtoList, List<PrescriptionDoseDto> prescriptionDoseDtoList) {
    String referenceId = UUID.randomUUID().toString();
    PrescriptionDoseDto prescriptionDoseDto = prescriptionDoseDtoList.get(0);
    prescriptionDoseDto.setReferenceId(referenceId);
    PrescriptionDose prescriptionDose = prescriptionDoseRepository.save(mapPrescriptionDose(prescription, prescriptionDoseDto));
    prescriptionDoseDto.setId(prescriptionDose.getId());
    prescriptionDoseDto.setCreatedDate(prescriptionDose.getCreatedDate());
    prescriptionDoseDto.setLastModifiedDate(prescriptionDose.getLastModifiedDate());

    PrescriptionMedicationDto prescriptionMedicationDto = prescriptionMedicationDtoList.get(0);
    prescriptionMedicationDto.setReferenceId(referenceId);
    PrescriptionMedication prescriptionMedication = prescriptionMedicationRepository.save(mapPrescriptionMedication(prescription, prescriptionMedicationDto));
    prescriptionMedicationDto.setId(prescriptionMedication.getId());
    prescriptionMedicationDto.setCreatedDate(prescriptionMedication.getCreatedDate());
    prescriptionMedicationDto.setLastModifiedDate(prescriptionMedication.getLastModifiedDate());

    prescriptionMedicationDoseRepository.save(mapPrescriptionMedicationDose(prescriptionMedication, prescriptionDose, SINGLE_MEDICATION_SINGLE_DOSE));

    return PrescriptionMedicationRequestResponseDto.builder()
        .prescriptionMedicationDtoList(prescriptionMedicationDtoList)
        .prescriptionDoseDtoList(prescriptionDoseDtoList)
        .build();
  }

  private void sortMedicationDoseByDoseSequence(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    Comparator<PrescriptionMedicationDose> compareByDoseSequence = (PrescriptionMedicationDose o1, PrescriptionMedicationDose o2) -> o1.getPrescriptionDose().getDoseSequence()
        .compareTo(o2.getPrescriptionDose().getDoseSequence());
    Collections.sort(prescriptionMedicationDoseList, compareByDoseSequence);
  }

  private void sortMedicationDoseByMedicationSequence(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    Comparator<PrescriptionMedicationDose> compareByMedicationSequence = (PrescriptionMedicationDose o1, PrescriptionMedicationDose o2) -> o1.getPrescriptionMedication().getMedicationSequence()
        .compareTo(o2.getPrescriptionMedication().getMedicationSequence());
    Collections.sort(prescriptionMedicationDoseList, compareByMedicationSequence);
  }

  private List<String> extractReferenceIdList(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    return prescriptionMedicationDoseList.stream()
        .map(prescriptionMedicationDose -> prescriptionMedicationDose.getReferenceId())
        .distinct()
        .collect(Collectors.toList());
  }

  private List<PrescriptionMedicationRequestResponseDto> getPrescriptionMedicationRequestResponseDtoList(List<PrescriptionMedicationDose> prescriptionMedicationDoseList) {
    sortMedicationDoseByMedicationSequence(prescriptionMedicationDoseList);
    sortMedicationDoseByDoseSequence(prescriptionMedicationDoseList);
    var referenceIdList = extractReferenceIdList(prescriptionMedicationDoseList);

    List<PrescriptionMedicationRequestResponseDto> prescriptionMedicationRequestDtoList = new ArrayList<>();
    for (String referenceId : referenceIdList) {
      List<PrescriptionMedicationDose> tempList = prescriptionMedicationDoseList.stream()
          .filter(prescriptionMedicationDose -> prescriptionMedicationDose.getReferenceId().equals(referenceId))
          .collect(Collectors.toList());

      PrescriptionMedicationRequestResponseDto prescriptionMedicationRequestDto = new PrescriptionMedicationRequestResponseDto();
      if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(tempList.get(0).getPrescriptionMedication()));
        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(tempList.get(0).getPrescriptionDose()));
        prescriptionMedicationRequestDto.setPrescriptionMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionDoseDtoList(prescriptionDoseDtoList);
        prescriptionMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(SINGLE_MEDICATION_MULTI_DOSE)) {
        List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionMedicationDtoList.add(mapPrescriptionMedicationDto(tempList.get(0).getPrescriptionMedication()));
        prescriptionDoseDtoList.addAll(tempList.stream()
            .map(favoriteMedicationDose -> mapPrescriptionDoseDto(favoriteMedicationDose.getPrescriptionDose()))
            .collect(Collectors.toList()));
        prescriptionMedicationRequestDto.setPrescriptionMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionDoseDtoList(prescriptionDoseDtoList);
        prescriptionMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      } else if (tempList.get(0).getMedicationType().equals(MULTI_MEDICATION_SINGLE_DOSE)) {
        List<PrescriptionMedicationDto> prescriptionMedicationDtoList = new ArrayList<>();
        List<PrescriptionDoseDto> prescriptionDoseDtoList = new ArrayList<>();
        prescriptionDoseDtoList.add(mapPrescriptionDoseDto(tempList.get(0).getPrescriptionDose()));
        prescriptionMedicationDtoList.addAll(tempList.stream()
            .map(prescriptionMedicationDose -> mapPrescriptionMedicationDto(prescriptionMedicationDose.getPrescriptionMedication()))
            .collect(Collectors.toList()));
        prescriptionMedicationRequestDto.setPrescriptionMedicationDtoList(prescriptionMedicationDtoList);
        prescriptionMedicationRequestDto.setPrescriptionDoseDtoList(prescriptionDoseDtoList);
        prescriptionMedicationRequestDto.setMedicationType(tempList.get(0).getMedicationType());
        prescriptionMedicationRequestDto.setReferenceId(tempList.get(0).getReferenceId());
      }
      prescriptionMedicationRequestDtoList.add(prescriptionMedicationRequestDto);
    }
    return prescriptionMedicationRequestDtoList;
  }
}
