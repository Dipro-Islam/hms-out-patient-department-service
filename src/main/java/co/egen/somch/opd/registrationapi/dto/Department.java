package co.egen.somch.opd.registrationapi.dto;

import lombok.Data;

@Data
public class Department {
    private String id;
    private Long departmentParentId;
    private String name;
    private Boolean status;
}
