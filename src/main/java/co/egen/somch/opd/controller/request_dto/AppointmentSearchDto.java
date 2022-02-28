package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentSearchDto {
    private String appointmentStartDate;
    private String appointmentEndDate;
    private String ticketId;
    private Integer page = 0;
    private Integer size = 10;
    private String sortKey;
    private String sortOrder;
    private Integer appointmentStatus;

    private String patientRegId;
    private String patientName;
    private String departmentName;
    private String phoneNumber;
    private String roomName;
    private String searchTerm;
    private String[] roomIds;
}
