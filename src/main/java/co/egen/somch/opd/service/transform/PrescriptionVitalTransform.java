package co.egen.somch.opd.service.transform;

import co.egen.somch.common.dto.opd_service.PrescriptionVitalDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionVital;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionVitalTransform {
  public static List<PrescriptionVital> mapPrescriptionVitalList(Prescription prescription, List<PrescriptionVitalDto> prescriptionVitalDtoList) {
    return prescriptionVitalDtoList.stream()
            .map(prescriptionVitalDto -> mapPrescriptionVital(prescription, prescriptionVitalDto))
            .collect(Collectors.toList());
  }

  public static PrescriptionVital mapPrescriptionVital(Prescription prescription, PrescriptionVitalDto prescriptionVitalDto) {
    PrescriptionVital prescriptionVital = PrescriptionVital.builder()
            .id(prescriptionVitalDto.getId())
            .prescriptionId(prescription.getId())
            .prescription(prescription)
            .prescriptionNcId(prescription.getPrescriptionNcId())
            .admissionId(prescriptionVitalDto.getAdmissionId())
            .patientId(prescription.getPatientId())
            .patientRegId(prescription.getPatientRegId())
            .heightCm(prescriptionVitalDto.getHeightCm())
            .heightType(prescriptionVitalDto.getHeightType())
            .weight(prescriptionVitalDto.getWeight())
            .temperature(prescriptionVitalDto.getTemperature())
            .temperatureTime(prescriptionVitalDto.getTemperatureTime())
            .pulseType(prescriptionVitalDto.getPulseType())
            .pulse(prescriptionVitalDto.getPulse())
            .bloodPressureDia(prescriptionVitalDto.getBloodPressureDia())
            .bloodPressureSys(prescriptionVitalDto.getBloodPressureSys())
            .bloodPressureTime(prescriptionVitalDto.getBloodPressureTime())
            .bloodGlucoseValue(prescriptionVitalDto.getBloodGlucoseValue())
            .bloodGlucoseTime(prescriptionVitalDto.getBloodGlucoseTime())
            .bloodGlucoseMeasurementUnitId(prescriptionVitalDto.getBloodGlucoseMeasurementUnitId())
            .bloodGlucoseMeasurementUnitName(prescriptionVitalDto.getBloodGlucoseMeasurementUnitName())
            .heartRate(prescriptionVitalDto.getHeartRate())
            .heartRateTime(prescriptionVitalDto.getHeartRateTime())
            .build();
    if (Objects.nonNull(prescriptionVitalDto.getEnabled()) && prescriptionVitalDto.getEnabled() == false) {
      prescriptionVital.setEnabled(false);
    }
    return prescriptionVital;
  }

  public static List<PrescriptionVitalDto> mapPrescriptionVitalDtoList(List<PrescriptionVital> prescriptionVitalList) {
    return prescriptionVitalList.stream().map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionVital)).collect(Collectors.toList());
  }

  public static PrescriptionVitalDto mapPrescriptionVitalDto(PrescriptionVital vital) {
    return PrescriptionVitalDto.builder()
            .id(vital.getId())
            .prescriptionId(vital.getPrescriptionId())
//        .prescriptionDto(prescriptionDto)
            .prescriptionNcId(vital.getPrescriptionNcId())
            .admissionId(vital.getAdmissionId())
            .patientId(vital.getPatientId())
            .patientRegId(vital.getPatientRegId())
            .heightCm(vital.getHeightCm())
            .heightType(vital.getHeightType())
            .weight(vital.getWeight())
            .temperature(vital.getTemperature())
            .temperatureTime(vital.getTemperatureTime())
            .pulseType(vital.getPulseType())
            .pulse(vital.getPulse())
            .bloodPressureDia(vital.getBloodPressureDia())
            .bloodPressureSys(vital.getBloodPressureSys())
            .bloodPressureTime(vital.getBloodPressureTime())
            .bloodGlucoseValue(vital.getBloodGlucoseValue())
            .bloodGlucoseTime(vital.getBloodGlucoseTime())
            .bloodGlucoseMeasurementUnitId(vital.getBloodGlucoseMeasurementUnitId())
            .bloodGlucoseMeasurementUnitName(vital.getBloodGlucoseMeasurementUnitName())
            .heartRate(vital.getHeartRate())
            .heartRateTime(vital.getHeartRateTime())
            .bmi(calculateBMI(vital.getHeightCm(), vital.getWeight()))
            .createdDate(vital.getCreatedDate())
            .lastModifiedDate(vital.getLastModifiedDate())
            .build();
  }

  private static Double calculateBMI(Double height, Double weight) {
    if (Objects.nonNull(height) && Objects.nonNull(weight)) {
      double HeightInMeter = height * 0.01;
      double sqHeight = Math.pow(HeightInMeter, 2);
      return weight / sqHeight;
    }
    return Double.NaN;
  }

}
