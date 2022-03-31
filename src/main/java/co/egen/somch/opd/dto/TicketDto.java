package co.egen.somch.opd.dto;

import co.egen.somch.opd.enums.TicketType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.validation.constraints.NotEmpty;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class TicketDto {
  private String id;

  private String ticketId;
  private Double price;
  private String departmentId;
  private String departmentName;
  private String chiefComplain;

  @NotEmpty
  private String patientRegId;

  @Enumerated(EnumType.STRING)
  private TicketType ticketTypeEnumKey;

  private String ticketTypeEnumValue;

}
