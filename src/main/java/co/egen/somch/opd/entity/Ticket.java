package co.egen.somch.opd.entity;

import co.egen.somch.opd.enums.TicketType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "opd_ticket")
@Getter
@Setter
@NoArgsConstructor
@Accessors(chain = true)
public class Ticket extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  private Double price;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "ticket_type")
  @Enumerated(EnumType.STRING)
  private TicketType ticketTypeEnumKey;

  @Column(name = "ticket_type_enum_value")
  private String ticketTypeEnumValue;

  @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
  private List<Appointment> appointmentList;

}
