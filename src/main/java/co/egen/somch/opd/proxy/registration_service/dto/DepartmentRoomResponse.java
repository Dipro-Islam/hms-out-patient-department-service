package co.egen.somch.opd.proxy.registration_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DepartmentRoomResponse {

    private String departmentId;
    private String departmentName;
    private List<RoomResponse> rooms;
}
