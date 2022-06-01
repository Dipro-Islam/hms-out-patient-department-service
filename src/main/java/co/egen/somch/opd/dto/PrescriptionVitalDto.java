package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.HeightType;
import co.egen.somch.opd.enums.PulseType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionVitalDto {
  private String id;
  private PrescriptionDto prescriptionDto;
  private String prescriptionId;
  private String prescriptionNcId;
  private String admissionId;
  private Double heightCm;
  @Enumerated(EnumType.STRING)
  private HeightType heightType;
  private Double weight;
  private Double temperature;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime temperatureTime;
  @Enumerated(EnumType.STRING)
  private PulseType pulseType;
  private Integer pulse;
  private Double bloodPressureDia;
  private Double bloodPressureSys;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodPressureTime;
  private Double bloodGlucoseValue;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodGlucoseTime;

  private String bloodGlucoseMeasurementUnitId;
  private String bloodGlucoseMeasurementUnitName;

  private Integer heartRate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime heartRateTime;
  private Double bmi;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime createdDate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastModifiedDate;
}
