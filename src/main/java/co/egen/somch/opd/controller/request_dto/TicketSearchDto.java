package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.registration_service.PrintTypeEnum;
import co.egen.somch.common.enums.LanguageEnum;
import co.egen.somch.common.enums.opd_service.TicketStatus;
import co.egen.somch.common.enums.opd_service.TicketType;
import co.egen.somch.opd.dto.enums.BillTypeEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import co.egen.somch.common.dto.SearchDto;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketSearchDto extends SearchDto {

  @Enumerated(EnumType.STRING)
  private TicketStatus ticketStatus;

  private String patientId;
  private List<String> patientIdList;

  private String patientRegId;
  private List<String> patientRegIdList;
  private String phoneNumber;
  private String genderId;
  private String genderName;
  private LocalDate dob;

  private String departmentId;
  private List<String> departmentIdList;
  private String departmentName;

  private String ticketId;
  private List<String> ticketIdList;

  private String ticketNcIdSearchTerm;
  private String ticketNcId;
  private List<String> ticketNcIdList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
  @JsonFormat(pattern = "HH:mm:ss")
  private LocalTime fromTime;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate toDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.TIME)
  @JsonFormat(pattern = "HH:mm:ss")
  private LocalTime toTime;

  private String invoiceNcId;

  private String searchTerm;

  private PrintTypeEnum printType;

  private LanguageEnum language;

  private BillTypeEnum billType;

  private String createdBy;
  private String createdByName;

  private Boolean paidFlag;
  private Integer numberOfDayBeforeTicketBought;
  private List<TicketType> ticketTypeList;
}
