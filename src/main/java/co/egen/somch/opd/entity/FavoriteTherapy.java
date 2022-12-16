package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.MedicationType;
import co.egen.somch.common.enums.pharmacy_service.PackTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_favorite_therapy")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteTherapy extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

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


  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "departmentId")
  private String departmentId;

  @Column(name = "departmentName")
  private String departmentName;

}
