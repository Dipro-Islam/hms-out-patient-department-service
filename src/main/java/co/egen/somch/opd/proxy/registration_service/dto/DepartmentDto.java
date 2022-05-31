package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class DepartmentDto {

  private String id;
  @NotEmpty
  private String name;
  private String departmentParentId;
  private DepartmentDto departmentParent;
  private String reportHeader;
  private String departmentHead;

  private Boolean clinical;
  private Boolean dental;
  private Boolean medical;
  private Boolean ipd;
  private Boolean pathology;
  private Boolean radiology;
  private Boolean defaultInd;
  private Boolean cashPoint;
  private Boolean eye;
  private Boolean dispensary;
  private Boolean centralStore;
  private Boolean prescriptionStore;
  private Boolean requisitionTo;

  private Boolean enabled;
}
