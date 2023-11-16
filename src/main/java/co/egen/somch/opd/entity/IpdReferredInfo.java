package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.InvestigationStatusEnum;
import co.egen.somch.common.enums.opd_service.IpdReferredInfoStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "ipd_referred_info")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class IpdReferredInfo extends Auditable {
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "prescription_id", nullable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id", nullable = false)
  private String prescriptionNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "dob")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @Column(name = "gender_id")
  private String genderId;

  @Column(name = "gender_name")
  private String genderName;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "ward_id")
  private String wardId;

  @Column(name = "ward_name")
  private String wardName;

  @Column(name = "ipd_unit_id")
  private String ipdUnitId;

  @Column(name = "ipd_unit_name")
  private String ipdUnitName;

  @Column(name = "bed_id")
  private String bedId;

  @Column(name = "bed_name")
  private String bedName;

  @Column(name = "prescription_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime prescriptionDate;   // referredDate

  @Column(name = "prescribed_by_id")
  private String prescribedById;     // referredFromDoctorId

  @Column(name = "prescribed_by_name")
  private String prescribedByName;    // referredFromDoctorName

  @Column(name = "referred_to_doctor_id")
  private String referredToDoctorId;

  @Column(name = "referred_to_doctor_name")
  private String referredToDoctorName;

  @Column(name = "admitted_under_doctor_id")
  private String admittedUnderDoctorId;

  @Column(name = "admitted_under_doctor_name")
  private String admittedUnderDoctorName;

  @Column(name = "referred_department_id")
  private String referredDepartmentId;

  @Column(name = "referred_department_name")
  private String referredDepartmentName;

  @Column(name = "referred_hospital_id")
  private String referredHospitalId;//lookup

  @Column(name = "referred_hospital_name")
  private String referredHospitalName;

  @Column(name = "ipd_referred_info_status_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private IpdReferredInfoStatus ipdReferredInfoStatusKey;

  @Column(name = "ipd_referred_info_status_value")
  private String ipdReferredInfoStatusValue;


  public IpdReferredInfo(String id) {
    this.id = id;
  }

}
