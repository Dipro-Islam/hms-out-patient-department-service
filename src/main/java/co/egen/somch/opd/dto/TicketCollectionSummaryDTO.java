package co.egen.somch.opd.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketCollectionSummaryDTO {
    private Long quantity;
    private String ticketDate;
    private Double price;
}
