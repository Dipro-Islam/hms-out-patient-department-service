package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.InvestigationStatusEnum;
import co.egen.somch.common.enums.opd_service.InvestigationTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_investigation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class PrescriptionInvestigation extends Auditable {
  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", foreignKey = @ForeignKey(name = "fk_opd_prescription_investigation_prescription_id"))
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id")
  private String prescriptionNcId;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "admission_id")
  private String admissionId;

  @Column(name = "admission_nc_id")
  private String admissionNcId;

  @Column(name = "investigation_id")
  private String investigationId; //lis, ris

  @Column(name = "investigation_code")
  private String investigationCode; //lis, ris

  @Column(name = "investigation_name")
  private String investigationName; //lis, ris

  @Column(name = "investigation_finding_note")
  private String investigationFindingNote;

  @Column(name = "investigation_status_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private InvestigationStatusEnum investigationStatusEnumKey;  //CURRENT_INVESTIGATION, PREVIOUS_INVESTIGATION;

  @Column(name = "investigation_type_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private InvestigationTypeEnum investigationTypeEnumKey;   //RADIOLOGY, LABORATORY, PATHOLOGY, BLOOD_BANK

  @Column(name = "department_id")
  private String departmentId; //lis, ris

  @Column(name = "department_name")
  private String departmentName; //lis, ris

  @Column(name = "branch_id")
  private String branchId; //lis, ris


  @Column(name = "report_delivery_status", length = 20)
  private String reportDeliveryStatus;//lookup

  @Column(name = "report_id")
  private String reportId; //rediology or pathology report id


  @Column(name = "on_behalf_of_doctor_id")
  private String onBehalfOfDoctorId;

  @Column(name = "on_behalf_of_doctor_name")
  private String onBehalfOfDoctorName;

}
