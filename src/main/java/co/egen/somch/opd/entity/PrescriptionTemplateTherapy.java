package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_therapy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateTherapy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id")
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "user_input")
  private String userInput;
  @Column(name = "opd_lookup_detail_id")
  private String opdLookupDetailId;
  @Column(name = "opd_lookup_detail_name")
  private String opdLookupDetailName;
  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId;


  @Column(name = "duration_for_therapy")
  private Double durationForTherapy;

  @Column(name = "duration_unit_id_for_therapy")
  private String durationUnitIdForTherapy;  //lookup

  @Column(name = "duration_unit_name_for_therapy")
  private String durationUnitNameForTherapy;  //lookup


  @Column(name = "duration_for_session")
  private Double durationForSession;

  @Column(name = "duration_unit_id_for_session")
  private String durationUnitIdForSession; //lookup

  @Column(name = "duration_unit_name_for_session")
  private String durationUnitNameForSession; //lookup

  @Column(name = "number_of_session")
  private Integer numberOfSession;


}
