package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.AllergyType;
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

@Entity
@Table(name = "opd_prescription_allergy")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionAllergy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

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

  @Column(name = "date_of_allergy")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyDate;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "allergy_id")
  private String allergyId;

  @Column(name = "allergy_name")
  private String allergyName;

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

  @Column(name = "allergy_severity_id")
  private String allergySeverityId;//lookup

  @Column(name = "allergy_severity_name")
  private String allergySeverityName; //lookup

  @Column(name = "allergy_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private AllergyType allergyType;

  @Column(name = "remarks")
  private String remarks;

}
