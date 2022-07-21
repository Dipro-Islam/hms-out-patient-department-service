package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class DoctorDeskRoomResponse {
	
	private Integer totalPatientInRoom;
	
	private String roomId;
	private String roomNumber;
	
	private String employeeId;
	private String doctorName;
}
