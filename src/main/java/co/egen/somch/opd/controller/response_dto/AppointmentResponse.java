package co.egen.somch.opd.controller.response_dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AppointmentResponse {
    private String id;
    private Integer serialNo;
    private String appointmentDate;
    private String patientRegId;
    private String patientName;
    private Integer age;
    private String gender;
    private String majorComplaint;
    private String departmentId;
    private String departmentName;
    private String ticketId;
    private String roomId;
    private String roomName;
    private Integer appointmentStatus;
    private String phoneNumber;
}
