package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.PrescriptionDto;
import co.egen.somch.opd.dto.PrescriptionVitalDto;
import co.egen.somch.opd.entity.Prescription;
import co.egen.somch.opd.entity.PrescriptionVital;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PrescriptionVitalTransform {
  public static List<PrescriptionVital> mapPrescriptionVitalList(Prescription prescription, PrescriptionDto prescriptionDto) {
    return prescriptionDto.getPrescriptionVitalDtoList().stream()
        .map(prescriptionVitalDto -> mapPrescriptionVital(prescription, prescriptionVitalDto))
        .collect(Collectors.toList());
  }

  private static PrescriptionVital mapPrescriptionVital(Prescription prescription, PrescriptionVitalDto prescriptionVitalDto) {
    return PrescriptionVital.builder()
        .prescription(prescription)
        .prescriptionNcId(prescription.getPrescriptionNcId())
        .admissionId(prescriptionVitalDto.getAdmissionId())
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
  }

  public static List<PrescriptionVitalDto> mapPrescriptionVitalDtoList(List<PrescriptionVital> prescriptionVitalList, PrescriptionDto prescriptionDto) {
    return prescriptionVitalList.stream().map(prescriptionVital -> mapPrescriptionVitalDto(prescriptionDto, prescriptionVital)).collect(Collectors.toList());
  }

  public static PrescriptionVitalDto mapPrescriptionVitalDto(PrescriptionDto prescriptionDto, PrescriptionVital vital) {
    return PrescriptionVitalDto.builder()
        .id(vital.getId())
        .prescriptionId(prescriptionDto.getId())
        .prescriptionDto(prescriptionDto)
        .prescriptionNcId(prescriptionDto.getPrescriptionNcId())
        .admissionId(vital.getAdmissionId())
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
