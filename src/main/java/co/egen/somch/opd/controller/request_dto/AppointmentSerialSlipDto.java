package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentSerialSlipDto {

    private String dghsHealthId;
    private String patientRegId;
    private String patientName;
    private String appointmentDate;
    private String age;
    private String departmentName;
    private String roomName;
    private String serialNo;
    private Double price;

}
