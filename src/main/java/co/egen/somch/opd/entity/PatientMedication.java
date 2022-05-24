package co.egen.somch.opd.entity;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_medication")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PatientMedication extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_medication_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "type_id")
  private String typeId; //lookup

  @Column(name = "type_name")
  private String typeName; //lookup

  @Column(name = "generic_id")
  private String generic_id; //setup

  @Column(name = "generic_name")
  private String generic_name; //setup

  @Column(name = "brand_id")
  private String brand_id; //setup

  @Column(name = "brand_name")
  private String brand_name; //setup

  @Column(name = "route_id")
  private String routeId; //lookup

  @Column(name = "route_name")
  private String routeName; //lookup

  @Column(name = "dose_id")
  private String doseId; //lookup

  @Column(name = "dose_name")
  private String doseName; //lookup

  @Column(name = "duration_id")
  private String durationId; //lookup

  @Column(name = "duration_name")
  private String durationName; //lookup

  @Column(name = "quantity_id")
  private String quantityId; //lookup

  @Column(name = "quantityName")
  private String quantityName; //lookup

  @Column(name = "instruction_id")
  private String instructionId; //lookup

  @Column(name = "instruction_name")
  private String instructionName; //lookup

  @Column(name = "continue_ind")
  private Boolean continue_ind;
}
