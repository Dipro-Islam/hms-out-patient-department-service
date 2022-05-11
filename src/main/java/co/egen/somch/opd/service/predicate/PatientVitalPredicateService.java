package co.egen.somch.opd.service.predicate;

import co.egen.somch.opd.controller.request_dto.PatientVitalSearchDto;
import co.egen.somch.opd.entity.QPatientVital;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

public class PatientVitalPredicateService {
  private static final QPatientVital patientVital = QPatientVital.patientVital;

  public static Predicate getPatientVitalPredicate(PatientVitalSearchDto searchDto) {
    BooleanBuilder builder = new BooleanBuilder();

    if (!StringUtils.isEmpty(searchDto.getPrescriptionId())) {
      builder.and(patientVital.prescriptionId.eq(searchDto.getPrescriptionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getAdmissionId())) {
      builder.and(patientVital.admissionId.eq(searchDto.getAdmissionId()));
    }
    if (!StringUtils.isEmpty(searchDto.getHeightValue())) {
      builder.and(patientVital.heightValue.eq(searchDto.getHeightValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getWeightValue())) {
      builder.and(patientVital.weightValue.eq(searchDto.getWeightValue()));
    }
    if (Objects.nonNull(searchDto.getTemperatureValue())) {
      builder.and(patientVital.temperatureValue.eq(searchDto.getTemperatureValue()));
    }
    if (Objects.nonNull(searchDto.getPulseValue())) {
      builder.and(patientVital.pulseValue.eq(searchDto.getPulseValue()));
    }
    if (Objects.nonNull(searchDto.getBloodPressureValueSys())) {
      builder.and(patientVital.bloodPressureValueSys.eq(searchDto.getBloodPressureValueSys()));
    }
    if (Objects.nonNull(searchDto.getBloodPressureValueDia())) {
      builder.and(patientVital.bloodPressureValueDia.eq(searchDto.getBloodPressureValueDia()));
    }
    if (Objects.nonNull(searchDto.getBloodGlucoseValue())) {
      builder.and(patientVital.bloodGlucoseValue.eq(searchDto.getBloodGlucoseValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getBloodGlucoseMeasurementUnit())) {
      builder.and(patientVital.bloodGlucoseMeasurementUnit.eq(searchDto.getBloodGlucoseMeasurementUnit()));
    }
    if (!StringUtils.isEmpty(searchDto.getPastMedicineHistory())) {
      builder.and(patientVital.pastMedicineHistory.eq(searchDto.getPastMedicineHistory()));
    }
    if (Objects.nonNull(searchDto.getHeartRate())) {
      builder.and(patientVital.heartRate.eq(searchDto.getHeartRate()));
    }
    if (Objects.nonNull(searchDto.getBloodPressureValue())) {
      builder.and(patientVital.bloodPressureValue.eq(searchDto.getBloodPressureValue()));
    }
    if (!StringUtils.isEmpty(searchDto.getChiefComplaintId())) {
      builder.and(patientVital.chiefComplaintId.eq(searchDto.getChiefComplaintId()));
    }
    if (!StringUtils.isEmpty(searchDto.getChiefComplaints())) {
      builder.and(patientVital.chiefComplaints.containsIgnoreCase(searchDto.getChiefComplaints()));
    }
    if (!StringUtils.isEmpty(searchDto.getPulseType())) {
      builder.and(patientVital.pulseType.containsIgnoreCase(searchDto.getPulseType()));
    }
    if (!StringUtils.isEmpty(searchDto.getPulseTypeName())) {
      builder.and(patientVital.pulseTypeName.containsIgnoreCase(searchDto.getPulseTypeName()));
    }
    if (Objects.nonNull(searchDto.getBloodGlucoseTimeFrom()) && Objects.nonNull(searchDto.getBloodGlucoseTimeTo())) {
      builder.and(patientVital.bloodGlucoseTime.between(searchDto.getBloodGlucoseTimeFrom(), searchDto.getBloodGlucoseTimeTo()));
    }
    if (Objects.nonNull(searchDto.getHeartRateTimeFrom()) && Objects.nonNull(searchDto.getHeartRateTimeTo())) {
      builder.and(patientVital.heartRateTime.between(searchDto.getHeartRateTimeFrom(), searchDto.getHeartRateTimeTo()));
    }
    if (Objects.nonNull(searchDto.getTemperatureValueTimeFrom()) && Objects.nonNull(searchDto.getTemperatureValueTimeTo())) {
      builder.and(patientVital.temperatureValueTime.between(searchDto.getTemperatureValueTimeFrom(), searchDto.getTemperatureValueTimeTo()));
    }
    if (Objects.nonNull(searchDto.getBloodPressureValueTimeFrom()) && Objects.nonNull(searchDto.getBloodPressureValueTimeTo())) {
      builder.and(patientVital.bloodPressureValueTime.between(searchDto.getBloodPressureValueTimeFrom(), searchDto.getBloodPressureValueTimeTo()));
    }

    builder.and(patientVital.enabled.eq(true));
    return builder;
  }
}
