package co.egen.somch.opd.entity;

import co.egen.somch.common.enums.opd_service.TicketStatus;
import co.egen.somch.common.enums.opd_service.TicketType;
import co.egen.somch.opd.dto.enums.TransactionStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "opd_ticket", uniqueConstraints = {
  @UniqueConstraint(name = "uk_opd_ticket_ticket_nc_id", columnNames = "ticket_nc_id")
})
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class Ticket extends Auditable {

  @Id
  @GeneratedValue(generator = "uuid")
  @GenericGenerator(name = "uuid", strategy = "uuid2")
  private String id;

  @Column(name = "ticket_nc_id", nullable = false)
  private String ticketNcId;

  private Double price;

  @Column(name = "department_id")
  private String departmentId;

  @Column(name = "department_name")
  private String departmentName;

  @Column(name = "previous_department_id")
  private String previousDepartmentId;

  @Column(name = "previous_department_name")
  private String previousDepartmentName;

  @Column(name = "user_input_for_chief_complaint")
  private String userInputForChiefComplaint;
  @Column(name = "opd_lookup_detail_id_for_chief_complaint")
  private String opdLookupDetailIdForChiefComplaint;
  @Column(name = "opd_lookup_detail_name_for_chief_complaint")
  private String opdLookupDetailNameForChiefComplaint;
  @Column(name = "opd_lookup_detail_nc_id_for_chief_complaint")
  private String opdLookupDetailNcIdForChiefComplaint;

  @Column(name = "ticket_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ticketDate;

  //todo add patient primary key, remove patient ncid, phonenumber
  @Column(name = "patient_id")
  private String patientId;

  @Column(name = "patient_reg_id")
  private String patientRegId;

  @Column(name = "patient_name")
  private String patientName;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Column(name = "gender_id")
  private String genderId;

  @Column(name = "gender_name")
  private String genderName;

  @Column(name = "dob")
  private LocalDate dob;

  @Column(name = "invoice_id")
  private String invoiceId;

  @Column(name = "invoice_nc_id")
  private String invoiceNcId;

  @Column(name = "invoice_date")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime invoiceDate;

  @Column(name = "ticket_status")
  @Enumerated(EnumType.STRING)
  private TicketStatus ticketStatus;

  @Column(name = "ticket_type", nullable = false)
  @Enumerated(EnumType.STRING)
  private TicketType ticketType;

  @Column(name = "paid_flag")
  private Boolean paidFlag;

  @Column(name = "sp_order_id")
  private String onlineTransactionId;

  @Column(name = "online_transaction_instantiate_at")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime onlineTransactionInstantiateAt;

  @Column(name = "online_transaction_verified_at")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime onlineTransactionVerifiedAt;

  @Column(name = "online_transaction_status")
  @Enumerated(EnumType.STRING)
  private TransactionStatus onlineTransactionStatus;

  @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
  private List<Appointment> appointmentList;

  @OneToMany(mappedBy = "ticket", fetch = FetchType.LAZY)
  private List<ReferredAppointmentInfo> referredAppointmentInfoList;

  @Column(name = "dghs_health_id")
  private String dghsHealthId;

  public Ticket(String id) {
    this.id = id;
  }
}
