package co.egen.somch.opd.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class TicketRequest {
    @NotBlank
    private String patientRegId;
    @NotBlank
    private String departmentId;
    private Integer price;
}
