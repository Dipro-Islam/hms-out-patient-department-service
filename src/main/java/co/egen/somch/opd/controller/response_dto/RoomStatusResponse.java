package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RoomStatusResponse {
    private String roomId;
    private String roomName;
    private Integer waitingPatientNo;
    private Integer prescribedPatientNo;
}
