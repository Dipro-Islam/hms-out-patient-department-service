package co.egen.somch.opd.dto;

import co.egen.somch.opd.entity.Appointment;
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
import java.util.List;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class TicketDto {
  private String id;

  private String ticketId;
  private Double price;

  @NotEmpty
  private String departmentId;
  private String departmentName;
  private String chiefComplain;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ticketDate;

  @NotEmpty
  private String patientRegId;

  @Enumerated(EnumType.STRING)
  private TicketStatus ticketStatus;

  private List<AppointmentDto> appointmentList;

  public TicketDto(String id) {
    this.id = id;
  }
}
