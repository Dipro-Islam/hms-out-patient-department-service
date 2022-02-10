package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketResponse {

    private String id;
    
    private Integer price;
    
    private String patientRegId;
    private String patientName;
    private String patientType;

    private Integer age;
    private String gender;
    private String phone;
    private String district;
    private String upozila;
    private String thana;
    private String address;

    private String departmentId;
    private String departmentName;
    private Integer type;
}
