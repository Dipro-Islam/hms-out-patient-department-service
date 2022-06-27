package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentQueueResponseDto {
	
	private String appointmentNcId;
	private Integer currentAppointmentSerialNo;
	private String nextAppointmentNcId;
	private Integer nextAppointmentSerialNo;
	private String roomId;
	private String roomName;
	
}
