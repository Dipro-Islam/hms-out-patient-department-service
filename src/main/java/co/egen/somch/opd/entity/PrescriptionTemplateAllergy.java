package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.AllergyType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "opd_prescription_template_allergy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTemplateAllergy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_template_id")
  private PrescriptionTemplate prescriptionTemplate;

  @Column(name = "prescription_template_id", insertable = false, updatable = false)
  private String prescriptionTemplateId;

  private String userInput;

  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;

  @Column(name = "allergy_severity_id")
  private String allergySeverityId;//lookup

  @Column(name = "allergy_severity_name")
  private String allergySeverityName; //lookup

  @Column(name = "date_of_allergy")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate allergyDate;


  @Column(name = "allergy_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private AllergyType allergyType;

}
