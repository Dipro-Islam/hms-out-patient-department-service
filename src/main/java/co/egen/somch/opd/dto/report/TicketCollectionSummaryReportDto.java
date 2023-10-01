package co.egen.somch.opd.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketCollectionSummaryReportDto {

  private LocalDate ticketDate;
  private String ticketFormattedDate;
  private Long totalTicketCount = 0L;
  private Double totalTicketCollection = 0d;
  private String collectedById;
  private String collectedByName;

}
