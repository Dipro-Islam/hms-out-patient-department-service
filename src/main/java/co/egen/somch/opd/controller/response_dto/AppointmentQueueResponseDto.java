package co.egen.somch.opd.controller.response_dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentQueueResponseDto {
	
	private String prescriptionId;
	private String nextPrescriptionId;
	private String roomId;
	
}
