package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.AppointmentStatus;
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
@Table(name = "opd_appointment", uniqueConstraints = {
  @UniqueConstraint(name = "uk_opd_appointment_appointment_nc_id", columnNames = "appointment_nc_id")
})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Appointment extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "appointment_nc_id", nullable = false)
  private String appointmentNcId;

  @Column(name = "serial_no")
  private Integer serialNo;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  @Column(name = "appointment_date")
  private LocalDate appointmentDate;

  @Column(name = "appointment_status")
  @Enumerated(EnumType.STRING)
  private AppointmentStatus appointmentStatus;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @Column(name = "prescribing_at")
  private LocalDateTime prescribingAt;

  @Column(name = "prescribing_by_id")
  private String prescribingById;

  @Column(name = "prescribing_by_name")
  private String prescribingByName;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  @Column(name = "prescribed_at")
  private LocalDateTime prescribedAt;

  @Column(name = "prescribed_by_id")
  private String prescribedById;

  @Column(name = "prescribed_by_name")
  private String prescribedByName;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ticket_id", foreignKey = @ForeignKey(name = "fk_opd_appointment_ticket_id"))
  private Ticket ticket;

  @Column(name = "ticket_id", insertable = false, updatable = false)
  private String ticketId;

  @Column(name = "ticket_nc_id")
  private String ticketNcId;

  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "doctor_id")
  private String doctorId;

  @Column(name = "doctor_name")
  private String doctorName;

  @Column(name = "room_id")
  private String roomId;

  @Column(name = "room_name")
  private String roomName;

  @Column(name = "user_input_for_chief_complaint")
  private String userInputForChiefComplaint;
  @Column(name = "opd_lookup_detail_id_for_chief_complaint")
  private String opdLookupDetailIdForChiefComplaint;
  @Column(name = "opd_lookup_detail_name_for_chief_complaint")
  private String opdLookupDetailNameForChiefComplaint;
  @Column(name = "opd_lookup_detail_nc_id_for_chief_complaint")
  private String opdLookupDetailNcIdForChiefComplaint;

  @Column(name = "priority_id")
  private String priorityId;

  @Column(name = "priority_details")
  private String priorityDetail;

  @Column(name = "reference_referred_appointment_id")
  private String referenceReferredAppointmentId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "referred_appointment_info_id")
  private ReferredAppointmentInfo referredAppointmentInfo;

  @Column(name = "referred_appointment_info_id", insertable = false, updatable = false)
  private String referredAppointmentInfoId;

  @OneToMany(mappedBy = "appointment", fetch = FetchType.LAZY)
  private List<Prescription> prescriptionList;

  @OneToMany(mappedBy = "appointment", fetch = FetchType.LAZY)
  private List<ReferredAppointmentInfo> referredAppointmentInfoList;

  @Column(name = "dghs_health_id")
  private String dghsHealthId;

  public Appointment(String id) {
    this.id = id;
  }

}
