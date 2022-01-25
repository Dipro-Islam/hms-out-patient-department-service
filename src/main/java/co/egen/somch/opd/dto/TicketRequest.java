package co.egen.somch.opd.dto;

import lombok.Data;

@Data
public class TicketRequest {
    private String patientRegId;
    private String departmentId;
    private Integer price;
}
