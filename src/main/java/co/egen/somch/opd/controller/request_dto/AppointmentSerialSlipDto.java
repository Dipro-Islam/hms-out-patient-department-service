package co.egen.somch.opd.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentSerialSlipDto {

    private String patientRegId;
    private String patientName;
    private String appointmentDate;
    private String age;
    private String departmentName;
    private String roomName;
    private String serialNo;

}
