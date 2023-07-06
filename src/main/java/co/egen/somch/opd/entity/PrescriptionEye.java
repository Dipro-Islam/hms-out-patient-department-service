package co.egen.somch.opd.entity;

import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.LazyToOne;
import org.hibernate.annotations.LazyToOneOption;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_eye")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionEye extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_eye_prescription_id"))
  @LazyToOne(LazyToOneOption.PROXY)
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;


  //Spectacles
  @Column(name = "right_sph_dv", length = 100)
  private String rightSphDv;
  @Column(name = "right_sph_nv", length = 100)
  private String rightSphNv;

  @Column(name = "right_cyl_dv", length = 100)
  private String rightCylDv;
  @Column(name = "right_cyl_nv", length = 100)
  private String rightCylNv;

  @Column(name = "right_axis_dv", length = 100)
  private String rightAxisDv;
  @Column(name = "right_axis_nv", length = 100)
  private String rightAxisNv;

  @Column(name = "right_va_dv", length = 100)
  private String rightVaDv;
  @Column(name = "right_va_nv", length = 100)
  private String rightVaNv;


  @Column(name = "left_sph_dv", length = 100)
  private String leftSphDv;
  @Column(name = "left_sph_nv", length = 100)
  private String leftSphNv;

  @Column(name = "left_cyl_dv", length = 100)
  private String leftCylDv;
  @Column(name = "left_cyl_nv", length = 100)
  private String leftCylNv;

  @Column(name = "left_axis_dv", length = 100)
  private String leftAxisDv;
  @Column(name = "left_axis_nv", length = 100)
  private String leftAxisNv;

  @Column(name = "left_va_dv", length = 100)
  private String leftVaDv;
  @Column(name = "left_va_nv", length = 100)
  private String leftVaNv;

  @Column(name = "right_add")
  private String rightAdd;

  @Column(name = "ipd_distance")
  private String ipdDistance;

  @Column(name = "ipd_near")
  private String ipdNear;

  @Column(name = "left_add")
  private String leftAdd;

  @Column(name = "spectacle_remarks", length = 800)
  private String spectacleRemarks;

  @Column(name = "glass_type_id")
  private String glassTypeId;

  @Column(name = "glass_type_name")
  private String glassTypeName;

  @Column(name = "usage_type_id")
  private String usageTypeId;

  @Column(name = "usage_type_name")
  private String usageTypeName;


  //ocular examination
  @Column(name = "right_ocular_va_ua_id")
  private String rightOcularVaUaId;
  @Column(name = "right_ocular_va_ua_name")
  private String rightOcularVaUaName;

  @Column(name = "right_ocular_retina_id")
  private String rightOcularRetinaId;
  @Column(name = "right_ocular_retina_name")
  private String rightOcularRetinaName;

  @Column(name = "right_ocular_va_ph_id")
  private String rightOcularVaPhId;
  @Column(name = "right_ocular_va_ph_name")
  private String rightOcularVaPhName;

  @Column(name = "right_ocular_vitreous_id")
  private String rightOcularVitreousId;
  @Column(name = "right_ocular_vitreous_name")
  private String rightOcularVitreousName;

  @Column(name = "right_ocular_va_glass_id")
  private String rightOcularVaGlassId;
  @Column(name = "right_ocular_va_glass_name")
  private String rightOcularVaGlassName;

  @Column(name = "right_ocular_motility_id")
  private String rightOcularMotilityId;
  @Column(name = "right_ocular_motility_name")
  private String rightOcularMotilityName;

  @Column(name = "right_ocular_eyelid_id")
  private String rightOcularEyelidId;
  @Column(name = "right_ocular_eyelid_name")
  private String rightOcularEyelidName;

  @Column(name = "right_ocular_iop_id")
  private String rightOcularIopId;
  @Column(name = "right_ocular_iop_name")
  private String rightOcularIopName;

  @Column(name = "right_ocular_eyelash_id")
  private String rightOcularEyelashId;
  @Column(name = "right_ocular_eyelash_name")
  private String rightOcularEyelashName;

  @Column(name = "right_ocular_sclera_id")
  private String rightOcularScleraId;
  @Column(name = "right_ocular_sclera_name")
  private String rightOcularScleraName;

  @Column(name = "right_ocular_cornea_id")
  private String rightOcularCorneaId;
  @Column(name = "right_ocular_cornea_name")
  private String rightOcularCorneaName;

  @Column(name = "right_ocular_choroid_id")
  private String rightOcularChoroidId;
  @Column(name = "right_ocular_choroid_name")
  private String rightOcularChoroidName;

  @Column(name = "right_ocular_conjuctiva_fornices_id")
  private String rightOcularConjuctivaFornicesId;
  @Column(name = "right_ocular_conjuctiva_fornices_name")
  private String rightOcularConjuctivaFornicesName;

  @Column(name = "right_ocular_optic_nerve_id")
  private String rightOcularOpticNerveId;
  @Column(name = "right_ocular_optic_nerve_name")
  private String rightOcularOpticNerveName;

  @Column(name = "right_ocular_ac_id")
  private String rightOcularAcId;
  @Column(name = "right_ocular_ac_name")
  private String rightOcularAcName;

  @Column(name = "right_ocular_cd_id")
  private String rightOcularCdId;
  @Column(name = "right_ocular_cd_name")
  private String rightOcularCdName;

  @Column(name = "right_ocular_pupil_id")
  private String rightOcularPupilId;
  @Column(name = "right_ocular_pupil_name")
  private String rightOcularPupilName;

  @Column(name = "right_ocular_anterior_segment_id")
  private String rightOcularAnteriorSegmentId;
  @Column(name = "right_ocular_anterior_segment_name")
  private String rightOcularAnteriorSegmentName;

  @Column(name = "right_ocular_iris_id")
  private String rightOcularIrisId;
  @Column(name = "right_ocular_iris_name")
  private String rightOcularIrisName;

  @Column(name = "right_ocular_posterior_segment_id")
  private String rightOcularPosteriorSegmentId;
  @Column(name = "right_ocular_posterior_segment_name")
  private String rightOcularPosteriorSegmentName;

  @Column(name = "right_ocular_lens_id")
  private String rightOcularLensId;
  @Column(name = "right_ocular_lens_name")
  private String rightOcularLensName;

  @Column(name = "right_ocular_n5_id")
  private String rightOcularN5Id;
  @Column(name = "right_ocular_n5_name")
  private String rightOcularN5Name;


  @Column(name = "left_ocular_va_ua_id")
  private String leftOcularVaUaId;
  @Column(name = "left_ocular_va_ua_name")
  private String leftOcularVaUaName;

  @Column(name = "left_ocular_retina_id")
  private String leftOcularRetinaId;
  @Column(name = "left_ocular_retina_name")
  private String leftOcularRetinaName;

  @Column(name = "left_ocular_va_ph_id")
  private String leftOcularVaPhId;
  @Column(name = "left_ocular_va_ph_name")
  private String leftOcularVaPhName;

  @Column(name = "left_ocular_vitreous_id")
  private String leftOcularVitreousId;
  @Column(name = "left_ocular_vitreous_name")
  private String leftOcularVitreousName;

  @Column(name = "left_ocular_va_glass_id")
  private String leftOcularVaGlassId;
  @Column(name = "left_ocular_va_glass_name")
  private String leftOcularVaGlassName;

  @Column(name = "left_ocular_motility_id")
  private String leftOcularMotilityId;
  @Column(name = "left_ocular_motility_name")
  private String leftOcularMotilityName;

  @Column(name = "left_ocular_eyelid_id")
  private String leftOcularEyelidId;
  @Column(name = "left_ocular_eyelid_name")
  private String leftOcularEyelidName;

  @Column(name = "left_ocular_iop_id")
  private String leftOcularIopId;
  @Column(name = "left_ocular_iop_name")
  private String leftOcularIopName;

  @Column(name = "left_ocular_eyelash_id")
  private String leftOcularEyelashId;
  @Column(name = "left_ocular_eyelash_name")
  private String leftOcularEyelashName;

  @Column(name = "left_ocular_sclera_id")
  private String leftOcularScleraId;
  @Column(name = "left_ocular_sclera_name")
  private String leftOcularScleraName;

  @Column(name = "left_ocular_cornea_id")
  private String leftOcularCorneaId;
  @Column(name = "left_ocular_cornea_name")
  private String leftOcularCorneaName;

  @Column(name = "left_ocular_choroid_id")
  private String leftOcularChoroidId;
  @Column(name = "left_ocular_choroid_name")
  private String leftOcularChoroidName;

  @Column(name = "left_ocular_conjuctiva_fornices_id")
  private String leftOcularConjuctivaFornicesId;
  @Column(name = "left_ocular_conjuctiva_fornices_name")
  private String leftOcularConjuctivaFornicesName;

  @Column(name = "left_ocular_optic_nerve_id")
  private String leftOcularOpticNerveId;
  @Column(name = "left_ocular_optic_nerve_name")
  private String leftOcularOpticNerveName;

  @Column(name = "left_ocular_ac_id")
  private String leftOcularAcId;
  @Column(name = "left_ocular_ac_name")
  private String leftOcularAcName;

  @Column(name = "left_ocular_cd_id")
  private String leftOcularCdId;
  @Column(name = "left_ocular_cd_name")
  private String leftOcularCdName;

  @Column(name = "left_ocular_pupil_id")
  private String leftOcularPupilId;
  @Column(name = "left_ocular_pupil_name")
  private String leftOcularPupilName;

  @Column(name = "left_ocular_anterior_segment_id")
  private String leftOcularAnteriorSegmentId;
  @Column(name = "left_ocular_anterior_segment_name")
  private String leftOcularAnteriorSegmentName;

  @Column(name = "left_ocular_iris_id")
  private String leftOcularIrisId;
  @Column(name = "left_ocular_iris_name")
  private String leftOcularIrisName;

  @Column(name = "left_ocular_posterior_segment_id")
  private String leftOcularPosteriorSegmentId;
  @Column(name = "left_ocular_posterior_segment_name")
  private String leftOcularPosteriorSegmentName;

  @Column(name = "left_ocular_lens_id")
  private String leftOcularLensId;
  @Column(name = "left_ocular_lens_name")
  private String leftOcularLensName;

  @Column(name = "left_ocular_n5_id")
  private String leftOcularN5Id;
  @Column(name = "left_ocular_n5_name")
  private String leftOcularN5Name;

  @Column(name = "ocular_spectacle_use_history", length = 1000)
  private String ocularSpectacleUseHistory;

  @Column(name = "ocular_eye_exam", length = 1000)
  private String ocularEyeExam;

  @Column(name = "ocular_remarks", length = 1000)
  private String ocularRemarks;

  //Ophthalmology Examination
  @Column(name = "right_ophthal_visual_acuity_id")
  private String rightOphthalVisualAcuityId;
  @Column(name = "right_ophthal_visual_acuity_name")
  private String rightOphthalVisualAcuityName;
  @Column(name = "right_ophthal_visual_acuity_value_id")
  private String rightOphthalVisualAcuityValueId;
  @Column(name = "right_ophthal_visual_acuity_value_name")
  private String rightOphthalVisualAcuityValueName;

  @Column(name = "right_ophthal_light_perception_id")
  private String rightOphthalLightPerceptionId;
  @Column(name = "right_ophthal_light_perception_name")
  private String rightOphthalLightPerceptionName;

  @Column(name = "right_ophthal_colour_perception_id")
  private String rightOphthalColourPerceptionId;
  @Column(name = "right_ophthal_colour_perception_name")
  private String rightOphthalColourPerceptionName;

  @Column(name = "right_ophthal_visual_field_id")
  private String rightOphthalVisualFieldId;
  @Column(name = "right_ophthal_visual_field_name")
  private String rightOphthalVisualFieldName;
  @Column(name = "right_ophthal_visual_field_value_id")
  private String rightOphthalVisualFieldValueId;
  @Column(name = "right_ophthal_visual_field_value_name")
  private String rightOphthalVisualFieldValueName;

  @Column(name = "right_ophthal_ocular_motility_id")
  private String rightOphthalOcularMotilityId;
  @Column(name = "right_ophthal_ocular_motility_name")
  private String rightOphthalOcularMotilityName;
  @Column(name = "right_ophthal_ocular_motility_value_id")
  private String rightOphthalOcularMotilityValueId;
  @Column(name = "right_ophthal_ocular_motility_value_name")
  private String rightOphthalOcularMotilityValueName;

  @Column(name = "right_ophthal_eyelid_id")
  private String rightOphthalEyelidId;
  @Column(name = "right_ophthal_eyelid_name")
  private String rightOphthalEyelidName;
  @Column(name = "right_ophthal_eyelid_value_id")
  private String rightOphthalEyelidValueId;
  @Column(name = "right_ophthal_eyelid_value_name")
  private String rightOphthalEyelidValueName;
  @Column(name = "right_ophthal_eyelid_other")
  private String rightOphthalEyelidOther;

  @Column(name = "right_ophthal_conjunctiva_id")
  private String rightOphthalConjunctivaId;
  @Column(name = "right_ophthal_conjunctiva_name")
  private String rightOphthalConjunctivaName;
  @Column(name = "right_ophthal_conjunctiva_other")
  private String rightOphthalConjunctivaOther;

  @Column(name = "right_ophthal_corneal_id")
  private String rightOphthalCornealId;
  @Column(name = "right_ophthal_corneal_name")
  private String rightOphthalCornealName;
  @Column(name = "right_ophthal_corneal_other")
  private String rightOphthalCornealOther;

  @Column(name = "right_ophthal_anterior_chamber_id")
  private String rightOphthalAnteriorChamberId;
  @Column(name = "right_ophthal_anterior_chamber_name")
  private String rightOphthalAnteriorChamberName;
  @Column(name = "right_ophthal_anterior_chamber_other")
  private String rightOphthalAnteriorChamberOther;

  @Column(name = "right_ophthal_angle_anterior_chamber_id")
  private String rightOphthalAngleAnteriorChamberId;
  @Column(name = "right_ophthal_angle_anterior_chamber_name")
  private String rightOphthalAngleAnteriorChamberName;
  @Column(name = "right_ophthal_angle_anterior_chamber_other")
  private String rightOphthalAngleAnteriorChamberOther;

  @Column(name = "right_ophthal_iris_id")
  private String rightOphthalIrisId;
  @Column(name = "right_ophthal_iris_name")
  private String rightOphthalIrisName;
  @Column(name = "right_ophthal_iris_other")
  private String rightOphthalIrisOther;

  @Column(name = "right_ophthal_pupil_id")
  private String rightOphthalPupilId;
  @Column(name = "right_ophthal_pupil_name")
  private String rightOphthalPupilName;
  @Column(name = "right_ophthal_pupil_value_id")
  private String rightOphthalPupilValueId;
  @Column(name = "right_ophthal_pupil_value_name")
  private String rightOphthalPupilValueName;
  @Column(name = "right_ophthal_pupil_other")
  private String rightOphthalPupilOther;

  @Column(name = "right_ophthal_crystalline_lens_id")
  private String rightOphthalCrystallineLensId;
  @Column(name = "right_ophthal_crystalline_lens_name")
  private String rightOphthalCrystallineLensName;
  @Column(name = "right_ophthal_crystalline_lens_other")
  private String rightOphthalCrystallineLensOther;

  @Column(name = "right_ophthalmoscopy_id")
  private String rightOphthalmoscopyId;
  @Column(name = "right_ophthalmoscopy_name")
  private String rightOphthalmoscopyName;
  @Column(name = "right_ophthalmoscopy_value1_id")
  private String rightOphthalmoscopyValue1Id;
  @Column(name = "right_ophthalmoscopy_value1_name")
  private String rightOphthalmoscopyValue1Name;
  @Column(name = "right_ophthalmoscopy_value1_other")
  private String rightOphthalmoscopyValue1Other;
  @Column(name = "right_ophthalmoscopy_value2_id")
  private String rightOphthalmoscopyValue2Id;
  @Column(name = "right_ophthalmoscopy_value2_name")
  private String rightOphthalmoscopyValue2Name;
  @Column(name = "right_ophthalmoscopy_value3_id")
  private String rightOphthalmoscopyValue3Id;
  @Column(name = "right_ophthalmoscopy_value3_name")
  private String rightOphthalmoscopyValue3Name;

  @Column(name = "left_ophthal_visual_acuity_id")
  private String leftOphthalVisualAcuityId;
  @Column(name = "left_ophthal_visual_acuity_name")
  private String leftOphthalVisualAcuityName;
  @Column(name = "left_ophthal_visual_acuity_value_id")
  private String leftOphthalVisualAcuityValueId;
  @Column(name = "left_ophthal_visual_acuity_value_name")
  private String leftOphthalVisualAcuityValueName;

  @Column(name = "left_ophthal_light_perception_id")
  private String leftOphthalLightPerceptionId;
  @Column(name = "left_ophthal_light_perception_name")
  private String leftOphthalLightPerceptionName;

  @Column(name = "left_ophthal_colour_perception_id")
  private String leftOphthalColourPerceptionId;
  @Column(name = "left_ophthal_colour_perception_name")
  private String leftOphthalColourPerceptionName;

  @Column(name = "left_ophthal_visual_field_id")
  private String leftOphthalVisualFieldId;
  @Column(name = "left_ophthal_visual_field_name")
  private String leftOphthalVisualFieldName;
  @Column(name = "left_ophthal_visual_field_value_id")
  private String leftOphthalVisualFieldValueId;
  @Column(name = "left_ophthal_visual_field_value_name")
  private String leftOphthalVisualFieldValueName;

  @Column(name = "left_ophthal_ocular_motility_id")
  private String leftOphthalOcularMotilityId;
  @Column(name = "left_ophthal_ocular_motility_name")
  private String leftOphthalOcularMotilityName;
  @Column(name = "left_ophthal_ocular_motility_value_id")
  private String leftOphthalOcularMotilityValueId;
  @Column(name = "left_ophthal_ocular_motility_value_name")
  private String leftOphthalOcularMotilityValueName;

  @Column(name = "left_ophthal_eyelid_id")
  private String leftOphthalEyelidId;
  @Column(name = "left_ophthal_eyelid_name")
  private String leftOphthalEyelidName;
  @Column(name = "left_ophthal_eyelid_value_id")
  private String leftOphthalEyelidValueId;
  @Column(name = "left_ophthal_eyelid_value_name")
  private String leftOphthalEyelidValueName;
  @Column(name = "left_ophthal_eyelid_other")
  private String leftOphthalEyelidOther;

  @Column(name = "left_ophthal_conjunctiva_id")
  private String leftOphthalConjunctivaId;
  @Column(name = "left_ophthal_conjunctiva_name")
  private String leftOphthalConjunctivaName;
  @Column(name = "left_ophthal_conjunctiva_other")
  private String leftOphthalConjunctivaOther;

  @Column(name = "left_ophthal_corneal_id")
  private String leftOphthalCornealId;
  @Column(name = "left_ophthal_corneal_name")
  private String leftOphthalCornealName;
  @Column(name = "left_ophthal_corneal_other")
  private String leftOphthalCornealOther;

  @Column(name = "left_ophthal_anterior_chamber_id")
  private String leftOphthalAnteriorChamberId;
  @Column(name = "left_ophthal_anterior_chamber_name")
  private String leftOphthalAnteriorChamberName;
  @Column(name = "left_ophthal_anterior_chamber_other")
  private String leftOphthalAnteriorChamberOther;

  @Column(name = "left_ophthal_angle_anterior_chamber_id")
  private String leftOphthalAngleAnteriorChamberId;
  @Column(name = "left_ophthal_angle_anterior_chamber_name")
  private String leftOphthalAngleAnteriorChamberName;
  @Column(name = "left_ophthal_angle_anterior_chamber_other")
  private String leftOphthalAngleAnteriorChamberOther;

  @Column(name = "left_ophthal_iris_id")
  private String leftOphthalIrisId;
  @Column(name = "left_ophthal_iris_name")
  private String leftOphthalIrisName;
  @Column(name = "left_ophthal_iris_other")
  private String leftOphthalIrisOther;

  @Column(name = "left_ophthal_pupil_id")
  private String leftOphthalPupilId;
  @Column(name = "left_ophthal_pupil_name")
  private String leftOphthalPupilName;
  @Column(name = "left_ophthal_pupil_value_id")
  private String leftOphthalPupilValueId;
  @Column(name = "left_ophthal_pupil_value_name")
  private String leftOphthalPupilValueName;
  @Column(name = "left_ophthal_pupil_other")
  private String leftOphthalPupilOther;

  @Column(name = "left_ophthal_crystalline_lens_id")
  private String leftOphthalCrystallineLensId;
  @Column(name = "left_ophthal_crystalline_lens_name")
  private String leftOphthalCrystallineLensName;
  @Column(name = "left_ophthal_crystalline_lens_other")
  private String leftOphthalCrystallineLensOther;

  @Column(name = "left_ophthalmoscopy_id")
  private String leftOphthalmoscopyId;
  @Column(name = "left_ophthalmoscopy_name")
  private String leftOphthalmoscopyName;
  @Column(name = "left_ophthalmoscopy_value1_id")
  private String leftOphthalmoscopyValue1Id;
  @Column(name = "left_ophthalmoscopy_value1_name")
  private String leftOphthalmoscopyValue1Name;
  @Column(name = "left_ophthalmoscopy_value1_other")
  private String leftOphthalmoscopyValue1Other;
  @Column(name = "left_ophthalmoscopy_value2_id")
  private String leftOphthalmoscopyValue2Id;
  @Column(name = "left_ophthalmoscopy_value2_name")
  private String leftOphthalmoscopyValue2Name;
  @Column(name = "left_ophthalmoscopy_value3_id")
  private String leftOphthalmoscopyValue3Id;
  @Column(name = "left_ophthalmoscopy_value3_name")
  private String leftOphthalmoscopyValue3Name;

}
