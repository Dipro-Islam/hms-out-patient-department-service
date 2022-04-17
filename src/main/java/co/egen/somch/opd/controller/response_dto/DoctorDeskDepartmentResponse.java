package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDeskDepartmentResponse {

    private String departmentName;
    private Integer totalPatient;
    private Integer totalRoom;
    private String date;
    private List<DoctorDeskRoomResponse> roomList;

}
