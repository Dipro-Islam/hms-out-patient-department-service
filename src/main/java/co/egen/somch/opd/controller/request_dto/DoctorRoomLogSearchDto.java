package co.egen.somch.opd.controller.request_dto;

import co.egen.somch.opd.enums.InOutStatus;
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
public class DoctorRoomLogSearchDto implements Searchable {
  private String employeeId;
  private String roomId;
  private String roomName;
  private String departmentId;
  private String departmentName;
  @Enumerated(EnumType.STRING)
  private InOutStatus inoutStatus;

  private Integer page;
  private Integer size = 10;

  private String sortKey;
  private String sortOrder;
}
