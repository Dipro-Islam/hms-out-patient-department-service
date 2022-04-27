package co.egen.somch.opd.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_eye")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionEye extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_eye_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "admission_id")
  private String admission_id;

  @Column(name = "axis_left_daily_value")
  private String axisLeftDailyValue;

  @Column(name = "axis_right_daily_value")
  private String axisRightDailyValue;

  @Column(name = "cylinder_lens_left_daily_value")
  private String cylinderLensLeftDailyValue;

  @Column(name = "cylinder_lens_right_daily_value")
  private String cylinderLensRightDailyValue;

  @Column(name = "spheric_lens_left_daily_value")
  private String sphericLensLeftDailyValue;

  @Column(name = "spheric_lens_right_daily_value")
  private String sphericLensRightDailyValue;

  @Column(name = "visual_acuity_left_daily_value")
  private String visualAcuityLeftDailyValue;

  @Column(name = "visual_acuity_right_daily_value")
  private String visualAcuityRightDailyValue;

  @Column(name = "axis_left_normal_value")
  private String axisLeftNormalValue;

  @Column(name = "axis_right_normal_value")
  private String axisRightNormalValue;

  @Column(name = "cylinder_lens_left_normal_value")
  private String cylinderLensLeftNormalValue;

  @Column(name = "cylinder_lens_right_normal_value")
  private String cylinderLensRightNormalValue;

  @Column(name = "spheric_lens_left_normal_value")
  private String sphericLensLeftNormalValue;

  @Column(name = "spheric_lens_right_normal_value")
  private String sphericLensRightNormalValue;

  @Column(name = "visual_acuity_left_normal_value")
  private String visualAcuityLeftNormalValue;

  @Column(name = "visual_acuity_right_normal_value")
  private String visualAcuityRightNormalValue;

  @Column(name = "add_left")
  private String addLeft;

  @Column(name = "add_right")
  private String addRight;

  @Column(name = "indicator")
  private Integer indicator;

  @Column(name = "remarks", length = 550)
  private String remarks;

  @Column(name = "glass_type")
  private String glassType; //lookup

  @Column(name = "usage_type")
  private String usageType;

}
