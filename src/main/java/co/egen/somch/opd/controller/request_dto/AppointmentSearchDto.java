package co.egen.somch.opd.controller.request_dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AppointmentSearchDto {

    private String appointmentStartDate;
    private String appointmentEndDate;
    private String department;
    private String registrationNo;
    private String phoneNo;
    private String roomNo;
    private String searchTerm;
    private int page = 0;
    private int size = 10;
}
