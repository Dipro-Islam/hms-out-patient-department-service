package co.egen.somch.opd.entity;


import co.egen.somch.common.enums.opd_service.InvestigationStatusEnum;
import co.egen.somch.common.enums.opd_service.InvestigationTypeEnum;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;

@Entity
@Table(name = "opd_favorite_investigation")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class FavoriteInvestigation extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @Column(name = "investigation_id")
  private String investigationId; //lis, ris

  @Column(name = "investigation_code")
  private String investigationCode; //lis, ris

  @Column(name = "investigation_name")
  private String investigationName; //lis, ris

  @Column(name = "investigation_status_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private InvestigationStatusEnum investigationStatusEnumKey;   //CURRENT_INVESTIGATION, PREVIOUS_INVESTIGATION;

  @Column(name = "investigation_type_enum_key", nullable = false)
  @Enumerated(EnumType.STRING)
  private InvestigationTypeEnum investigationTypeEnumKey;   //RADIOLOGY, LABORATORY, PATHOLOGY, BLOOD_BANK

  @Column(name = "investigation_department_type")
  private String investigationDepartmentType; //lis, ris

  @Column(name = "investigation_department_id")
  private String investigationDepartmentId; //lis, ris

  @Column(name = "investigation_department_name")
  private String investigationDepartmentName; //lis, ris

  @Column(name = "investigation_branch_id")
  private String investigationBranchId; //lis, ris

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

}
