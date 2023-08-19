package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.clinical_service.MinorOtRequestDto;
import co.egen.somch.common.dto.clinical_service.OtherServiceRequestDto;
import co.egen.somch.common.dto.clinical_service.request_dto.DischargeRequestDto;
import co.egen.somch.common.dto.opd_service.PrescriptionDto;
import co.egen.somch.common.dto.opd_service.PrescriptionProcedureDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionProcedure;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionProcedureTransform {
  public static List<PrescriptionProcedure> mapPrescriptionProcedureList(Prescription prescription, List<PrescriptionProcedureDto> prescriptionProcedureDtoList) {
    return prescriptionProcedureDtoList.stream()
      .map(procedureDto -> mapPrescriptionProcedure(prescription, procedureDto))
      .collect(Collectors.toList());
  }

  public static PrescriptionProcedure mapPrescriptionProcedure(Prescription prescription, PrescriptionProcedureDto procedureDto) {
    PrescriptionProcedure prescriptionProcedure = PrescriptionProcedure.builder()
      .id(procedureDto.getId())

      .userInput(procedureDto.getUserInput())
      .opdLookupDetailId(procedureDto.getOpdLookupDetailId())
      .opdLookupDetailName(procedureDto.getOpdLookupDetailName())
      .opdLookupDetailNcId(procedureDto.getOpdLookupDetailNcId())
      .opdLookupEnumKey(procedureDto.getOpdLookupEnumKey())
      .opdLookupEnumValue(procedureDto.getOpdLookupEnumValue())
      .patientId(prescription.getPatientId())
      .patientRegId(prescription.getPatientRegId())
      .prescriptionId(prescription.getId())
      .prescription(prescription)
      .prescriptionNcId(prescription.getPrescriptionNcId())
      .admissionId(prescription.getAdmissionId())
      .admissionNcId(prescription.getAdmissionNcId())
      .opdLookupDetailNcId(procedureDto.getOpdLookupDetailNcId())
      .onBehalfOfDoctorId(procedureDto.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(procedureDto.getOnBehalfOfDoctorName())
      .givenByNurseId(procedureDto.getGivenByNurseId())
      .givenByNurseName(procedureDto.getGivenByNurseName())
      .quantity(procedureDto.getQuantity())
      .quantityUnitId(procedureDto.getQuantityUnitId())
      .quantityUnitName(procedureDto.getQuantityUnitName())
      .remark(procedureDto.getRemark())
      .build();
    if (Objects.nonNull(procedureDto.getEnabled()) && procedureDto.getEnabled() == false) {
      prescriptionProcedure.setEnabled(false);
    }
    return prescriptionProcedure;
  }

  public static List<PrescriptionProcedureDto> mapPrescriptionProcedureDtoList(List<PrescriptionProcedure> prescriptionProcedureList) {
    return prescriptionProcedureList.stream()
      .map(prescriptionProcedure -> mapPrescriptionProcedureDto(prescriptionProcedure))
      .collect(Collectors.toList());
  }

  public static PrescriptionProcedureDto mapPrescriptionProcedureDto(PrescriptionProcedure procedure) {
    return PrescriptionProcedureDto.builder()
      .id(procedure.getId())
      .userInput(procedure.getUserInput())
      .opdLookupDetailId(procedure.getOpdLookupDetailId())
      .opdLookupDetailName(procedure.getOpdLookupDetailName())
      .opdLookupDetailNcId(procedure.getOpdLookupDetailNcId())
      .opdLookupEnumKey(procedure.getOpdLookupEnumKey())
      .opdLookupEnumValue(procedure.getOpdLookupEnumValue())
      .prescriptionId(procedure.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
      .patientId(procedure.getPatientId())
      .patientRegId(procedure.getPatientRegId())
      .prescriptionNcId(procedure.getPrescriptionNcId())
      .admissionId(procedure.getAdmissionId())
      .admissionNcId(procedure.getAdmissionNcId())
      .onBehalfOfDoctorId(procedure.getOnBehalfOfDoctorId())
      .onBehalfOfDoctorName(procedure.getOnBehalfOfDoctorName())
      .givenByNurseId(procedure.getGivenByNurseId())
      .givenByNurseName(procedure.getGivenByNurseName())
      .quantity(procedure.getQuantity())
      .quantityUnitId(procedure.getQuantityUnitId())
      .quantityUnitName(procedure.getQuantityUnitName())
      .remark(procedure.getRemark())
      .enabled(procedure.getEnabled())
      .opdLookupDetailNcId(procedure.getOpdLookupDetailNcId())
      .createdDate(procedure.getCreatedDate())
      .lastModifiedDate(procedure.getLastModifiedDate())
      .build();
  }
}
