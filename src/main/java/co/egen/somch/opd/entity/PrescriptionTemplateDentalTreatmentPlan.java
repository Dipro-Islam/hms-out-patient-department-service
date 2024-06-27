package co.egen.somch.opd.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_prescription_template_dental_treatment_plan")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateDentalTreatmentPlan extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id")
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  @Column(name = "teeth_id")
  private String teethId;     //opdLookupId
  @Column(name = "teeth_name")
  private String teethName;   //opdLookupName
  @Column(name = "teeth_nc_id")
  private String teethNcId;    //opdLookupNcId

  @Column(name = "step", length = 5000)
  private String step;

  @Column(name = "description", length = 1000)
  private String description;

  @Column(name = "planned_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate plannedDate;

  @Column(name = "treat")
  private Boolean treat;

  @Column(name = "treatment_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime treatmentDate;

}
