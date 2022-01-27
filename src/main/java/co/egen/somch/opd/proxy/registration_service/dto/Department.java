package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Data;

@Data
public class Department {
    private String id;
    private Long departmentParentId;
    private String name;
    private Boolean status;
}
