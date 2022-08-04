package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.common.dto.registration_service.EmployeeDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class DoctorDeskRoomResponse {

	private Integer totalPatientInRoom;

	private String roomId;
	private String roomNumber;

	private List<EmployeeDto> doctorList;

}
