package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RoomResponse {

    private String roomId;
    private String roomName;
    private String description;
    private Integer capacity;
}
