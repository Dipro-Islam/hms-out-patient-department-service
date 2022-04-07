package co.egen.somch.opd.entity;

import co.egen.somch.opd.enums.TicketType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_ticket")
@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class Ticket extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "ticket_id")
  private String ticketId;

  private Double price;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "chief_complain", length = 350)
  private String chiefComplain;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ticketDate;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "ticket_type")
  @Enumerated(EnumType.STRING)
  private TicketType ticketTypeEnumKey;

  @Column(name = "ticket_type_enum_value")
  private String ticketTypeEnumValue;

  @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
  private List<Appointment> appointmentList;

  public Ticket(String id) {
    this.id = id;
  }
}
