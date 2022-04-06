package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.TicketType;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketSearchDto {

  @Enumerated(EnumType.STRING)
  private TicketType ticketTypeEnumKey;

  private String patientRegId;
  private List<String> patientRegIdList;
  private String phoneNumber;

  private String departmentId;
  private String departmentName;

  private String ticketId;
  private List<String> ticketIdList;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate fromDate;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate toDate;

  private Integer page;
  private Integer size = 10;

  private String sortKey;
  private String sortOrder;
}
