package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.PrescriptionStatus;
import co.egen.somch.common.enums.opd_service.PrescriptionType;
import co.egen.somch.common.enums.registration_service.PatientTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Type;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_prescription_therapy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionTherapy extends Auditable {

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

  private String userInput;
  private String opdLookupDetailId;
  private String opdLookupDetailName;
  private String opdLookupDetailNcId;


  @Column(name = "duration")
  private Double durationForTherapy;

  @Column(name = "duration_unit_id")
  private String durationUnitIdForTherapy;  //lookup

  @Column(name = "duration_unit_name")
  private String durationUnitNameForTherapy;  //lookup


  @Column(name = "duration_for_session")
  private Double durationForSession;

  @Column(name = "duration_unit_id_for_session")
  private String durationUnitIdForSession; //lookup

  @Column(name = "duration_unit_name_for_session")
  private String durationUnitNameForSession; //lookup

  private Integer numberOfSession;


  public PrescriptionTherapy(String id) {
    this.id = id;
  }

}
