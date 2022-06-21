package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.TicketStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TicketDto {
  private String id;

  private String ticketNcId;
  private Double price;

  @NotEmpty
  private String departmentId;
  private String departmentName;
  private String previousDepartmentId;
  private String previousDepartmentName;

  private String chiefComplain;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ticketDate;

  @NotEmpty
  private String patientId;

  @NotEmpty
  private String patientRegId;
  private String phoneNumber;

  private String invoiceNumber;
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime billDate;

  @Enumerated(EnumType.STRING)
  private TicketStatus ticketStatus;

  private List<AppointmentDto> appointmentList;
}
