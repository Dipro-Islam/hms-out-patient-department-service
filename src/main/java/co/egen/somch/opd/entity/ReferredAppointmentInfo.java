package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.ReferredType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.LazyToOne;
import org.hibernate.annotations.LazyToOneOption;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_referred_appointment_info")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class ReferredAppointmentInfo extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "referred_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime referredDate;

  @Column(name = "referred_by_id")
  private String referredById;    // which doctor referred this patient

  @Column(name = "referred_by_name")
  private String referredByName;    // which doctor referred this patient

  @Column(name = "from_department_id")
  private String fromDepartmentId;    // from which department it is referred

  @Column(name = "from_department_name")
  private String fromDepartmentName;   // from which department it is referred

  @Column(name = "to_department_id")
  private String toDepartmentId;

  @Column(name = "to_department_name")
  private String toDepartmentName;

  @Column(name = "to_room_id")
  private String toRoomId;

  @Column(name = "to_room_name")
  private String toRoomName;

  @Column(name = "referred_to_id")
  private String referredToId;   // to which doctor this patient is referred

  @Column(name = "referred_to_name")
  private String referredToName;    // to which doctor this patient is referred

  @Column(name = "referred_to_hospital_id")
  private String referredToHospitalId;

  @Column(name = "referred_to_hospital_name")
  private String referredToHospitalName;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "patient_name")
  private String patientName;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "prescription_id", unique = true)
  @LazyToOne(value = LazyToOneOption.PROXY)
  private Prescription prescription;

  @Column(name = "prescription_id", insertable = false, updatable = false)
  private String prescriptionId;

  @Column(name = "prescription_nc_id", unique = true)
  private String prescriptionNcId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "appointment_id")
  private Appointment appointment;

  @Column(name = "appointment_id", insertable = false, updatable = false)
  private String appointmentId;

  @Column(name = "appointment_nc_id")
  private String appointmentNcId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ticket_id")
  private Ticket ticket;

  @Column(name = "ticket_id", insertable = false, updatable = false)
  private String ticketId;

  @Column(name = "ticket_nc_id")
  private String ticketNcId;

  @Column(name = "referred_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private ReferredType referredType;

  @Column(name = "is_appointed")
  private Boolean isAppointed;

  @OneToMany(mappedBy = "referredAppointmentInfo", fetch = FetchType.LAZY)
  private List<Appointment> appointmentList;

  public ReferredAppointmentInfo(String id) {
    this.id = id;
  }
}
