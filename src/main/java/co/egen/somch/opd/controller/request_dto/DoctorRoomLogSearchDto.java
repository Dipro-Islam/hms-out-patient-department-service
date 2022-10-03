package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.common.dto.SearchDto;
import co.egen.somch.common.enums.opd_service.InOutStatus;
import lombok.*;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorRoomLogSearchDto extends SearchDto {
  private String employeeId;
  private String roomId;
  private String roomName;
  private String departmentId;
  private String departmentName;
  @Enumerated(EnumType.STRING)
  private InOutStatus inoutStatus;
}
