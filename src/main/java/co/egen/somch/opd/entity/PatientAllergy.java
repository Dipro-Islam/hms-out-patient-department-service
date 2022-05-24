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
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_patient_allergy")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientAllergy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "date_of_allergy")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyDate;

  @Column(name = "doctor_id")
  private String doctorId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_patient_allergy_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "allergy_id", foreignKey = @ForeignKey(name = "fk_opd_patient_allergy_allergy_id"))
  private AllergySetup allergySetup;

  @Column(name = "allergy_id", insertable = false, updatable = false)
  private String allergySetupId;

  @Column(name = "allergy_name")
  private String allergyName;

  @Column(name = "allergy_severity_id")
  private String allergySeverityId;//lookup

  @Column(name = "allergy_severity_text")
  private String allergySeverityText; //lookup

  @Column(name = "severity_text")
  private String severityText;

  @Column(name = "remarks")
  private String remarks;

}
