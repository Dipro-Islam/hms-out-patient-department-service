package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.InvestigationType;
import co.egen.somch.common.enums.opd_service.ReportDepartment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_prescription_investigation")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class PrescriptionInvestigation extends Auditable {
  //todo add radiology or pathology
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

  @Column(name = "investigation_id")
  private String investigationId; //lookup

  @Column(name = "investigation_name")
  private String investigationName; //lookup

  @Column(name = "opd_lookup_detail_nc_id")
  private String opdLookupDetailNcId; //lookupDetail

//  @Column(name = "investigation_finding_id")
//  private String investigationFindingId; //lookup
//
//  @Column(name = "investigation_finding_name")
//  private String investigationFindingName; //lookup

  @Column(name = "investigation_finding_note")
  private String investigationFindingNote;

  @Column(name = "investigation_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private InvestigationType investigationType;

  @Column(name = "report_department")
  @Enumerated(EnumType.STRING)
  private ReportDepartment reportDepartment;

  @Column(name = "report_delivery_status", length = 20)
  private String reportDeliveryStatus;//lookup

  @Column(name = "report_id", length = 20)
  private String reportId;//rediology or pathology report id


}
