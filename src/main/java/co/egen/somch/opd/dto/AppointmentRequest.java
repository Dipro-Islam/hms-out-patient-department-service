package co.egen.somch.opd.dto;

import lombok.Data;

@Data
public class AppointmentRequest {
    private String ticketId;
    private String roomId;
    private String majorComplaint;
}
