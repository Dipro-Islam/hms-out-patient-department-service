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
}
