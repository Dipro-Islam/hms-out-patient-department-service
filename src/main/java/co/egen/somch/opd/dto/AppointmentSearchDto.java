package co.egen.somch.opd.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentSearchDto {
    private String roomId;
    private String appointmentDate;
    private String ticketId;
    private Integer page;
    private Integer size = 10;
    private String sortParam;
    private String sortOrder;
}
