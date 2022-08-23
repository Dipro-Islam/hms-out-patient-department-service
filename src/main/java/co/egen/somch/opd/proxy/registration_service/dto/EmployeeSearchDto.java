package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeSearchDto {
    private String id;
    private List<String> idList;
    private String employeeTypeEnumKey;
    private String employeeId;
    private String name;
    private String contactNumber;
    private List<String> employeeIdList;
    private String searchTerm;
    private Integer page;
    private Integer size = 10;
}
