package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.dto.registration_service.PrintTypeEnum;
import co.egen.somch.common.enums.LanguageEnum;
import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import co.egen.somch.common.enums.opd_service.TicketType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Accessors(chain = true)
public class AppointmentSearchDto extends SearchDto {

  private Boolean onlyToday;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate startDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate endDate;

  private String appointmentId;
  private List<String> appointmentIdList;
  private String appointmentNcId;

  private Integer serialNo;
  private String ticketId;
  private List<String> ticketIdList;

  private String ticketNcId;
  private List<String> ticketNcIdList;
  private List<TicketType> ticketTypeList;

  private AppointmentStatus appointmentStatus;
  
  private List<AppointmentStatus> appointmentStatusList;

  private String patientId;
  private List<String> patientIdList;
  private String patientName;
  private String phoneNumber;
  private String patientRegId;
  private List<String> patientRegIdList;

  private List<String> departmentIdList;
  private String departmentId;
  private String departmentName;

  private String doctorId;
  private String doctorName;

  private List<String> roomIdList;
  private String roomId;
  private String roomName;
  private String searchTerm;

  private PrintTypeEnum printType;
  private LanguageEnum language;
}
