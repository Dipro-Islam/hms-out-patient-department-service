package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.FavoriteType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.lang.NonNull;

import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class FavoriteInvestigationSearchDto extends SearchDto {
  private String id;
  private String investigationId;
  private String investigationCode;
  private String investigationName;
  private String investigationDepartmentType;
  private String investigationDepartmentId;
  private String investigationDepartmentName;
  private String investigationBranchId;
  private String doctorId;
  private String departmentId;
  private String departmentName;
}
