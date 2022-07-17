package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionProcedure;

import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionTemplateProcedureTransform {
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
        .opdLookupDetailNcId(procedureDto.getOpdLookupDetailNcId())
        .build();
  }

  public static List<PrescriptionProcedureDto> mapPrescriptionProcedureDtoList(List<PrescriptionProcedure> prescriptionProcedureList) {
    return prescriptionProcedureList.stream()
        .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
        .collect(Collectors.toList());
  }

  public static PrescriptionProcedureDto mapPrescriptionProcedureDto(PrescriptionProcedure procedure) {
    return PrescriptionProcedureDto.builder()
        .id(procedure.getId())
        .prescriptionId(procedure.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(procedure.getPrescriptionNcId())
        .admissionId(procedure.getAdmissionId())
        .procedureId(procedure.getProcedureId())
        .procedureName(procedure.getProcedureName())
        .opdLookupDetailNcId(procedure.getOpdLookupDetailNcId())
        .createdDate(procedure.getCreatedDate())
        .lastModifiedDate(procedure.getLastModifiedDate())
        .build();
  }
}
