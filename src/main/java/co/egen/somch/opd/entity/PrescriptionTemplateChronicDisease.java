package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.DiseaseType;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_template_chronic_disease")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateChronicDisease extends Auditable {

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


  @Column(name = "chronic_disease_severity_id")
  private String chronicDiseaseSeverityId; //lookup

  @Column(name = "chronic_disease_severity_name")
  private String chronicDiseaseSeverityName; //lookup

  @Column(name = "duration")
  private Double duration;

  @Column(name = "duration_unit_id")
  private String durationUnitId; //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitName; //lookup

  @Column(name = "disease_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private DiseaseType diseaseType;
}
