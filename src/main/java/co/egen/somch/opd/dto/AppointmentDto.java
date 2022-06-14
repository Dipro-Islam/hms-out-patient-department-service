package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentDto {

  private String id;
  private String appointmentNcId;
  private Integer serialNo;

  @NotNull
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate appointmentDate;

  @Enumerated(EnumType.STRING)
  private AppointmentStatus appointmentStatus;

  private TicketDto ticket;
  @NotEmpty
  private String ticketId;
  private String ticketNcId;


  @NotEmpty
  private String patientId;
  private String patientRegId;

  @NotEmpty
  private String departmentId;
  private String departmentName;
  private String doctorId;
  private String doctorName;

  @NotEmpty
  private String roomId;
  private String roomName;

  private String chiefComplain;
  private String priorityId;
  private String priorityDetail;
}
