package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotEmpty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class DepartmentDto {
    
    private String id;
    private String departmentParentId;
    
    @NotEmpty
    private String name;
    
    private Boolean enabled;
    
    @Override
    public String toString() {
        return "DepartmentDto{" + "id='" + id + '\'' + ", departmentParentId='" + departmentParentId + '\''
            + ", name='" + name + '\'' + ", enabled=" + enabled + '}';
    }
}
