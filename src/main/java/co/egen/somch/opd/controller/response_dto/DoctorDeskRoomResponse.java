package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDeskRoomResponse {

    private Integer totalPatient;
    private String roomNumber;
    private String doctorName;

}
