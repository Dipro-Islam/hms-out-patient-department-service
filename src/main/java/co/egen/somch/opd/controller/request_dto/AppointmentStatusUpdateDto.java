package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.enums.opd_service.AppointmentStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Data
@Builder
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AppointmentStatusUpdateDto {

  private String id;
  private String appointmentNcId;

  @Enumerated(EnumType.STRING)
  private AppointmentStatus appointmentStatus;

}
