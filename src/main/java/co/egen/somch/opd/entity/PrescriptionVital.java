package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.HeightType;
import co.egen.somch.common.enums.opd_service.PulseType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_prescription_vital")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionVital extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_vital_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "height_cm")
  private Double heightCm;

  @Column(name = "height_type")
  @Enumerated(EnumType.STRING)
  private HeightType heightType;

  @Column(name = "weight")
  private Double weight;//kg

  @Column(name = "temperature")
  private Double temperature;// it's in :F

  @Column(name = "temperature_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime temperatureTime;

  @Column(name = "pulse_type")
  @Enumerated(EnumType.STRING)
  private PulseType pulseType;

  @Column(name = "pulse")
  private Integer pulse;

  @Column(name = "blood_pressure_sys")
  private Double bloodPressureSys;//high

  @Column(name = "blood_pressure_dia")
  private Double bloodPressureDia;//low

  @Column(name = "blood_pressure_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodPressureTime;

  @Column(name = "blood_glucose_value")
  private Double bloodGlucoseValue;

  @Column(name = "blood_glucose_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodGlucoseTime;

  @Column(name = "blood_glucose_measurement_unit_id")
  private String bloodGlucoseMeasurementUnitId;//lookup

  @Column(name = "blood_glucose_measurement_unit_name")
  private String bloodGlucoseMeasurementUnitName;//lookup

  @Column(name = "heart_rate")
  private Integer heartRate;

  @Column(name = "heart_rate_time")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime heartRateTime;

}
