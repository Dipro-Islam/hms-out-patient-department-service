package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentSearchDto {
    private String roomId;
    private String appointmentStartDate;
    private String appointmentEndDate;
    private String ticketId;
    private Integer page = 0;
    private Integer size = 10;
    private String sortKey;
    private String sortOrder;

    private String department;
    private String registrationNo;
    private String phoneNo;
    private String roomNo;
    private String searchTerm;
}
