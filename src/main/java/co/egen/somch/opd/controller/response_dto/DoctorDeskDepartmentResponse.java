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

	private Boolean opd;
	private Boolean ipd;
	private Boolean dental;
	private Boolean eye;
	private Boolean emergency;
	private Boolean therapy;

	private Boolean radiology;
	private Boolean pathology;
	private Boolean laboratory;
	private Boolean bloodBank;
	private Boolean ot;
	private Boolean icu;

	private Boolean gynecology;
	private Boolean telemedicine;
	private Boolean other;

	private Boolean defaultFlag;
	private Boolean enabled;

	private Integer totalPatientInDepartment;
	private Integer totalRoomInDepartment;
	
	private String date = LocalDate.now().toString();
	
	private List<DoctorDeskRoomResponse> doctorDeskRoomResponseList;
}
