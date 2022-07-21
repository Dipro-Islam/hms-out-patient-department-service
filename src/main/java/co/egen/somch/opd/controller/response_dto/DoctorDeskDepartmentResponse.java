package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class DoctorDeskDepartmentResponse {
	
	private String departmentId;
	private String departmentName;
	
	private Integer totalPatientInDepartment;
	private Integer totalRoomInDepartment;
	
	private String date = LocalDate.now().toString();
	
	private List<DoctorDeskRoomResponse> doctorDeskRoomResponseList;
}
