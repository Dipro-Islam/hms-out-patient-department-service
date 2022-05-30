package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionPatientVitalDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.PrescriptionPatientVital;

import java.util.Objects;

public class PatientVitalTransform {
  public static PrescriptionPatientVitalDto preparePatientVitalDto(PrescriptionPatientVital patientVital, PrescriptionPatientVitalDto.PatientVitalDtoBuilder builderDto) {
    return builderDto
        .id(patientVital.getId())
        .prescriptionId(patientVital.getPrescriptionId())
        .admissionId(patientVital.getAdmissionId())
        .heightValue(patientVital.getHeightValue())
        .weightValue(patientVital.getWeightValue())
        .temperatureValue(patientVital.getTemperatureValue())
        .pulseValue(patientVital.getPulseValue())
        .bloodPressureValue(patientVital.getBloodPressureValue())
        .bloodPressureValueSys(patientVital.getBloodPressureValueSys())
        .bloodPressureValueDia(patientVital.getBloodPressureValueDia())
        .bloodGlucoseTime(patientVital.getBloodGlucoseTime())
        .bloodGlucoseMeasurementUnit(patientVital.getBloodGlucoseMeasurementUnit())
        .pastMedicineHistory(patientVital.getPastMedicineHistory())
        .heartRate(patientVital.getHeartRate())
        .heartRateTime(patientVital.getHeartRateTime())
        .temperatureValueTime(patientVital.getTemperatureValueTime())
        .chiefComplaintId(patientVital.getChiefComplaintId())
        .chiefComplaints(patientVital.getChiefComplaints())
        .pulseType(patientVital.getPulseType())
        .pulseTypeName(patientVital.getPulseTypeName())
        .prescriptionDto(
            Objects.nonNull(patientVital.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientVital.getPrescription(), PrescriptionDto.builder()) : null
        )
        .createdDate(patientVital.getCreatedDate())
        .lastModifiedDate(patientVital.getLastModifiedDate())
        .build();
  }
}
