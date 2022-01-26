package co.egen.somch.opd.dto;

import lombok.Data;

import java.util.Date;

@Data
public class AppointmentRequest {
    private String ticketId;
    private String roomId;
    private String majorComplaint;
    private String appointmentDate;
    private Integer appointmentStatus;
}
