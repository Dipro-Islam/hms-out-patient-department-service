package co.egen.somch.opd.controller.request_dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketSearchDto {
  private Integer ticketType;
  private String patientRegId;
  private Integer page;
  private Integer size = 10;
  private String sortKey;
  private String sortOrder;
}
