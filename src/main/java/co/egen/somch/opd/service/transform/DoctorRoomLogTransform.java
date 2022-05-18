package co.egen.somch.opd.service.transform;

import co.egen.somch.opd.dto.DoctorRoomLogDto;
import co.egen.somch.opd.entity.DoctorRoomLog;

public class DoctorRoomLogTransform {
  public static DoctorRoomLogDto prepareDoctorRoomLogResponse(DoctorRoomLog doctorRoomLog, DoctorRoomLogDto.DoctorRoomLogDtoBuilder builderDto) {
    return builderDto
        .id(doctorRoomLog.getId())
        .employeeId(doctorRoomLog.getEmployeeId())
        .roomId(doctorRoomLog.getRoomId())
        .roomName(doctorRoomLog.getRoomName())
        .departmentId(doctorRoomLog.getDepartmentId())
        .departmentName(doctorRoomLog.getDepartmentName())
        .inoutStatus(doctorRoomLog.getInoutStatus())
        .build();
  }
}
