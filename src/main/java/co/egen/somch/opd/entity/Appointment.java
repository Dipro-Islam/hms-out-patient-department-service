package co.egen.somch.opd.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "opd_appointment")
@Getter
@Setter
public class Appointment extends Auditable {
    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Column(name = "serial_no")
    private Integer serialNo;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @JsonFormat(pattern = "yyyy-MM-dd hh:mm")
    @Column(name = "appointment_date")
    private LocalDateTime appointmentDate;

    @Column(name = "major_complaint")
    private String majorComplaint;

    @Column(name = "appointment_status")
    private Integer appointmentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ticket_id",
            foreignKey = @ForeignKey(
                    name = "opd_appointment_ticket_id_fk"
            )
    )
    private Ticket ticket;

    @Column(name = "department_id")
    private String departmentId;

    @Column(name = "department_name")
    private String departmentName;

    @Column(name = "room_id")
    private String roomId;

    @Column(name = "room_name")
    private String roomName;
}
