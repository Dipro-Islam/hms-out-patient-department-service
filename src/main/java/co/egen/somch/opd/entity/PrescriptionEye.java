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

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;


  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "axis_left_daily_value", length = 500)
  private String axisLeftDailyValue;

  @Column(name = "axis_right_daily_value", length = 500)
  private String axisRightDailyValue;

  @Column(name = "cylinder_lens_left_daily_value", length = 500)
  private String cylinderLensLeftDailyValue;

  @Column(name = "cylinder_lens_right_daily_value", length = 500)
  private String cylinderLensRightDailyValue;

  @Column(name = "spheric_lens_left_daily_value", length = 500)
  private String sphericLensLeftDailyValue;

  @Column(name = "spheric_lens_right_daily_value", length = 500)
  private String sphericLensRightDailyValue;

  @Column(name = "visual_acuity_left_daily_value", length = 500)
  private String visualAcuityLeftDailyValue;

  @Column(name = "visual_acuity_right_daily_value", length = 500)
  private String visualAcuityRightDailyValue;

  @Column(name = "axis_left_normal_value", length = 500)
  private String axisLeftNormalValue;

  @Column(name = "axis_right_normal_value", length = 500)
  private String axisRightNormalValue;

  @Column(name = "cylinder_lens_left_normal_value", length = 500)
  private String cylinderLensLeftNormalValue;

  @Column(name = "cylinder_lens_right_normal_value", length = 500)
  private String cylinderLensRightNormalValue;

  @Column(name = "spheric_lens_left_normal_value", length = 500)
  private String sphericLensLeftNormalValue;

  @Column(name = "spheric_lens_right_normal_value", length = 500)
  private String sphericLensRightNormalValue;

  @Column(name = "visual_acuity_left_normal_value", length = 500)
  private String visualAcuityLeftNormalValue;

  @Column(name = "visual_acuity_right_normal_value", length = 500)
  private String visualAcuityRightNormalValue;

  @Column(name = "add_left", length = 500)
  private String addLeft;

  @Column(name = "add_right", length = 500)
  private String addRight;

  @Column(name = "indicator")
  private Integer indicator;

  @Column(name = "remarks_txt", length = 500)
  private String remarksTxt;

  @Column(name = "glass_type", length = 500)
  private String glassType;

  @Column(name = "usage_type", length = 500)
  private String usageType;

}
