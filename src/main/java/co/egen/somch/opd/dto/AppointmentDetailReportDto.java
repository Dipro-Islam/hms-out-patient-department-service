package co.egen.somch.opd.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AppointmentDetailReportDto {

    private String departmentName;
    private String appointmentDate;
    private String roomName;
    private String doctorName;
    private String serialNo;
    private String patientRegId;
    private String patientName;
    private String gender;
}
