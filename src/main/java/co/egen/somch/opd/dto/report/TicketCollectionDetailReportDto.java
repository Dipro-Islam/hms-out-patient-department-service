package co.egen.somch.opd.dto.report;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TicketCollectionDetailReportDto {

  private String userId;
  private String username;
  private String fullName;
  private LocalDate ticketDate;
  private String ticketFormattedDate;
  private String patientRegId;
  private String patientName;
  private String invoiceNo;
  private String ticketNcId;
  private Double price;
}
