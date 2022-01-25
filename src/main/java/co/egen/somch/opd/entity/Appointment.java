package co.egen.somch.opd.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "opd_appointment")
@ToString
@Data
public class Appointment extends Auditable{
    @Id
    @GeneratedValue(generator="uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "serial_no")
    private String serialNo;

    @JsonFormat(pattern = "dd/MM/yyyy")
    @Column(name = "appointment_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date appointmentDate;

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
