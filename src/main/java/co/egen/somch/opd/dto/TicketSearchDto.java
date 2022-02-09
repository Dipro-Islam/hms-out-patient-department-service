package co.egen.somch.opd.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TicketSearchDto {
    private Integer ticketType;
    private Integer page;
    private Integer size = 10;
    private String sortParam;
    private String sortOrder;
}
