package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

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

    @Column(name = "prescription_id")
    private String prescriptionId;

    @Column(name = "admission_id")
    private String admissionId;

    @Column(name = "height_value")
    @Size(max = 200)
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

    @Column(name = "chief_complaints")
    private String chiefComplaints;

    @Column(name = "blood_glucose_value")
    private Double bloodGlucoseValue;

    @Column(name = "blood_glucose_time")
    private LocalDateTime bloodGlucoseTime;

    @Column(name = "blood_glucose_monitor_unit_name")
    @Size(max = 200)
    private String bloodGlucoseMonitorUnitName;

    @Column(name = "past_medicine_history")
    @Size(max = 200)
    private String pastMedicineHistory;

    @Column(name = "heart_rate")
    private Double heartRate;

    @Column(name = "heart_rate_time")
    private LocalDateTime heartRateTime;

    @Column(name = "temperature_value_time")
    private LocalDateTime temperatureValueTime;
    
    @Column(name = "blood_pressure_value_time")
    private LocalDateTime bloodPressureValueTime;
    
    @Column(name = "blood_pressure_value")
    private Double bloodPressureValue;

    @Column(name = "pulse_type")
    private Integer pulseType;


}
