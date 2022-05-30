package co.egen.somch.opd.entity;


/*import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_surgical_item")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor*/
/*public class PrescriptionSurgicalItem extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_surgical_item_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "surgical_item_id")
  private String surgicalItemId; //lookup

  @Column(name = "name")
  private String name; //lookup

  @Column(name = "instruction")
  private String instruction;

  @Column(name = "quantity")
  private String quantity;
}*/
