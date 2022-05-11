package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PatientVitalDto;
import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.entity.PatientVital;

import java.util.Objects;

public class PatientVitalTransform {
  public static PatientVitalDto preparePatientVitalDto(PatientVital patientVital, PatientVitalDto patientVitalDto) {
    return patientVitalDto
        .setId(patientVital.getId())
        .setPrescriptionId(patientVital.getPrescriptionId())
        .setAdmissionId(patientVital.getAdmissionId())
        .setHeightValue(patientVital.getHeightValue())
        .setWeightValue(patientVital.getWeightValue())
        .setTemperatureValue(patientVital.getTemperatureValue())
        .setPulseValue(patientVital.getPulseValue())
        .setBloodPressureValue(patientVital.getBloodPressureValue())
        .setBloodPressureValueSys(patientVital.getBloodPressureValueSys())
        .setBloodPressureValueDia(patientVital.getBloodPressureValueDia())
        .setBloodGlucoseTime(patientVital.getBloodGlucoseTime())
        .setBloodGlucoseMeasurementUnit(patientVital.getBloodGlucoseMeasurementUnit())
        .setPastMedicineHistory(patientVital.getPastMedicineHistory())
        .setHeartRate(patientVital.getHeartRate())
        .setHeartRateTime(patientVital.getHeartRateTime())
        .setTemperatureValueTime(patientVital.getTemperatureValueTime())
        .setChiefComplaintId(patientVital.getChiefComplaintId())
        .setChiefComplaints(patientVital.getChiefComplaints())
        .setPulseType(patientVital.getPulseType())
        .setPulseTypeName(patientVital.getPulseTypeName())
        .setPrescriptionDto(
            Objects.nonNull(patientVital.getPrescription()) ?
                PrescriptionTransform.preparePrescriptionDto(patientVital.getPrescription(), new PrescriptionDto()) : null
        );
  }
}
