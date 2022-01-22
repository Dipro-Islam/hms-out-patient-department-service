package co.egen.somch.opd.dto;


import lombok.Data;

import javax.persistence.Column;

@Data
public class TicketDto {

    private String id;
    
    private Integer price;
    
    private String patientRegId;
    
    private String patientName;
    
    private String departmentId;
    
    private String departmentName;
}
