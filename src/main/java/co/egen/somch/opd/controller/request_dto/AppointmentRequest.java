package co.egen.somch.opd.controller.request_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentRequest {
    @NotBlank
    private String ticketId;
    @NotBlank
    private String departmentId;
    @NotBlank
    private String roomId;
    @NotBlank
    private String majorComplaint;
    @NotBlank
    private String appointmentDate;
    private Integer appointmentStatus;
}
