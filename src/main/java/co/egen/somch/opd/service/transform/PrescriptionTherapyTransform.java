package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionTherapyDto;
import co.egen.somch.opd.entity.PrescriptionTherapy;

import java.util.List;
import java.util.stream.Collectors;


public class PrescriptionTherapyTransform {

  public static PrescriptionTherapyDto toPrescriptionTherapyDto(PrescriptionTherapy prescriptionTherapy) {

    PrescriptionTherapyDto prescriptionTherapyDto = PrescriptionTherapyDto.builder()
      .id(prescriptionTherapy.getId())

      .enabled(prescriptionTherapy.getEnabled())
      .build();

    return prescriptionTherapyDto;
  }

  public static PrescriptionTherapy toPrescriptionTherapy(PrescriptionTherapyDto prescriptionTherapyDto) {

    PrescriptionTherapy prescriptionTherapy = PrescriptionTherapy.builder()
      .id(prescriptionTherapyDto.getId())
      .build();
    prescriptionTherapy.setEnabled(prescriptionTherapyDto.getEnabled());

    return prescriptionTherapy;
  }

  public static List<PrescriptionTherapyDto> toPrescriptionTherapyDtoList(List<PrescriptionTherapy> prescriptionTherapyList) {
    return prescriptionTherapyList.stream()
            .map(prescriptionTherapy -> toPrescriptionTherapyDto(prescriptionTherapy))
            .collect(Collectors.toList());
  }

  public static List<PrescriptionTherapy> toPrescriptionTherapyList(List<PrescriptionTherapyDto> prescriptionTherapyDtoList) {
    return prescriptionTherapyDtoList.parallelStream().map(PrescriptionTherapyTransform::toPrescriptionTherapy).collect(Collectors.toList());
  }

}
