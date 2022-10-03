package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AppointmentStatusUpdateDto {

  private String id;
  private String appointmentNcId;

  @Enumerated(EnumType.STRING)
  private AppointmentStatus appointmentStatus;

}
