package co.egen.somch.opd.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_patient_vital")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientVital extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_patient_vital_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "height_value")
  private String heightValue;

  @Column(name = "weight_value")
  private String weightValue;

  @Column(name = "temperature_value")
  private Double temperatureValue;

  @Column(name = "pulse_value")
  private Double pulseValue;

  @Column(name = "blood_pressure_value_sys")
  private Double bloodPressureValueSys;

  @Column(name = "blood_pressure_value_dia")
  private Double bloodPressureValueDia;

  @Column(name = "blood_glucose_value")
  private Double bloodGlucoseValue;

  @Column(name = "blood_glucose_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodGlucoseTime;

  @Column(name = "blood_glucose_measurement_unit")
  private String bloodGlucoseMeasurementUnit;

  @Column(name = "past_medicine_history", length = 500)
  private String pastMedicineHistory;

  @Column(name = "heart_rate")
  private Double heartRate;

  @Column(name = "heart_rate_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime heartRateTime;

  @Column(name = "temperature_value_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime temperatureValueTime;

  @Column(name = "blood_pressure_value_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodPressureValueTime;

  @Column(name = "blood_pressure_value")
  private Double bloodPressureValue;

  @Column(name = "chief_complaint_id")
  private String chiefComplaintId;

  @Column(name = "chief_complaints")
  private String chiefComplaints;

  @Column(name = "pulse_type")
  private String pulseType;

  @Column(name = "pulse_type_name")
  private String pulseTypeName;

}
