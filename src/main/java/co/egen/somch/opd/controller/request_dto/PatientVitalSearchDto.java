package co.egen.somch.opd.controller.request_dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientVitalSearchDto implements Searchable {
  private String prescriptionId;
  private String admissionId;
  private String heightValue;
  private String weightValue;
  private Double temperatureValue;
  private Double pulseValue;
  private Double bloodPressureValueSys;
  private Double bloodPressureValueDia;
  private Double bloodGlucoseValue;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodGlucoseTimeFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodGlucoseTimeTo;
  private String bloodGlucoseMeasurementUnit;
  private String pastMedicineHistory;
  private Double heartRate;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime heartRateTimeFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime heartRateTimeTo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime temperatureValueTimeFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime temperatureValueTimeTo;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodPressureValueTimeFrom;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime bloodPressureValueTimeTo;
  private Double bloodPressureValue;
  private String chiefComplaintId;
  private String chiefComplaints;
  private String pulseType;
  private String pulseTypeName;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
