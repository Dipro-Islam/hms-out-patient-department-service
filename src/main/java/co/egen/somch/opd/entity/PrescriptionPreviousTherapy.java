package co.egen.somch.opd.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_previous_therapy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionPreviousTherapy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id")
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "on_behalf_of_doctor_id")
  private String onBehalfOfDoctorId;

  @Column(name = "on_behalf_of_doctor_name")
  private String onBehalfOfDoctorName;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "user_input")
  private String userInput;
  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;        // therapyId
  @Column(name = "opd_lookup_detail_name")
  private String opdLookupDetailName;     // therapyName

  @Column(name = "therapy_finding",length = 5000)
  private String therapyFinding;

  public PrescriptionPreviousTherapy(String id) {
    this.id = id;
  }

}
