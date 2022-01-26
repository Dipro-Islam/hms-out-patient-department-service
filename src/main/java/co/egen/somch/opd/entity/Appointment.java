package co.egen.somch.opd.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "opd_appointment")
@ToString
@Data
public class Appointment extends Auditable {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "serial_no")
    private String serialNo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "appointment_date")
    private LocalDate appointmentDate;

    @Column(name = "major_complaint")
    private String majorComplaint;

    @Column(name = "appointment_status")
    private Integer appointmentStatus;

    @Column(name = "ticket_id")
    private String ticketId;

    @Column(name = "room_id")
    private String roomId;

    @Column(name = "room_name")
    private String roomName;
}
