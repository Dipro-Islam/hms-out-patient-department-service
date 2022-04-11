package co.egen.somch.opd.controller.response_dto;

import co.egen.somch.opd.dto.TicketDto;
import co.egen.somch.opd.enums.AppointmentType;
import co.egen.somch.opd.enums.PatientRelationTypeEnum;
import co.egen.somch.opd.enums.PatientTypeEnum;
import co.egen.somch.opd.enums.RegistrationTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class AppointmentRoomSummery {
  private String roomId;
  private String doctorId;
  private int totalPending;
  private int totalPrescribed;

}
