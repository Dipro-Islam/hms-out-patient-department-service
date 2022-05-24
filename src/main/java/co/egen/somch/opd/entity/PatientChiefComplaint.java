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
@Table(name = "opd_prescription_chief_complaint")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientChiefComplaint extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_chief_complaint_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "chief_complaint_id")
  private String chiefComplaintId; //lookup

  @Column(name = "chief_complaint")
  private String chiefComplaint; //lookup

  @Column(name = "duration")
  private Integer duration;

  @Column(name = "duration_unit_id")
  private String duration_unit_id; //lookup

  @Column(name = "duration_unit")
  private String duration_unit; //lookup
}
