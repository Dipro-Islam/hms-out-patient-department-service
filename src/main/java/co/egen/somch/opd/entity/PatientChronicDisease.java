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
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_patient_chronic_disease")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientChronicDisease extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_patient_chronic_disease_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "allergy_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime allergyDate;

  @Column(name = "chronic_disease_id")
  private String chronicDiseaseId; //lookup

  @Column(name = "chronic_disease_name")
  private String chronicDiseaseName; //lookup

  @Column(name = "chronic_disease_severity_id")
  private String chronicDiseaseSeverityId; //lookup

  @Column(name = "chronic_disease_severity_text")
  private String chronicDiseaseSeverityText; //lookup

  @Column(name = "severity_text")
  private String severityText;

  @Column(name = "remarks")
  private String remarks;
}
