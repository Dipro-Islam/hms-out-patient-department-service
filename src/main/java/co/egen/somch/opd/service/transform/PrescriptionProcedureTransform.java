package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionProcedure;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionProcedureTransform {
  public static List<PrescriptionProcedure> mapPrescriptionProcedureList(Prescription prescription, PrescriptionDto prescriptionDto) {

    return prescriptionDto.getPrescriptionProcedureDtoList().stream()
        .map(procedureDto -> mapPrescriptionProcedure(prescription, procedureDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionProcedure mapPrescriptionProcedure(Prescription prescription, PrescriptionProcedureDto procedureDto) {

    return PrescriptionProcedure.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(procedureDto.getAdmissionId())
        .procedureId(procedureDto.getProcedureId())
        .procedureName(procedureDto.getProcedureName())
        .build();
  }

  public static List<PrescriptionProcedureDto> mapPrescriptionProcedureDtoList(List<PrescriptionProcedure> prescriptionProcedureList, PrescriptionDto prescriptionDto) {
    return prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionDto, prescriptionProcedure))
        .collect(Collectors.toList());
  }

  public static PrescriptionProcedureDto mapPrescriptionProcedureDto(PrescriptionDto prescriptionDto, PrescriptionProcedure procedure) {
    return PrescriptionProcedureDto.builder()
        .id(procedure.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(procedure.getAdmissionId())
        .procedureId(procedure.getProcedureId())
        .procedureName(procedure.getProcedureName())
        .createdDate(procedure.getCreatedDate())
        .lastModifiedDate(procedure.getLastModifiedDate())
        .build();
  }
}
