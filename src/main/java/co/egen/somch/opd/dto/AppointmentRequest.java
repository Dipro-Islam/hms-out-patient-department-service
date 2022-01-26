package co.egen.somch.opd.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class AppointmentRequest {
    @NotBlank
    private String ticketId;
    @NotBlank
    private String roomId;
    @NotBlank
    private String majorComplaint;
    @NotBlank
    private String appointmentDate;
    private Integer appointmentStatus;
}
