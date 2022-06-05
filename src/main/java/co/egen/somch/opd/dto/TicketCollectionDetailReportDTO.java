package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TicketCollectionDetailReportDTO {
    private String ticketNcId;
    private String ticketDate;
    private Double price;
    private String invoiceNumber;
    private String collectedBy;
}
