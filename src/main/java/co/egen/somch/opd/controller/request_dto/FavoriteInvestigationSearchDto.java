package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FavoriteInvestigationSearchDto extends SearchDto {
  private String id;
  private String investigationId;
  private String investigationCode;
  private String investigationName;
  private String investigationDepartmentType;
  private String investigationDepartmentId;
  private String investigationDepartmentName;
  private String investigationBranchId;
  private String prescribedById;
  private String prescribedByName;
  private String departmentId;
  private String departmentName;
  private String investigationFromDepartmentId;
  private String investigationFromDepartmentName;
}
