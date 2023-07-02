package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.AllergyType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "opd_prescription_allergy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionAllergy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "user_input")
  private String userInput;

  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;

  @Column(name = "opd_lookup_detail_name")
  private String opdLookupDetailName;

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId;

  @Column(name = "allergy_severity_id")
  private String allergySeverityId;//lookup

  @Column(name = "allergy_severity_name")
  private String allergySeverityName; //lookup

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_allergy_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "allergy_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyDate;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "allergy_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private AllergyType allergyType;

  @Column(name = "remarks")
  private String remarks;

}
